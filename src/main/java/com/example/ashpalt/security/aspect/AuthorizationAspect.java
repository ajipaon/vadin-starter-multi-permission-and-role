package com.example.ashpalt.security.aspect;

import com.example.ashpalt.security.annotation.RequirePermissionClass;
import com.example.ashpalt.security.annotation.RequireRole;
import com.example.ashpalt.security.annotation.RequireRoleClass;
import com.example.ashpalt.services.AuthorizationService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Aspect
public class AuthorizationAspect {


    private static final Logger logger = LoggerFactory.getLogger(AuthorizationAspect.class);

    private final AuthorizationService authorizationService;

    public AuthorizationAspect(AuthorizationService authorizationService) {
        this.authorizationService = authorizationService;
    }

    // === CLASS-LEVEL PERMISSION ===
//    @Around("@within(requirePermissionClass)")
//    public Object checkClassPermission(ProceedingJoinPoint joinPoint,
//                                       RequirePermissionClass requirePermissionClass) throws Throwable {
//        return handleClassPermission(joinPoint, requirePermissionClass);
//    }

    // === CLASS-LEVEL ROLE ===
    @Around("@within(requireRoleClass)")
    public Object checkClassRole(ProceedingJoinPoint joinPoint,
                                 RequireRoleClass requireRoleClass) throws Throwable {
        return handleClassRole(joinPoint, requireRoleClass);
    }

//    // === METHOD-LEVEL ROLE ===
//    @Around("@annotation(requireRole)")
//    public Object checkMethodRole(ProceedingJoinPoint joinPoint,
//                                  RequireRole requireRole) throws Throwable {
//        return handleMethodRole(joinPoint, requireRole);
//    }
//
//    private Object handleClassPermission(ProceedingJoinPoint joinPoint,
//                                         RequirePermissionClass annotation) throws Throwable {
//        logger.info("🔒 Class-level permission check for: {}",
//                joinPoint.getTarget().getClass().getSimpleName());
//
//        String[] permissions = getPermissionsFromAnnotation(annotation);
//        boolean requireAll = annotation.requireAll();
//
//        boolean hasAccess = checkPermissions(permissions, requireAll);
//
//        if (!hasAccess) {
//            String errorMessage = getPermissionErrorMessage(annotation.message(), permissions, requireAll);
//            throw new SecurityException(errorMessage);
//        }
//
//        return joinPoint.proceed();
//    }



    private String[] getPermissionsFromAnnotation(RequirePermissionClass annotation) {
        if (annotation.permissions().length > 0) {
            return annotation.permissions();
        } else if (!annotation.value().isEmpty()) {
            return new String[]{annotation.value()};
        }
        return new String[0];
    }



//    private boolean checkPermissions(String[] permissions, boolean requireAll) {
//        if (permissions.length == 0) return true;
//
//        if (requireAll) {
//            return authorizationService.hasAllPermissions(permissions);
//        } else {
//            return authorizationService.hasAnyPermission(permissions);
//        }
//    }

    private Object handleClassRole(ProceedingJoinPoint joinPoint, RequireRoleClass annotation) throws Throwable {
        String[] roles = getRolesFromAnnotation(annotation);
        boolean requireAll = annotation.requireAll();

        boolean hasAccess = checkRoles(roles, requireAll);

        if (!hasAccess) {
            String errorMessage = getRoleErrorMessage(annotation.message(), roles, requireAll);
            throw new SecurityException(errorMessage);
        }

        return joinPoint.proceed();
    }

    private Object handleMethodRole(ProceedingJoinPoint joinPoint, RequireRole annotation) throws Throwable {
        String[] roles = getRolesFromAnnotation(annotation);
        boolean requireAll = annotation.requireAll();

        boolean hasAccess = checkRoles(roles, requireAll);

        if (!hasAccess) {
            String errorMessage = getRoleErrorMessage(annotation.message(), roles, requireAll);
            throw new SecurityException(errorMessage);
        }

        return joinPoint.proceed();
    }

    private String[] getRolesFromAnnotation(RequireRoleClass annotation) {
        if (annotation.roles().length > 0) {
            return annotation.roles();
        } else if (!annotation.value().isEmpty()) {
            return new String[]{annotation.value()};
        }
        return new String[0];
    }

    private String[] getRolesFromAnnotation(RequireRole annotation) {
        if (annotation.roles().length > 0) {
            return annotation.roles();
        } else if (!annotation.value().isEmpty()) {
            return new String[]{annotation.value()};
        }
        return new String[0];
    }

    private boolean checkRoles(String[] roles, boolean requireAll) {
        if (roles.length == 0) return true;

        if (requireAll) {
            return authorizationService.hasAllRoles(roles);
        } else {
            return authorizationService.hasAnyRole(roles);
        }
    }
    private String getPermissionErrorMessage(String customMessage, String[] permissions, boolean requireAll) {
        if (customMessage != null && !customMessage.trim().isEmpty()) {
            return customMessage;
        }

        String requirementType = requireAll ? "all" : "any";
        return String.format("Access denied. Requires %s of these permissions: %s",
                requirementType, String.join(", ", permissions));
    }

    private String getRoleErrorMessage(String customMessage, String[] roles, boolean requireAll) {
        if (customMessage != null && !customMessage.trim().isEmpty()) {
            return customMessage;
        }

        String requirementType = requireAll ? "all" : "any";
        return String.format("Access denied. Requires %s of these roles: %s",
                requirementType, String.join(", ", roles));
    }

}