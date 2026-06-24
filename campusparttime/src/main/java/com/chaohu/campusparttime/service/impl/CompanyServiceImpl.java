package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.ReviewRequest;
import com.chaohu.campusparttime.entity.*;
import com.chaohu.campusparttime.exception.UserContextException;
import com.chaohu.campusparttime.mapper.*;
import com.chaohu.campusparttime.service.CompanyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class CompanyServiceImpl implements CompanyService {

    private final CompanyMapper companyMapper;






    @Override
    public ApiResponse<Map<String, Object>> getCompanyStats() {
        try {
            Map<String, Object> stats = new HashMap<>();

            Long totalCompanies = companyMapper.countTotalCompanies();
            Long approvedCompanies = companyMapper.countApprovedCompanies();
            Long pendingCompanies = companyMapper.countPendingCompanies();
            Long todayNewCompanies = companyMapper.countTodayNewCompanies();

            stats.put("totalCompanies", totalCompanies != null ? totalCompanies : 0);
            stats.put("approvedCompanies", approvedCompanies != null ? approvedCompanies : 0);
            stats.put("pendingCompanies", pendingCompanies != null ? pendingCompanies : 0);
            stats.put("todayNewCompanies", todayNewCompanies != null ? todayNewCompanies : 0);

            return ApiResponse.success(stats);
        } catch (Exception e) {
            log.error("获取企业统计失败", e);
            return ApiResponse.error(500, "获取企业统计失败");
        }
    }

    @Override
    public Map<String, Object> getCompanies(String qiyezhanghao, String qiyemingcheng, String sfsh, Integer pageNum, Integer pageSize) {
        try {
            System.out.println("=== 开始查询企业列表（手动实现版本）===");
            System.out.println("查询参数 - qiyezhanghao: " + qiyezhanghao + ", qiyemingcheng: " + qiyemingcheng + ", sfsh: " + sfsh);
            System.out.println("分页参数 - pageNum: " + pageNum + ", pageSize: " + pageSize);

            // 计算偏移量
            int offset = (pageNum - 1) * pageSize;

            // 查询数据
            List<Company> companies = companyMapper.selectCompanies(qiyezhanghao, qiyemingcheng, sfsh, offset, pageSize);

            // 查询总数
            Integer total = companyMapper.selectCompanyCount(qiyezhanghao, qiyemingcheng, sfsh);

            System.out.println("查询成功，获取记录数: " + companies.size());
            System.out.println("总记录数: " + total);

            Map<String, Object> result = new HashMap<>();
            result.put("list", companies);
            result.put("total", total);
            result.put("pageNum", pageNum);
            result.put("pageSize", pageSize);
            result.put("pages", (int) Math.ceil((double) total / pageSize));

            return result;
        } catch (Exception e) {
            System.out.println("查询企业列表时发生异常: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }


    @Override
    @Transactional
    public boolean auditCompany(Long companyId, String status, String feedback) {
        try {
            log.info("开始审核企业, companyId: {}, status: {}, feedback: {}", companyId, status, feedback);

            // 检查企业是否存在
            Company company = companyMapper.selectById(companyId);
            if (company == null) {
                log.warn("企业不存在, companyId: {}", companyId);
                return false;
            }

            // 更新审核状态
            int result = companyMapper.updateAuditStatus1(companyId, status, feedback);

            if (result > 0) {
                log.info("企业审核成功, companyId: {}, 企业名称: {}", companyId, company.getQiyemingcheng());
                return true;
            } else {
                log.error("企业审核失败, companyId: {}", companyId);
                return false;
            }
        } catch (Exception e) {
            log.error("审核企业时发生异常, companyId: {}", companyId, e);
            throw new RuntimeException("审核企业失败", e);
        }
    }

    @Override
    @Transactional
    public boolean deleteCompany(Long id) {
        try {
            log.info("开始删除企业, id: {}", id);

            // 检查企业是否存在
            Company company = companyMapper.selectById(id);
            if (company == null) {
                log.warn("要删除的企业不存在, id: {}", id);
                return false;
            }

            // 删除企业
            int result = companyMapper.deleteById(id);

            if (result > 0) {
                log.info("企业删除成功, id: {}, 企业名称: {}", id, company.getQiyemingcheng());
                return true;
            } else {
                log.error("企业删除失败, id: {}", id);
                return false;
            }
        } catch (Exception e) {
            log.error("删除企业时发生异常, id: {}", id, e);
            throw new RuntimeException("删除企业失败", e);
        }
    }

    @Override
    public Company getCompanyByUserId(Long userId) {
        Company company = companyMapper.selectByUserId(userId);
        if (company == null) {
            log.warn("未找到用户ID对应的企业信息: {}", userId);
            throw new UserContextException("未找到对应的企业信息");
        }

        // 检查企业是否已通过审核
        if (!"是".equals(company.getSfsh())) {
            log.warn("企业未通过审核: {}", company.getQiyezhanghao());
            throw new UserContextException("企业账号未通过审核，无法进行操作");
        }

        return company;
    }

    @Override
    public boolean isApplicationBelongsToCompany(Long applicationId, String qiyezhanghao) {
        int count = companyMapper.countApplicationByCompany(applicationId, qiyezhanghao);
        return count > 0;
    }

    @Override
    public boolean isInterviewBelongsToCompany(Long interviewId, String qiyezhanghao) {
        int count = companyMapper.countInterviewByCompany(interviewId, qiyezhanghao);
        return count > 0;
    }

    //---------------------------
    @Override
    public Company getCompanyById(Long id) {
        Company company = companyMapper.selectById(id);
        if (company == null) {
            throw new RuntimeException("企业信息不存在");
        }
        return company;
    }

    @Override
    public void updateCompany(Company company) {
        // 验证企业是否存在
        Company existingCompany = companyMapper.selectById(company.getId());
        if (existingCompany == null) {
            throw new RuntimeException("企业信息不存在");
        }

        // 设置审核状态为待审核
        company.setSfsh("待审核");
        company.setShhf("");
        companyMapper.update(company);
    }

    @Override
    public void changePassword(Long companyId, String oldPassword, String newPassword) {
        Company company = companyMapper.selectById(companyId);
        if (company == null) {
            throw new RuntimeException("企业信息不存在");
        }

        // 验证原密码
        String encryptedOldPassword = DigestUtils.md5DigestAsHex(oldPassword.getBytes());
        if (!company.getMima().equals(encryptedOldPassword)) {
            throw new RuntimeException("原密码错误");
        }

        // 更新密码
        String encryptedNewPassword = DigestUtils.md5DigestAsHex(newPassword.getBytes());
        companyMapper.updatePassword(companyId, encryptedNewPassword);
    }

    @Override
    public void updateLicense(Long companyId, String licenseUrl) {
        Company company = companyMapper.selectById(companyId);
        if (company == null) {
            throw new RuntimeException("企业信息不存在");
        }
        companyMapper.updateLicense(companyId, licenseUrl);
    }
}