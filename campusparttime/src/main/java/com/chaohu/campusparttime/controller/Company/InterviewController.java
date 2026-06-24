// InterviewController.java
package com.chaohu.campusparttime.controller.Company;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.PageResult;
import com.chaohu.campusparttime.entity.Company;
import com.chaohu.campusparttime.entity.Interview;
import com.chaohu.campusparttime.exception.UserContextException;
import com.chaohu.campusparttime.service.CompanyService;
import com.chaohu.campusparttime.service.InterviewService;
import com.chaohu.campusparttime.util.UserContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 面试管理Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/company/interviews")
public class InterviewController {

    @Autowired
    private InterviewService interviewService;

    @Autowired
    private CompanyService companyService;

    /**
     * 获取面试列表
     */
    @GetMapping
    public ApiResponse<PageResult<Interview>> getInterviews(
            @RequestParam(required = false) String xingming,
            @RequestParam(required = false) String interview_status,
            @RequestParam(required = false) String mianshiriqi,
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
            params.put("xingming", xingming);
            params.put("interview_status", interview_status);
            params.put("mianshiriqi", mianshiriqi);
            params.put("pageNum", (pageNum - 1) * pageSize);
            params.put("pageSize", pageSize);

            List<Interview> list = interviewService.getInterviews(params);
            Long total = interviewService.getInterviewCount(params);

            PageResult<Interview> pageResult = new PageResult<>();
            pageResult.setList(list);
            pageResult.setTotal(total);
            pageResult.setPage(pageNum);
            pageResult.setSize(pageSize);

            log.info("企业用户 {} 查询面试列表，共 {} 条记录", qiyezhanghao, total);
            return ApiResponse.success(pageResult);

        } catch (UserContextException e) {
            log.warn("用户上下文异常: {}", e.getMessage());
            return ApiResponse.error(401, e.getMessage());
        } catch (Exception e) {
            log.error("获取面试列表失败: {}", e.getMessage(), e);
            return ApiResponse.error(500, "获取面试列表失败");
        }
    }

    /**
     * 创建面试
     */
    @PostMapping
    public ApiResponse<Void> createInterview(@RequestBody Interview interview) {
        try {
            // 验证用户角色
            if (!UserContext.isCompany()) {
                return ApiResponse.error(403, "无权限操作，仅企业用户可创建面试");
            }

            // 从登录信息中获取企业信息
            Long userId = UserContext.getCurrentUserId();
            Company company = companyService.getCompanyByUserId(userId);

            // 设置企业信息
            interview.setQiyezhanghao(company.getQiyezhanghao());
            interview.setQiyemingcheng(company.getQiyemingcheng());
            interview.setFuzeren(company.getFuzeren());

            interviewService.createInterview(interview);
            log.info("企业用户 {} 创建面试通知，学生: {}", company.getQiyezhanghao(), interview.getXingming());
            return ApiResponse.success();

        } catch (UserContextException e) {
            return ApiResponse.error(401, e.getMessage());
        } catch (Exception e) {
            log.error("创建面试失败: {}", e.getMessage(), e);
            return ApiResponse.error(500, "创建面试失败");
        }
    }

    /**
     * 更新面试
     */
    @PutMapping
    public ApiResponse<Void> updateInterview(@RequestBody Interview interview) {
        try {
            // 验证用户角色
            if (!UserContext.isCompany()) {
                return ApiResponse.error(403, "无权限操作，仅企业用户可更新面试");
            }

            Long userId = UserContext.getCurrentUserId();
            Company company = companyService.getCompanyByUserId(userId);
            String qiyezhanghao = company.getQiyezhanghao();

            // 验证该面试是否属于当前企业
            if (!companyService.isInterviewBelongsToCompany(interview.getId(), qiyezhanghao)) {
                return ApiResponse.error(403, "无权限操作该面试记录");
            }

            interviewService.updateInterview(interview);
            log.info("企业用户 {} 更新面试 {}，状态: {}", qiyezhanghao, interview.getId(), interview.getInterviewStatus());
            return ApiResponse.success();

        } catch (UserContextException e) {
            return ApiResponse.error(401, e.getMessage());
        } catch (Exception e) {
            log.error("更新面试失败: {}", e.getMessage(), e);
            return ApiResponse.error(500, "更新面试失败");
        }
    }
}