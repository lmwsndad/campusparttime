package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.PageResult;
import com.chaohu.campusparttime.entity.Admission;
import java.util.List;
import java.util.Map;

public interface AdmissionService {
    void createAdmission(Admission admission);


    /**
     * 分页查询录取信息
     */
    PageResult<Admission> getAdmissionList(Long companyId, Integer pageNum, Integer pageSize,
                                           String studentName, String positionName,
                                           String admissionDate);

    /**
     * 获取可录取的学生列表
     */
    List<Map<String, Object>> getAvailableStudents(Long companyId);

    /**
     * 获取企业岗位列表
     */
    List<Map<String, Object>> getPositionList(Long companyId);


    /**
     * 更新录取信息
     */
    void updateAdmission(Admission admission);

    /**
     * 标记为离职
     */
    void terminateAdmission(Long id);

    /**
     * 获取录取详情
     */
    Admission getAdmissionDetail(Long id);

    /**
     * 验证企业权限
     */
    void validateCompanyPermission(Long admissionId, Long companyId);
}