package com.chaohu.campusparttime.util;

import com.chaohu.campusparttime.exception.UserContextException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;


/**
 * 用户上下文工具类 - 生产环境版本
 */
@Slf4j
public class UserContext {

    // 定义请求头常量
    private static final String USER_ID_HEADER = "X-User-Id";
    private static final String USER_ROLE_HEADER = "X-User-Role";

    /**
     * 从请求头获取用户ID - 生产环境严格版本
     * @return 用户ID
     * @throws UserContextException 当无法获取用户ID时抛出异常
     */
    public static Long getCurrentUserId() {
        try {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes == null) {
                log.error("无法获取请求属性，用户上下文不存在");
                throw new UserContextException("用户上下文不存在，请确认在HTTP请求环境中调用");
            }

            HttpServletRequest request = attributes.getRequest();
            String userIdStr = request.getHeader(USER_ID_HEADER);

            if (userIdStr == null || userIdStr.trim().isEmpty()) {
                log.warn("请求头中未找到用户ID，请求路径: {}", request.getRequestURI());
                throw new UserContextException("用户身份信息缺失，请重新登录");
            }

            try {
                Long userId = Long.parseLong(userIdStr.trim());
                if (userId <= 0) {
                    log.warn("用户ID格式无效: {}", userIdStr);
                    throw new UserContextException("用户身份信息无效");
                }
                return userId;
            } catch (NumberFormatException e) {
                log.error("用户ID格式错误: {}", userIdStr);
                throw new UserContextException("用户身份信息格式错误");
            }

        } catch (UserContextException e) {
            // 重新抛出业务异常
            throw e;
        } catch (Exception e) {
            log.error("获取用户ID时发生系统错误: {}", e.getMessage(), e);
            throw new UserContextException("系统错误，无法获取用户信息");
        }
    }

    /**
     * 从请求头获取用户角色 - 生产环境严格版本
     * @return 用户角色
     * @throws UserContextException 当无法获取用户角色时抛出异常
     */
    public static String getCurrentUserRole() {
        try {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes == null) {
                log.error("无法获取请求属性，用户上下文不存在");
                throw new UserContextException("用户上下文不存在");
            }

            HttpServletRequest request = attributes.getRequest();
            String userRole = request.getHeader(USER_ROLE_HEADER);

            if (userRole == null || userRole.trim().isEmpty()) {
                log.warn("请求头中未找到用户角色，请求路径: {}", request.getRequestURI());
                throw new UserContextException("用户角色信息缺失");
            }

            // 验证角色是否合法
            String role = userRole.trim().toLowerCase();
            if (!isValidRole(role)) {
                log.warn("用户角色不合法: {}", userRole);
                throw new UserContextException("用户角色信息不合法");
            }

            return role;

        } catch (UserContextException e) {
            throw e;
        } catch (Exception e) {
            log.error("获取用户角色时发生系统错误: {}", e.getMessage(), e);
            throw new UserContextException("系统错误，无法获取用户角色");
        }
    }

    /**
     * 安全获取用户ID，如果获取失败返回null（用于非强制需要用户ID的场景）
     * @return 用户ID或null
     */
    public static Long getCurrentUserIdSafely() {
        try {
            return getCurrentUserId();
        } catch (UserContextException e) {
            log.debug("安全获取用户ID失败: {}", e.getMessage());
            return null;
        }
    }

    /**
     * 安全获取用户角色，如果获取失败返回null
     * @return 用户角色或null
     */
    public static String getCurrentUserRoleSafely() {
        try {
            return getCurrentUserRole();
        } catch (UserContextException e) {
            log.debug("安全获取用户角色失败: {}", e.getMessage());
            return null;
        }
    }

    /**
     * 检查当前用户是否已认证
     * @return 是否已认证
     */
    public static boolean isAuthenticated() {
        return getCurrentUserIdSafely() != null;
    }

    /**
     * 检查当前用户是否具有指定角色
     * @param role 要检查的角色
     * @return 是否具有该角色
     */
    public static boolean hasRole(String role) {
        try {
            String currentRole = getCurrentUserRole();
            return currentRole.equalsIgnoreCase(role);
        } catch (UserContextException e) {
            return false;
        }
    }

    /**
     * 检查当前用户是否是学生
     * @return 是否是学生
     */
    public static boolean isStudent() {
        return hasRole("student");
    }

    /**
     * 检查当前用户是否是企业
     * @return 是否是企业
     */
    public static boolean isCompany() {
        return hasRole("company");
    }

    /**
     * 检查当前用户是否是管理员
     * @return 是否是管理员
     */
    public static boolean isAdmin() {
        return hasRole("admin");
    }

    /**
     * 验证角色是否合法
     * @param role 角色
     * @return 是否合法
     */
    private static boolean isValidRole(String role) {
        return "student".equals(role) ||
                "company".equals(role) ||
                "admin".equals(role);
    }

    /**
     * 获取客户端IP地址
     * @return IP地址
     */
    public static String getClientIp() {
        try {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes == null) {
                return "unknown";
            }

            HttpServletRequest request = attributes.getRequest();
            String ip = request.getHeader("X-Forwarded-For");
            if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("Proxy-Client-IP");
            }
            if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("WL-Proxy-Client-IP");
            }
            if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("HTTP_CLIENT_IP");
            }
            if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("HTTP_X_FORWARDED_FOR");
            }
            if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getRemoteAddr();
            }
            return ip;
        } catch (Exception e) {
            log.error("获取客户端IP失败: {}", e.getMessage());
            return "unknown";
        }
    }
}