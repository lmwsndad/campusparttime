package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.mapper.StudentMapper;
import com.chaohu.campusparttime.service.InterviewService;
import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.entity.Interview;
import com.chaohu.campusparttime.mapper.InterviewMapper;
import com.chaohu.campusparttime.util.IDGenerator;
import com.chaohu.campusparttime.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class InterviewServiceImpl implements InterviewService {

    private final InterviewMapper interviewMapper;
    private final StudentMapper studentMapper;

    @Override
    public ApiResponse<?> createInterview(Interview interview) {
        // 验证必填字段
        if (interview.getApplicationId() == null) {
            throw new BusinessException("缺少申请记录ID");
        }

        interview.setId(IDGenerator.generateId());
        interview.setInterviewStatus("scheduled");
        interview.setCaozuoriqi(LocalDate.now());
        interview.setAddtime(LocalDateTime.now());

        // 根据application_id获取正确的岗位信息
        // 需要添加新的mapper方法
        Map<String, Object> applicationInfo = studentMapper.selectApplicationInfoById(interview.getApplicationId());
        if (applicationInfo != null) {
            interview.setJianzhimingcheng((String) applicationInfo.get("jianzhimingcheng"));
            interview.setJianzhifenlei((String) applicationInfo.get("jianzhifenlei"));
            interview.setXuehao((String) applicationInfo.get("xuehao"));
            interview.setXingming((String) applicationInfo.get("xingming"));
            interview.setMobile((String) applicationInfo.get("mobile"));
        }

        interview.setMianshishijian(LocalTime.now());

        int result = interviewMapper.insertInterview(interview);
        if (result > 0) {
            return ApiResponse.success("面试通知发送成功");
        } else {
            throw BusinessException.OPERATION_FAILED;
        }
    }

    @Override
    public List<Interview> getInterviews(Map<String, Object> params) {
        return interviewMapper.selectInterviews(params);
    }

    @Override
    public Long getInterviewCount(Map<String, Object> params) {
        return interviewMapper.selectInterviewCount(params);
    }


    @Override
    public void updateInterview(Interview interview) {
        interviewMapper.updateInterview(interview);
    }
}