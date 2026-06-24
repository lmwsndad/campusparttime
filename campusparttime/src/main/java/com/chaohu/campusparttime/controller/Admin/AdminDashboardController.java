// src/main/java/com/chaohu/campusparttime/controller/AdminDashboardController.java
package com.chaohu.campusparttime.controller.Admin;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/dashboard")
@RequiredArgsConstructor
public class AdminDashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/stats")
    public ApiResponse<Map<String, Object>> getDashboardStats() {
        return dashboardService.getDashboardStats();
    }

    @GetMapping("/overview")
    public ApiResponse<Map<String, Object>> getSystemOverview() {
        return dashboardService.getSystemOverview();
    }

    @GetMapping("/chart-data")
    public ApiResponse<Map<String, Object>> getChartData() {
        return dashboardService.getChartData();
    }
}