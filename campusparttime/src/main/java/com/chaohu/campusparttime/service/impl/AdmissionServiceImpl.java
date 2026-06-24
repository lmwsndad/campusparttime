package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.dto.PageResult;
import com.chaohu.campusparttime.entity.Company;
import com.chaohu.campusparttime.mapper.CompanyMapper;
import com.chaohu.campusparttime.service.AdmissionService;
import com.chaohu.campusparttime.entity.Admission;
import com.chaohu.campusparttime.mapper.AdmissionMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class AdmissionServiceImpl implements AdmissionService {

    private final AdmissionMapper admissionMapper;
    private final CompanyMapper companyMapper;

    @Override
    @Transactional
    public void createAdmission(Admission admission) {
        log.info("开始创建录取信息，申请ID: {}", admission.getApplicationId());

        try {
            // 检查applicationId是否为空
            if (admission.getApplicationId() == null || admission.getApplicationId().trim().isEmpty()) {
                throw new RuntimeException("申请ID不能为空");
            }
            // 根据applicationId获取完整的申请信息
            Long applicationId = Long.parseLong(admission.getApplicationId());
            Map<String, Object> applicationInfo = admissionMapper.selectApplicationInfo(applicationId);

            if (applicationInfo == null) {
                throw new RuntimeException("申请信息不存在");
            }

            // 设置所有必要字段
            admission.setXuehao((String) applicationInfo.get("xuehao"));
            admission.setXingming((String) applicationInfo.get("studentName"));
            admission.setMobile((String) applicationInfo.get("phone"));
            admission.setJianzhimingcheng((String) applicationInfo.get("positionName"));
            admission.setJianzhifenlei((String) applicationInfo.get("jianzhifenlei"));

            // 从申请信息中获取企业账号
            String companyAccount = (String) applicationInfo.get("qiyezhanghao");
            admission.setQiyezhanghao(companyAccount);

            // 根据企业账号获取企业详细信息
            Company company = companyMapper.selectByAccount(companyAccount);
            if (company != null) {
                admission.setQiyemingcheng(company.getQiyemingcheng());
                admission.setFuzeren(company.getFuzeren());
            }

            // 验证学生是否已存在录取记录
            Admission existing = admissionMapper.selectByStudentAndPosition(
                    admission.getXuehao(), admission.getJianzhimingcheng());
            if (existing != null) {
                throw new RuntimeException("该学生已存在录取记录");
            }

            // 设置录取日期为今天
            admission.setFaburiqi(LocalDate.now());
            admission.setAdmissionStatus("admitted");

            // 设置工作小时数（从前端接收）
            if (admission.getWorkHours() == null) {
                admission.setWorkHours("0");  // 默认值
            }

            // 生成ID
            admission.setId(System.currentTimeMillis());

            log.info("准备插入录取信息: {}", admission);
            admissionMapper.insert(admission);
            log.info("录取信息创建成功");
            admissionMapper.updateApplicationStatus(applicationId, "accepted");
        } catch (NumberFormatException e) {
            throw new RuntimeException("申请ID格式错误");
        }
    }

    @Override
    public List<Map<String, Object>> getAvailableStudents(Long companyId) {
        log.info("查询可录取学生，企业ID: {}", companyId);
        List<Map<String, Object>> students = admissionMapper.selectAvailableStudents(companyId);
        log.info("查询到 {} 个可录取学生", students.size());
        return students;
    }

    @Override
    public List<Map<String, Object>> getPositionList(Long companyId) {
        log.info("查询企业岗位列表，企业ID: {}", companyId);
        List<Map<String, Object>> positions = admissionMapper.selectPositionList(companyId);
        log.info("查询到 {} 个岗位", positions.size());
        return positions;
    }

    @Override
    public PageResult<Admission> getAdmissionList(Long companyId, Integer pageNum, Integer pageSize,
                                                  String studentName, String positionName,
                                                  String admissionDate) {
        log.info("查询录取列表，企业ID: {}, pageNum: {}, pageSize: {}", companyId, pageNum, pageSize);

        // 计算偏移量
        int offset = (pageNum - 1) * pageSize;

        // 查询数据列表
        List<Admission> list = admissionMapper.selectAdmissionList(
                companyId, offset, pageSize, studentName, positionName, admissionDate);

        // 查询总数
        Long total = admissionMapper.countAdmissionList(companyId, studentName, positionName, admissionDate);

        log.info("查询到 {} 条录取记录，总数: {}", list.size(), total);

        PageResult<Admission> result = new PageResult<>();
        result.setList(list);
        result.setTotal(total);
        result.setPage(pageNum);
        result.setSize(pageSize);

        return result;
    }

    @Override
    @Transactional
    public void updateAdmission(Admission admission) {
        log.info("更新录取信息，ID: {}", admission.getId());
        admissionMapper.update(admission);
    }

    @Override
    @Transactional
    public void terminateAdmission(Long id) {
        log.info("标记为离职，录取ID: {}", id);
        Admission admission = admissionMapper.selectById(id);
        if (admission == null) {
            throw new RuntimeException("录取记录不存在");
        }

        admissionMapper.updateStatus(id, "completed");
        admissionMapper.updateInterViewStatus(admission.getXuehao(),admission.getJianzhimingcheng(),admission.getQiyezhanghao(), "completed");
        log.info("录取记录 {} 已标记为已完成", id);
    }

    @Override
    public Admission getAdmissionDetail(Long id) {
        log.info("查询录取详情，ID: {}", id);
        Admission admission = admissionMapper.selectById(id);
        if (admission == null) {
            throw new RuntimeException("录取记录不存在");
        }
        return admission;
    }

    @Override
    public void validateCompanyPermission(Long admissionId, Long companyId) {
        log.info("验证企业权限，录取ID: {}, 企业ID: {}", admissionId, companyId);
        Admission admission = admissionMapper.selectById(admissionId);
        if (admission == null) {
            throw new RuntimeException("录取记录不存在");
        }

        // 查询录取记录对应的企业ID
        Company company = companyMapper.selectByAccount(admission.getQiyezhanghao());
        if (company == null) {
            throw new RuntimeException("企业信息不存在");
        }

        // 验证企业ID是否匹配
        if (!company.getId().equals(companyId)) {
            throw new RuntimeException("无权操作其他企业的录取信息");
        }
        log.info("权限验证通过");
    }
}