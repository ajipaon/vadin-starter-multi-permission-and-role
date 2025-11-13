import { useEffect, useState } from 'react';
import { useSignal } from '@vaadin/hilla-react-signals';
import {
    LoginI18n,
    LoginOverlay,
    LoginOverlayElement,
    LoginOverlayLoginEvent,
} from '@vaadin/react-components';
import type { ViewConfig } from '@vaadin/hilla-file-router/types.js';
import { useAuth } from 'Frontend/util/auth.js';

export const config: ViewConfig = {
    menu: { exclude: true },
    flowLayout: false,
};

const loginI18n: LoginI18n = {
    ...new LoginOverlayElement().i18n,
    header: {
        title: 'Welcome Back 👋',
        description: 'Masuk ke sistem dengan akun Anda',
    },
    form: {
        title: 'Login',
        username: 'Username',
        password: 'Password',
        submit: 'Masuk',
        // rememberMe: 'Ingat saya', // ❌ hapus karena tidak didukung
    },
    errorMessage: {
        title: 'Login gagal',
        message: 'Periksa kembali username dan password Anda.',
    },
    additionalInformation:
        'Gunakan akun admin/admin atau user/user untuk mencoba sistem ini.',
};

export default function LoginView(): JSX.Element {
    const { login } = useAuth();
    const loginError = useSignal(false);
    const [loading, setLoading] = useState(false);

    // @ts-ignore
    useEffect(() => {
        if (loginError.value) {
            const timer = setTimeout(() => (loginError.value = false), 4000);
            return () => clearTimeout(timer);
        }
    }, [loginError.value]);

    const handleLogin = async (event: LoginOverlayLoginEvent): Promise<void> => {
        const { username, password } = event.detail;
        setLoading(true);
        try {
            const { defaultUrl, error, redirectUrl } = await login(username, password);
            if (error) loginError.value = true;
            else {
                const url = redirectUrl ?? defaultUrl ?? '/';
                document.location = new URL(url, document.baseURI).pathname;
            }
        } finally {
            setLoading(false);
        }
    };

    return (
        <LoginOverlay
            opened
            theme="dark"
            autofocus={true}
            noForgotPassword
            error={loginError.value}
            i18n={loginI18n}
            onLogin={handleLogin}
            {...({
                style: {
                    '--vaadin-login-overlay-wrapper-display': 'flex',
                    '--vaadin-login-overlay-wrapper-flex-direction': 'column',
                    '--vaadin-login-overlay-wrapper-align-items': 'center',
                    '--vaadin-login-overlay-wrapper-justify-content': 'center',
                },
            } as any)}
        >
            <img
                slot="title"
                src="/images/logo.png"
                alt="App Logo"
                style={{
                    width: '80px',
                    height: '80px',
                    borderRadius: '12px',
                    marginBottom: '16px',
                }}
            />
            {loading && (
                <div
                    style={{
                        textAlign: 'center',
                        color: 'var(--lumo-secondary-text-color)',
                        marginTop: '1rem',
                    }}
                >
                    🔄 Sedang memproses login...
                </div>
            )}
        </LoginOverlay>
    );
}
