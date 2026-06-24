// DashboardController.java
package com.chaohu.campusparttime.controller.Company;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.entity.Company;
import com.chaohu.campusparttime.exception.UserContextException;
import com.chaohu.campusparttime.service.CompanyService;
import com.chaohu.campusparttime.service.DashboardService;
import com.chaohu.campusparttime.util.UserContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/company/dashboard")
@RequiredArgsConstructor
public class CompanyDashboardController {

    private final DashboardService dashboardService;
    private final CompanyService companyService;

    /**
     * 获取企业仪表盘数据
     */
    @GetMapping
    public ApiResponse<Map<String, Object>> getDashboardData() {
        try {
            // 验证用户角色
            if (!UserContext.isCompany()) {
                return ApiResponse.error(403, "无权限访问，仅企业用户可操作");
            }

            // 从登录信息中获取企业信息
            Long userId = UserContext.getCurrentUserId();
            Company company = companyService.getCompanyByUserId(userId);
            String qiyezhanghao = company.getQiyezhanghao();

            // 获取仪表盘数据
            Map<String, Object> dashboardData = dashboardService.getDashboardData(qiyezhanghao);

            log.info("企业用户 {} 获取仪表盘数据", qiyezhanghao);
            return ApiResponse.success(dashboardData);

        } catch (UserContextException e) {
            log.warn("用户上下文异常: {}", e.getMessage());
            return ApiResponse.error(401, e.getMessage());
        } catch (Exception e) {
            log.error("获取仪表盘数据失败: {}", e.getMessage(), e);
            return ApiResponse.error(500, "获取仪表盘数据失败");
        }
    }

    /**
     * 获取企业统计数据
     */
    @GetMapping("/stats")
    public ApiResponse<?> getCompanyStats() {
        try {
            if (!UserContext.isCompany()) {
                return ApiResponse.error(403, "无权限访问");
            }

            Long userId = UserContext.getCurrentUserId();
            Company company = companyService.getCompanyByUserId(userId);
            String qiyezhanghao = company.getQiyezhanghao();

            var stats = dashboardService.getCompanyStats(qiyezhanghao);
            return ApiResponse.success(stats);

        } catch (Exception e) {
            log.error("获取统计数据失败: {}", e.getMessage(), e);
            return ApiResponse.error(500, "获取统计数据失败");
        }
    }
}