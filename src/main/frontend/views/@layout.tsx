import { createMenuItems, useViewConfig } from '@vaadin/hilla-file-router/runtime.js';
import { effect, signal } from '@vaadin/hilla-react-signals';
import {
    AppLayout,
    Avatar,
    Button,
    DrawerToggle,
    Icon,
    SideNav,
    SideNavItem,
} from '@vaadin/react-components';
import { useAuth } from 'Frontend/util/auth.js';
import {Suspense, useEffect} from 'react';
import { Link, Outlet, useLocation, useNavigate } from 'react-router';

const documentTitleSignal = signal('');
effect(() => {
    document.title = documentTitleSignal.value;
});

(window as any).Vaadin.documentTitleSignal = documentTitleSignal;

export default function MainLayout() {
    const currentTitle = useViewConfig()?.title;
    const navigate = useNavigate();
    const location = useLocation();
    const { state, logout } = useAuth();


    useEffect(() => {
        if (currentTitle) {
            documentTitleSignal.value = currentTitle;
        }

    }, [currentTitle]);



    // const profilePictureUrl =
    //     state.user?.profilePicture &&
    //     `data:image;base64,${btoa(
    //         state.user.profilePicture.reduce(
    //             (str, n) => str + String.fromCharCode((n + 256) % 256),
    //             '',
    //         ),
    //     )}`;
    const profilePictureUrl = ""

    /**
     * Helper untuk cek permission user
     * @param slug contoh: "role.view", "project.create"
     */
    /**
     * Helper: Cek apakah user punya authority tertentu
     * @param key contoh: "user-view" atau "role-create"
     */
    const hasAuthority = (key: string): boolean => {
        return (
            state?.user?.authorities?.some(
                (a: any) =>
                    a.authority === `ROLE_${key}` ||
                    a.authority.toLowerCase() === `role_${key.toLowerCase()}`
            ) ?? false
        );
    };

    return (
        <AppLayout primarySection="drawer">
            <div slot="drawer" className="flex flex-col justify-between h-full p-m">
                {/* --- Sidebar Header --- */}
                <header className="flex flex-col gap-m">
                    <span className="font-semibold text-l">QemmuChat</span>

                    {/* --- Side Navigation --- */}
                    <SideNav onNavigate={({ path }) => navigate(path!)} location={location}>
                        {/* Menu dari routes otomatis */}
                        {createMenuItems().map(({ to, title, icon }) => (
                            <SideNavItem path={to} key={to}>
                                {icon ? <Icon src={icon} slot="prefix" /> : null}
                                {title}
                            </SideNavItem>
                        ))}

                        {/* --- Dropdown (Settings) --- */}
                        {hasAuthority('settingMaster-view') && (
                            <SideNavItem>
                            <Icon icon="vaadin:cog" slot="prefix" />
                            Settings
                            <SideNav slot="children">
                                <SideNavItem path="/role-management">
                                    <Icon icon="vaadin:users" slot="prefix" />
                                    Role
                                </SideNavItem>
                            </SideNav>
                        </SideNavItem>
                        )}
                    </SideNav>
                </header>

                {/* --- Sidebar Footer --- */}
                <footer className="flex flex-col gap-s">
                    {state.user ? (
                        <>
                            <div className="flex items-center gap-s">
                                <Avatar theme="xsmall" img={profilePictureUrl} name={state?.user?.username || "wrwrw"} />
                                {state?.user.username || "wrwrw"}
                            </div>
                            <Button
                                onClick={async () => {
                                    await logout();
                                }}
                            >
                                Sign out
                            </Button>
                        </>
                    ) : (
                        <Link to="/login">Sign in</Link>
                    )}
                </footer>
            </div>

            {/* --- Navbar --- */}
            <DrawerToggle slot="navbar" aria-label="Menu toggle" />
            <h1 slot="navbar" className="text-l m-0">
                {documentTitleSignal}
            </h1>

            {/* --- Halaman konten --- */}
            <Suspense>
                <Outlet />
            </Suspense>
        </AppLayout>
    );
}