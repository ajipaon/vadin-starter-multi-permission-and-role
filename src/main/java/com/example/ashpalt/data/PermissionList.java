package com.example.ashpalt.data;

import java.util.Arrays;
import java.util.List;

public class PermissionList {

    public static final List<String[]> getPermissions = Arrays.asList(

            // User permissions
            new String[]{"settingMaster.view", "settingMaster-view", "View settingMaster annd manage service", "setting", "view"},

            // User permissions
            new String[]{"user.view", "user-view", "View user list and details", "user", "view"},
            new String[]{"user.create", "user-create", "Create new users", "user", "create"},
            new String[]{"user.update", "user-update", "Edit user information", "user", "update"},
            new String[]{"user.delete", "user-delete", "Delete users", "user", "delete"},

            // Role permissions
            new String[]{"role.view", "role-view", "View roles and permissions", "role", "view"},
            new String[]{"role.create", "role-create", "Create new roles", "role", "create"},
            new String[]{"role.update", "role-update", "Edit roles and permissions", "role", "update"},
            new String[]{"role.delete", "role-delete", "Delete roles", "role", "delete"}
    );
}
