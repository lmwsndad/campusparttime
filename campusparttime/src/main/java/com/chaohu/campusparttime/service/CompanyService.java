package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.ReviewRequest;
import com.chaohu.campusparttime.entity.*;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

public interface CompanyService {


    ApiResponse<Map<String, Object>> getCompanyStats();

    Map<String, Object> getCompanies(String qiyezhanghao, String qiyemingcheng, String sfsh, Integer pageNum, Integer pageSize);

    @Transactional
    boolean auditCompany(Long companyId, String status, String feedback);

    @Transactional
    boolean deleteCompany(Long id);

    /**
     * 根据用户ID获取企业信息
     */
    Company getCompanyByUserId(Long userId);


    /**
     * 验证投递记录是否属于指定企业
     */
    boolean isApplicationBelongsToCompany(Long applicationId, String qiyezhanghao);

    /**
     * 验证面试记录是否属于指定企业
     */
    boolean isInterviewBelongsToCompany(Long interviewId, String qiyezhanghao);

    //-------------------------
    /**
     * 根据ID获取企业信息
     */
    Company getCompanyById(Long id);

    /**
     * 更新企业信息
     */
    void updateCompany(Company company);

    /**
     * 修改密码
     */
    void changePassword(Long companyId, String oldPassword, String newPassword);

    /**
     * 更新营业执照
     */
    void updateLicense(Long companyId, String licenseUrl);
}