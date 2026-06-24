package com.chaohu.campusparttime.controller.Company;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.PageResult;
import com.chaohu.campusparttime.entity.Company;
import com.chaohu.campusparttime.entity.JobApplication;
import com.chaohu.campusparttime.exception.UserContextException;
import com.chaohu.campusparttime.service.ApplicationService;
import com.chaohu.campusparttime.service.CompanyService;
import com.chaohu.campusparttime.util.UserContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 投递管理Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/company/job-applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private CompanyService companyService;

    /**
     * 获取投递列表
     */
    @GetMapping
    public ApiResponse<PageResult<JobApplication>> getJobApplications(
            @RequestParam(required = false) String jianzhimingcheng,
            @RequestParam(required = false) String xingming,
            @RequestParam(required = false) String sfsh,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {

        try {
            // 验证用户角色
            if (!UserContext.isCompany()) {
                return ApiResponse.error(403, "无权限访问，仅企业用户可操作");
            }

            // 从登录信息中获取企业信息
            Long userId = UserContext.getCurrentUserId();
            Company company = companyService.getCompanyByUserId(userId);
            String qiyezhanghao = company.getQiyezhanghao();

            Map<String, Object> params = new HashMap<>();
            params.put("qiyezhanghao", qiyezhanghao);
            params.put("jianzhimingcheng", jianzhimingcheng);
            params.put("xingming", xingming);
            params.put("sfsh", sfsh);
            params.put("pageNum", (pageNum - 1) * pageSize);
            params.put("pageSize", pageSize);

            List<JobApplication> list = applicationService.getJobApplications(params);
            Long total = applicationService.getJobApplicationCount(params);

            PageResult<JobApplication> pageResult = new PageResult<>();
            pageResult.setList(list);
            pageResult.setTotal(total);
            pageResult.setPage(pageNum);
            pageResult.setSize(pageSize);

            log.info("企业用户 {} 查询投递列表，共 {} 条记录", qiyezhanghao, total);
            return ApiResponse.success(pageResult);

        } catch (UserContextException e) {
            log.warn("用户上下文异常: {}", e.getMessage());
            return ApiResponse.error(401, e.getMessage());
        } catch (Exception e) {
            log.error("获取投递列表失败: {}", e.getMessage(), e);
            return ApiResponse.error(500, "获取投递列表失败");
        }
    }

    /**
     * 审核投递
     */
    @PostMapping("/audit")
    public ApiResponse<Void> auditApplication(@RequestBody JobApplication jobApplication) {
        try {
            // 验证用户角色
            if (!UserContext.isCompany()) {
                return ApiResponse.error(403, "无权限操作，仅企业用户可审核");
            }

            Long userId = UserContext.getCurrentUserId();
            Company company = companyService.getCompanyByUserId(userId);
            String qiyezhanghao = company.getQiyezhanghao();

            // 验证该投递是否属于当前企业
            if (!companyService.isApplicationBelongsToCompany(jobApplication.getId(), qiyezhanghao)) {
                return ApiResponse.error(403, "无权限操作该投递记录");
            }

            applicationService.auditApplication(jobApplication);
            log.info("企业用户 {} 审核投递 {}，结果: {}", qiyezhanghao, jobApplication.getId(), jobApplication.getSfsh());
            return ApiResponse.success();

        } catch (UserContextException e) {
            return ApiResponse.error(401, e.getMessage());
        } catch (Exception e) {
            log.error("审核投递失败: {}", e.getMessage(), e);
            return ApiResponse.error(500, "审核投递失败");
        }
    }

    /**
     * 获取已通过审核的申请
     */
    @GetMapping("/approved")
    public ApiResponse<List<JobApplication>> getApprovedApplications() {
        try {
            // 验证用户角色
            if (!UserContext.isCompany()) {
                return ApiResponse.error(403, "无权限访问，仅企业用户可操作");
            }

            Long userId = UserContext.getCurrentUserId();
            Company company = companyService.getCompanyByUserId(userId);
            String qiyezhanghao = company.getQiyezhanghao();

            List<JobApplication> list = applicationService.getApprovedApplications(qiyezhanghao);
            log.info("企业用户 {} 查询已通过审核的申请，共 {} 条", qiyezhanghao, list.size());
            return ApiResponse.success(list);

        } catch (UserContextException e) {
            return ApiResponse.error(401, e.getMessage());
        } catch (Exception e) {
            log.error("获取已通过审核的申请失败: {}", e.getMessage(), e);
            return ApiResponse.error(500, "获取已通过审核的申请失败");
        }
    }
}