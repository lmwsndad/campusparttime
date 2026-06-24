// src/main/java/com/chaohu/campusparttime/service/impl/DashboardServiceImpl.java
package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.DashboardStatsVO;
import com.chaohu.campusparttime.dto.JobVO;
import com.chaohu.campusparttime.dto.dashBoarddto.*;
import com.chaohu.campusparttime.entity.Job;
import com.chaohu.campusparttime.entity.JobApplication;
import com.chaohu.campusparttime.entity.Student;
import com.chaohu.campusparttime.mapper.*;
import com.chaohu.campusparttime.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class DashboardServiceImpl implements DashboardService {

    private final StudentService studentService;
    private final CompanyService companyService;
    private final JobService jobService;
    private final DashboardMapper dashboardMapper;
    private final ApplicationService applicationService;


    @Autowired
    private JobApplicationMapper jobApplicationMapper;

    @Autowired
    private InterviewMapper interviewMapper;

    @Autowired
    private AdmissionMapper admissionMapper;

    @Autowired
    private JobMapper jobMapper;

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public ApiResponse<Map<String, Object>> getDashboardStats() {
        try {
            Map<String, Object> stats = new HashMap<>();

            // 获取学生统计
            ApiResponse<Map<String, Object>> studentResponse = studentService.getStudentStats();
            if (studentResponse.getCode() == 200) {
                Map<String, Object> studentData = studentResponse.getData();
                stats.put("studentCount", studentData.get("totalStudents"));
                stats.put("todayNewStudents", studentData.get("todayNewStudents"));
            } else {
                stats.put("studentCount", 0);
                stats.put("todayNewStudents", 0);
            }

            // 获取企业统计
            ApiResponse<Map<String, Object>> companyResponse = companyService.getCompanyStats();
            if (companyResponse.getCode() == 200) {
                Map<String, Object> companyData = companyResponse.getData();
                stats.put("companyCount", companyData.get("totalCompanies"));
                stats.put("approvedCompanies", companyData.get("approvedCompanies"));
                stats.put("pendingCompanies", companyData.get("pendingCompanies"));
            } else {
                stats.put("companyCount", 0);
                stats.put("approvedCompanies", 0);
                stats.put("pendingCompanies", 0);
            }

            // 获取职位统计
            ApiResponse<Map<String, Object>> jobResponse = jobService.getJobStats();
            if (jobResponse.getCode() == 200) {
                Map<String, Object> jobData = jobResponse.getData();
                stats.put("jobCount", jobData.get("totalJobs"));
                stats.put("activeJobs", jobData.get("activeJobs"));
                stats.put("pendingJobs", jobData.get("pendingJobs"));
                stats.put("todayNewJobs", jobData.get("todayNewJobs"));
            } else {
                stats.put("jobCount", 0);
                stats.put("activeJobs", 0);
                stats.put("pendingJobs", 0);
                stats.put("todayNewJobs", 0);
            }

            // 获取申请统计
            ApiResponse<Map<String, Object>> applicationResponse = applicationService.getApplicationStats();
            if (applicationResponse.getCode() == 200) {
                Map<String, Object> applicationData = applicationResponse.getData();
                stats.put("applicationCount", applicationData.get("totalApplications"));
                stats.put("todayApplications", applicationData.get("todayApplications"));
            } else {
                stats.put("applicationCount", 0);
                stats.put("todayApplications", 0);
            }

            return ApiResponse.success(stats);

        } catch (Exception e) {
            log.error("获取仪表盘数据失败", e);
            return ApiResponse.error(500, "获取仪表盘数据失败");
        }
    }

    @Override
    public ApiResponse<Map<String, Object>> getSystemOverview() {
        Map<String, Object> overview = new HashMap<>();
        // 这里可以添加更多系统概览数据
        overview.put("systemStatus", "正常运行");
        overview.put("serverTime", System.currentTimeMillis());
        return ApiResponse.success(overview);
    }

    @Override
    public ApiResponse<Map<String, Object>> getChartData() {
        Map<String, Object> chartData = new HashMap<>();
        // 这里可以添加图表数据
        chartData.put("labels", new String[]{"1月", "2月", "3月", "4月", "5月", "6月"});
        chartData.put("values", new int[]{65, 59, 80, 81, 56, 55});
        return ApiResponse.success(chartData);
    }


    @Override
    public DashboardStatsVO getStudentStats(Long studentId) {
        DashboardStatsVO statsVO = new DashboardStatsVO();

        try {
            // 获取学生信息
            Student student = studentMapper.selectById(studentId);
            if (student == null) {
                throw new RuntimeException("学生信息不存在");
            }

            String xuehao = student.getXuehao();

            // 统计已申请职位数量
            Integer applicationCount = jobApplicationMapper.countByStudentXuehao(xuehao);
            statsVO.setApplicationCount(applicationCount != null ? applicationCount : 0);

            // 统计面试邀请数量
            Integer interviewCount = interviewMapper.countByStudentXuehao(xuehao);
            statsVO.setInterviewCount(interviewCount != null ? interviewCount : 0);

            // 统计录取通知数量
            Integer offerCount = admissionMapper.countByStudentXuehao(xuehao);
            statsVO.setOfferCount(offerCount != null ? offerCount : 0);

            // 统计活跃职位数量
            Integer activeJobCount = jobMapper.countActiveJobs1();
            statsVO.setActiveJobCount(activeJobCount != null ? activeJobCount : 0);

        } catch (Exception e) {
            log.error("获取学生统计数据失败，学生ID: {}", studentId, e);
            // 设置默认值
            statsVO.setApplicationCount(0);
            statsVO.setInterviewCount(0);
            statsVO.setOfferCount(0);
            statsVO.setActiveJobCount(0);
        }

        return statsVO;
    }

    @Override
    public List<JobVO> getRecommendJobs(Long studentId) {
        try {
            // 获取学生信息用于推荐
            Student student = studentMapper.selectById(studentId);
            if (student == null) {
                throw new RuntimeException("学生信息不存在");
            }

            String xuexiao = student.getXuexiao();
            String xueli = student.getXueli();

            // 根据学生信息推荐合适的职位
            List<Job> jobs = jobMapper.getRecommendJobs(xuexiao, xueli);

            // 转换为VO并检查是否已申请
            return jobs.stream().map(job -> {
                JobVO jobVO = new JobVO();
                BeanUtils.copyProperties(job, jobVO);

                // 检查是否已申请
                Boolean hasApplied = jobApplicationMapper.checkApplicationExists1(
                        job.getId(), student.getXuehao());
                jobVO.setApplied(hasApplied);

                return jobVO;
            }).collect(Collectors.toList());

        } catch (Exception e) {
            log.error("获取推荐职位失败，学生ID: {}", studentId, e);
            // 返回默认推荐
            List<Job> jobs = jobMapper.getLatestActiveJobs();
            return jobs.stream().map(job -> {
                JobVO jobVO = new JobVO();
                BeanUtils.copyProperties(job, jobVO);
                jobVO.setApplied(false);
                return jobVO;
            }).collect(Collectors.toList());
        }
    }

    @Override
    @Transactional
    public boolean applyJob(Long studentId, Long jobId) {
        try {
            log.info("开始申请职位，学生ID: {}, 职位ID: {}", studentId, jobId);

            // 获取学生信息
            Student student = studentMapper.selectById(studentId);
            if (student == null) {
                log.error("学生信息不存在，学生ID: {}", studentId);
                throw new RuntimeException("学生信息不存在");
            }

            // 获取职位信息
            Job job = jobMapper.selectById(jobId);
            if (job == null) {
                log.error("职位信息不存在，职位ID: {}", jobId);
                throw new RuntimeException("职位信息不存在");
            }

            String xuehao = student.getXuehao();
            log.info("学生学号: {}, 职位名称: {}", xuehao, job.getJianzhimingcheng());

            // 检查是否已经申请过该职位
            Integer applicationCount = jobApplicationMapper.checkApplicationExists(jobId, xuehao);
            boolean hasApplied = applicationCount != null && applicationCount > 0;

            if (hasApplied) {
                log.warn("学生 {} 已经申请过职位 {}", studentId, jobId);
                return false;
            }

            // 创建申请记录
            JobApplication application = new JobApplication();
            long applicationId = System.currentTimeMillis();
            application.setId(applicationId);
            application.setJianzhimingcheng(job.getJianzhimingcheng());
            application.setJianzhifengmian(job.getJianzhifengmian());
            application.setJianzhifenlei(job.getJianzhifenlei());
            application.setQiyezhanghao(job.getQiyezhanghao());
            application.setXuehao(xuehao);
            application.setToudiriqi(new java.sql.Date(System.currentTimeMillis()).toLocalDate());
            application.setSfsh("待审核");
            application.setApplicationStatus("pending");

            log.info("准备插入申请记录: ID={}, 职位={}, 学生={}",
                    applicationId, job.getJianzhimingcheng(), xuehao);

            // 插入申请记录
            int result = jobApplicationMapper.insert(application);
            log.info("插入申请记录结果: {}", result);

            return result > 0;

        } catch (Exception e) {
            log.error("申请职位失败，学生ID: {}, 职位ID: {}", studentId, jobId, e);
            throw new RuntimeException("申请职位失败: " + e.getMessage(), e);
        }
    }

    /**
     * 生成ID（模拟方法，实际项目中应该使用分布式ID生成器）
     */
    private Long generateId() {
        return System.currentTimeMillis();
    }


    //---------------------------
    @Override
    public DashboardStats getCompanyStats(String qiyezhanghao) {
        try {
            DashboardStats stats = dashboardMapper.selectCompanyStats(qiyezhanghao);
            if (stats == null) {
                stats = new DashboardStats();
                stats.setRecruitmentCount(0);
                stats.setApplicationCount(0);
                stats.setInterviewCount(0);
                stats.setAdmissionCount(0);
                stats.setPendingReviewCount(0);
                stats.setPendingInterviewCount(0);
            }
            log.info("获取企业 {} 统计数据: {}", qiyezhanghao, stats);
            return stats;
        } catch (Exception e) {
            log.error("获取企业统计数据失败: {}", e.getMessage(), e);
            DashboardStats stats = new DashboardStats();
            stats.setRecruitmentCount(0);
            stats.setApplicationCount(0);
            stats.setInterviewCount(0);
            stats.setAdmissionCount(0);
            stats.setPendingReviewCount(0);
            stats.setPendingInterviewCount(0);
            return stats;
        }
    }

    @Override
    public List<ApplicationTrend> getApplicationTrend(String qiyezhanghao) {
        try {
            List<ApplicationTrend> trends = dashboardMapper.selectApplicationTrend(qiyezhanghao);
            log.info("获取企业 {} 投递趋势数据，共 {} 条", qiyezhanghao, trends.size());
            return trends;
        } catch (Exception e) {
            log.error("获取投递趋势数据失败: {}", e.getMessage(), e);
            return List.of();
        }
    }

    @Override
    public List<PositionDistribution> getPositionDistribution(String qiyezhanghao) {
        try {
            List<PositionDistribution> distribution = dashboardMapper.selectPositionDistribution(qiyezhanghao);
            log.info("获取企业 {} 岗位分布数据，共 {} 条", qiyezhanghao, distribution.size());
            return distribution;
        } catch (Exception e) {
            log.error("获取岗位分布数据失败: {}", e.getMessage(), e);
            return List.of();
        }
    }

    @Override
    public List<RecentApplication> getRecentApplications(String qiyezhanghao, Integer limit) {
        try {
            if (limit == null || limit <= 0) {
                limit = 5; // 默认5条
            }
            List<RecentApplication> applications = dashboardMapper.selectRecentApplications(qiyezhanghao, limit);
            log.info("获取企业 {} 最近投递记录，共 {} 条", qiyezhanghao, applications.size());
            return applications;
        } catch (Exception e) {
            log.error("获取最近投递记录失败: {}", e.getMessage(), e);
            return List.of();
        }
    }

    @Override
    public List<PendingTask> getPendingTasks(String qiyezhanghao) {
        try {
            List<PendingTask> tasks = dashboardMapper.selectPendingTasks(qiyezhanghao);
            log.info("获取企业 {} 待处理事项，共 {} 条", qiyezhanghao, tasks.size());
            return tasks;
        } catch (Exception e) {
            log.error("获取待处理事项失败: {}", e.getMessage(), e);
            return List.of();
        }
    }

    @Override
    public Map<String, Object> getDashboardData(String qiyezhanghao) {
        Map<String, Object> dashboardData = new HashMap<>();

        try {
            // 1. 统计数据
            DashboardStats stats = getCompanyStats(qiyezhanghao);
            dashboardData.put("stats", stats);

            // 2. 投递趋势数据
            List<ApplicationTrend> trends = getApplicationTrend(qiyezhanghao);
            dashboardData.put("applicationTrend", trends);

            // 3. 岗位分布数据
            List<PositionDistribution> distribution = getPositionDistribution(qiyezhanghao);
            dashboardData.put("positionDistribution", distribution);

            // 4. 最近投递记录
            List<RecentApplication> recentApplications = getRecentApplications(qiyezhanghao, 3);
            dashboardData.put("recentApplications", recentApplications);

            // 5. 待处理事项
            List<PendingTask> pendingTasks = getPendingTasks(qiyezhanghao);
            dashboardData.put("pendingTasks", pendingTasks);

            log.info("获取企业 {} 完整仪表盘数据成功", qiyezhanghao);
        } catch (Exception e) {
            log.error("获取仪表盘数据失败: {}", e.getMessage(), e);
            // 设置默认空数据
            dashboardData.put("stats", new DashboardStats());
            dashboardData.put("applicationTrend", List.of());
            dashboardData.put("positionDistribution", List.of());
            dashboardData.put("recentApplications", List.of());
            dashboardData.put("pendingTasks", List.of());
        }

        return dashboardData;
    }
}