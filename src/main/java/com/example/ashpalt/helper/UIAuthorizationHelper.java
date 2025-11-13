package com.example.ashpalt.helper;

import com.example.ashpalt.services.AuthorizationService;
import com.vaadin.flow.component.Component;

@org.springframework.stereotype.Component
public class UIAuthorizationHelper {

    private final AuthorizationService authorizationService;

    public UIAuthorizationHelper(AuthorizationService authorizationService) {
        this.authorizationService = authorizationService;
    }

    /**
     * Set visibility komponen berdasarkan permission
     */
    public void setVisibleIfHasPermission(Component component, String permissions) {
        boolean hasPermission = authorizationService.hasAnyPermission(permissions);
        component.setVisible(hasPermission);
    }

    /**
     * Set enabled komponen berdasarkan permission
     */
//    public void setEnabledIfHasPermission(Component component, String... permissions) {
//        boolean hasPermission = authorizationService.hasAnyPermission(permissions);
//        component.setEnabled(hasPermission);
//    }

    /**
     * Check apakah user memiliki permission
     */
    public boolean hasPermission(String permission) {
        return authorizationService.hasPermission(permission);
    }

    /**
     * Check apakah user memiliki role
     */
    public boolean hasRole(String role) {
        return authorizationService.hasRole(role);
    }
}
