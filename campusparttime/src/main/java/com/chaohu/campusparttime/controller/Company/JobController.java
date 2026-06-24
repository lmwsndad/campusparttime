// StudentJobController.java
package com.chaohu.campusparttime.controller.Company;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.entity.Company;
import com.chaohu.campusparttime.entity.Job;
import com.chaohu.campusparttime.exception.UserContextException;
import com.chaohu.campusparttime.service.CompanyService;
import com.chaohu.campusparttime.service.JobService;
import com.chaohu.campusparttime.util.UserContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 岗位管理Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/company/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    @Autowired
    private CompanyService companyService;

    /**
     * 获取企业发布的岗位
     */
    @GetMapping
    public ApiResponse<List<Job>> getCompanyJobs() {
        try {
            // 验证用户角色
            if (!UserContext.isCompany()) {
                return ApiResponse.error(403, "无权限访问，仅企业用户可操作");
            }

            // 从登录信息中获取企业账号
            Long userId = UserContext.getCurrentUserId();
            Company company = companyService.getCompanyByUserId(userId);
            String qiyezhanghao = company.getQiyezhanghao();

            List<Job> jobs = jobService.getCompanyJobs(qiyezhanghao);
            log.info("企业用户 {} 查询岗位列表，共 {} 个岗位", qiyezhanghao, jobs.size());
            return ApiResponse.success(jobs);

        } catch (UserContextException e) {
            log.warn("用户上下文异常: {}", e.getMessage());
            return ApiResponse.error(401, e.getMessage());
        } catch (Exception e) {
            log.error("获取企业岗位失败: {}", e.getMessage(), e);
            return ApiResponse.error(500, "获取企业岗位失败");
        }
    }
}