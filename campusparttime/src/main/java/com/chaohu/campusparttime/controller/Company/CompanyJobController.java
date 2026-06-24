package com.chaohu.campusparttime.controller.Company;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.PageResult;
import com.chaohu.campusparttime.entity.Job;
import com.chaohu.campusparttime.exception.BusinessException;
import com.chaohu.campusparttime.mapper.CompanyMapper;
import com.chaohu.campusparttime.service.JobService;
import com.chaohu.campusparttime.util.UserContext;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 招聘信息控制器
 */
@RestController
@RequestMapping("/api/job")
@RequiredArgsConstructor
public class CompanyJobController {

    private final JobService jobService;
    private final CompanyMapper companyMapper;

    /**
     * 分页查询招聘信息列表
     */
    @GetMapping("/list")
    public ApiResponse<PageResult<Job>> getJobList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String jianzhimingcheng,
            @RequestParam(required = false) String jianzhifenlei,
            @RequestParam(required = false) String status) {
        // 从用户上下文中获取企业账号
        String userRole = UserContext.getCurrentUserRole();
        String sfsh = companyMapper.selectStatus(userRole);
        if (!"是".equals(sfsh)) {
            throw new BusinessException(403, "企业账号未通过审核，请联系管理员");
        }

        PageResult<Job> result = jobService.getJobList(pageNum, pageSize,
                jianzhimingcheng, jianzhifenlei, status);
        return ApiResponse.success(result);
    }

    /**
     * 根据ID获取招聘信息详情
     */
    @GetMapping("/{id}")
    public ApiResponse<Job> getJobById(@PathVariable Long id) {
        Job job = jobService.getJobById(id);
        return ApiResponse.success(job);
    }

    /**
     * 创建招聘信息
     */
    @PostMapping
    public ApiResponse<Void> createJob(@RequestBody Job job) {
        // 从用户上下文中获取企业账号
        String userRole = UserContext.getCurrentUserRole();
        String sfsh = companyMapper.selectStatus(userRole);
        if (!"是".equals(sfsh)) {
            throw new BusinessException(403, "企业账号未通过审核，请联系管理员");
        }
        jobService.createJob(job);
        return ApiResponse.success("发布成功",null);
    }

    /**
     * 更新招聘信息
     */
    @PutMapping("/{id}")
    public ApiResponse<Void> updateJob(@PathVariable Long id, @RequestBody Job job) {
        job.setId(id);
        jobService.updateJob(job);
        return ApiResponse.success("更新成功",null);
    }

    /**
     * 更新招聘状态
     */
    @PutMapping("/{id}/status")
    public ApiResponse<Void> updateJobStatus(@PathVariable Long id, @RequestBody Map<String, String> params) {
        String status = params.get("status");
        jobService.updateJobStatus(id, status);
        return ApiResponse.success("状态更新成功",null);
    }

    /**
     * 获取岗位投递数量
     */
    @GetMapping("/{id}/application-count")
    public ApiResponse<Integer> getApplicationCount(@PathVariable Long id) {
        int count = jobService.getApplicationCount(id);
        return ApiResponse.success(count);
    }
}