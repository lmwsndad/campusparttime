package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.dto.PageRequest;
import com.chaohu.campusparttime.dto.PageResult;
import com.chaohu.campusparttime.entity.Job;
import com.chaohu.campusparttime.mapper.JobMapper;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import com.chaohu.campusparttime.service.JobService;
import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.entity.Job;
import com.chaohu.campusparttime.mapper.JobMapper;
import com.chaohu.campusparttime.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class JobServiceImpl implements JobService {

    @Override
    public ApiResponse<?> getJobs(PageRequest pageRequest) {
        try {
            int offset = (pageRequest.getPage() - 1) * pageRequest.getSize();
            List<Job> jobs;
            int total;

            if (pageRequest.getKeyword() != null && !pageRequest.getKeyword().trim().isEmpty()) {
                // 搜索兼职
                jobs = jobMapper.searchJobs(pageRequest.getKeyword().trim(), offset, pageRequest.getSize());
                total = jobMapper.countJobsByKeyword(pageRequest.getKeyword().trim());
            } else {
                // 获取所有兼职
                jobs = jobMapper.selectJobs(offset, pageRequest.getSize());
                total = jobMapper.countJobs();
            }

            // 为前端格式化数据
            jobs.forEach(this::formatJobForFrontend);

            Map<String, Object> result = new HashMap<>();
            result.put("list", jobs);
            result.put("total", total);
            result.put("page", pageRequest.getPage());
            result.put("size", pageRequest.getSize());

            return ApiResponse.success(result);
        } catch (Exception e) {
            log.error("获取兼职列表失败", e);
            return ApiResponse.error("获取兼职列表失败");
        }
    }

    @Override
    public ApiResponse<?> getJobDetail(Long jobId) {
        try {
            Job job = jobMapper.selectJobById(jobId);
            if (job == null) {
                return ApiResponse.error("兼职不存在");
            }

            formatJobForFrontend(job);
            return ApiResponse.success(job);
        } catch (Exception e) {
            log.error("获取兼职详情失败, jobId: {}", jobId, e);
            return ApiResponse.error("获取兼职详情失败");
        }
    }

    @Override
    @Transactional
    public ApiResponse<?> applyJob(Long jobId, String studentId) {
        try {
            Job job = jobMapper.selectJobById(jobId);
            if (job == null) {
                return ApiResponse.error("兼职不存在");
            }

            // 检查是否已申请
            int applicationCount = jobMapper.checkApplicationExists(job.getJianzhimingcheng(), studentId);
            if (applicationCount > 0) {
                return ApiResponse.error("您已申请过该职位");
            }

            // 插入申请记录
            int result = jobMapper.insertApplication(
                    System.currentTimeMillis(),
                    job.getJianzhimingcheng(),
                    job.getJianzhifengmian(),
                    job.getJianzhifenlei(),
                    job.getQiyezhanghao(),
                    studentId
            );

            if (result > 0) {
                return ApiResponse.success("申请成功");
            } else {
                return ApiResponse.error("申请失败");
            }
        } catch (Exception e) {
            log.error("申请兼职失败, jobId: {}, studentId: {}", jobId, studentId, e);
            return ApiResponse.error("申请失败");
        }
    }

    /**
     * 为前端格式化职位信息
     */
    private void formatJobForFrontend(Job job) {
        // 设置前端需要的字段
        job.setLocation(job.getJianzhidizhi());
        job.setType(job.getJianzhifenlei());
        job.setPublishTime(job.getFaburiqi().toString());

        // 格式化薪资
        if (job.getXinchoudaiyu() != null) {
            if (job.getXinchoudaiyu() >= 100) {
                // 按天计算
                job.setSalary(job.getXinchoudaiyu().intValue() + "元/天");
            } else {
                // 按小时计算
                job.setSalary(job.getXinchoudaiyu().intValue() + "元/小时");
            }
        }

        // 这里可以根据实际业务检查学生是否已申请
        job.setApplied(false);
    }

    @Override
    public ApiResponse<Map<String, Object>> getJobStats() {
        try {
            Map<String, Object> stats = new HashMap<>();

            Long totalJobs = jobMapper.countTotalJobs();
            Long activeJobs = jobMapper.countActiveJobs();
            Long pendingJobs = jobMapper.countPendingJobs();
            Long todayNewJobs = jobMapper.countTodayNewJobs();
            List<Map<String, Object>> categoryDistribution = jobMapper.countJobsByCategory();

            stats.put("totalJobs", totalJobs != null ? totalJobs : 0);
            stats.put("activeJobs", activeJobs != null ? activeJobs : 0);
            stats.put("pendingJobs", pendingJobs != null ? pendingJobs : 0);
            stats.put("todayNewJobs", todayNewJobs != null ? todayNewJobs : 0);
            stats.put("categoryDistribution", categoryDistribution);

            return ApiResponse.success(stats);
        } catch (Exception e) {
            log.error("获取职位统计失败", e);
            return ApiResponse.error(500, "获取职位统计失败");
        }
    }

    @Autowired
    private JobMapper jobMapper;

    @Override
    public List<Job> getJobsByCondition(String keyword, String status, String category,
                                        String startDate, String endDate) {
        List<Job> jobs = jobMapper.findJobsByCondition(keyword, status, category, startDate, endDate);

        // 为每个职位设置申请数量
        for (Job job : jobs) {
            Integer applicationCount = jobMapper.countApplicationsByJobId(job.getId());
            // 这里可以将applicationCount设置到job的扩展字段中
        }

        return jobs;
    }

    @Override
    public Job getJobById(Long id) {
        return jobMapper.findById(id);
    }

    @Override
    public boolean updateJobStatus(Long jobId, String status) {
        Job job = jobMapper.findById(jobId);
        if (job == null) {
            throw new RuntimeException("职位不存在");
        }

        int result = jobMapper.updateStatus(jobId, status);
        return result > 0;
    }

    @Override
    public boolean deleteJob(Long jobId) {
        Job job = jobMapper.findById(jobId);
        if (job == null) {
            throw new RuntimeException("职位不存在");
        }

        int result = jobMapper.delete(jobId);
        return result > 0;
    }


    @Override
    public Integer getApplicationCount(Long jobId) {
        return jobMapper.countApplicationsByJobId(jobId);
    }


    //-----------------------
    @Override
    public PageResult<Job> getJobList(Integer pageNum, Integer pageSize,
                                      String jianzhimingcheng, String jianzhifenlei, String status) {
        // 计算偏移量
        int offset = (pageNum - 1) * pageSize;

        // 查询数据列表
        List<Job> list = jobMapper.selectJobList(offset, pageSize,
                jianzhimingcheng, jianzhifenlei, status);

        // 查询总数
        Long total = jobMapper.selectJobCount(jianzhimingcheng, jianzhifenlei, status);

        PageResult<Job> result = new PageResult<>();
        result.setList(list);
        result.setTotal(total);
        result.setPage(pageNum);
        result.setSize(pageSize);

        return result;
    }



    @Override
    public void createJob(Job job) {
        // 设置默认值
        job.setAddtime(LocalDateTime.now());
        job.setStatus("active");
        if (job.getFaburiqi() == null) {
            job.setFaburiqi(LocalDate.now());
        }
        jobMapper.insertJob(job);
    }

    @Override
    public void updateJob(Job job) {
        jobMapper.updateJob(job);
    }



    @Override
    public List<Job> getJobsByCompany(String qiyezhanghao) {
        return jobMapper.selectJobsByCompany(qiyezhanghao);
    }

    @Override
    public List<Job> getCompanyJobs(String qiyezhanghao) {
        try {
            List<Job> jobs = jobMapper.selectByCompanyAccount(qiyezhanghao);
            log.debug("获取企业 {} 的岗位列表，共 {} 个岗位", qiyezhanghao, jobs.size());
            return jobs;
        } catch (Exception e) {
            log.error("获取企业岗位列表失败，企业账号: {}, 错误: {}", qiyezhanghao, e.getMessage(), e);
            throw new RuntimeException("获取岗位列表失败");
        }
    }
}