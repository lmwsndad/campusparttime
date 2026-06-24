//package com.chaohu.campusparttime.service.impl;
//
//import com.chaohu.campusparttime.service.NewsService;
//import com.chaohu.campusparttime.dto.ApiResponse;
//import com.chaohu.campusparttime.entity.News;
//import com.chaohu.campusparttime.mapper.NewsMapper;
//import com.chaohu.campusparttime.util.IDGenerator;
//import com.chaohu.campusparttime.exception.BusinessException;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import org.springframework.util.StringUtils;
//
//import java.time.LocalDateTime;
//import java.util.Date;
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class NewsServiceImpl implements NewsService {
//
//    private final NewsMapper newsMapper;
//
//    @Override
//    public ApiResponse<List<News>> getAllNews() {
//        List<News> newsList = newsMapper.selectList(null);
//        return ApiResponse.success(newsList);
//    }
//
//    @Override
//    @Transactional
//    public ApiResponse<?> updateNews(Long id, News news) {
//        try {
//            // 1. 基础参数校验
//            ApiResponse<?> validationResult = validateParameters(id, news);
//            if (validationResult != null) {
//                return validationResult;
//            }
//
//            // 2. 检查资讯是否存在
//            News existingNews = newsMapper.selectById(id);
//            if (existingNews == null) {
//                return ApiResponse.error(404, "未找到ID为 " + id + " 的招聘资讯");
//            }
//
//            // 3. 构建安全的更新对象
//            News updateNews = buildSafeUpdateNews(existingNews, news);
//
//            // 4. 执行更新操作
//            int result = newsMapper.updateById(updateNews);
//            if (result > 0) {
//                News updatedNews = newsMapper.selectById(id);
//                // 记录操作日志
//                // log.info("招聘资讯更新成功, ID: {}, 标题: {}", id, updatedNews.getTitle());
//                return ApiResponse.success("招聘资讯更新成功", updatedNews);
//            } else {
//                // log.warn("招聘资讯更新失败, ID: {}", id);
//                return ApiResponse.error(500, "招聘资讯更新失败，请稍后重试");
//            }
//
//        } catch (Exception e) {
//            // log.error("更新招聘资讯异常, ID: {}, 错误: {}", id, e.getMessage(), e);
//            return ApiResponse.error(500, "系统错误，招聘资讯更新失败");
//        }
//    }
//
//    /**
//     * 参数校验
//     */
//    private ApiResponse<?> validateParameters(Long id, News news) {
//        if (id == null || id <= 0) {
//            return ApiResponse.error(400, "资讯ID不能为空且必须大于0");
//        }
//
//        if (news == null) {
//            return ApiResponse.error(400, "资讯数据不能为空");
//        }
//
//        // 标题校验
//        if (!StringUtils.hasText(news.getTitle())) {
//            return ApiResponse.error(400, "资讯标题不能为空");
//        }
//        if (news.getTitle().length() > 200) {
//            return ApiResponse.error(400, "资讯标题长度不能超过200个字符");
//        }
//
//        // 内容校验
//        if (!StringUtils.hasText(news.getContent())) {
//            return ApiResponse.error(400, "资讯内容不能为空");
//        }
//
//        // 简介校验
//        if (news.getIntroduction() != null && news.getIntroduction().length() > 500) {
//            return ApiResponse.error(400, "资讯简介长度不能超过500个字符");
//        }
//
//        // 资讯状态校验
//        if (news.getNewsStatus() != null &&
//                !isValidNewsStatus(news.getNewsStatus())) {
//            return ApiResponse.error(400, "资讯状态值不合法");
//        }
//
//        return null;
//    }
//
//    /**
//     * 校验资讯状态是否合法
//     */
//    private boolean isValidNewsStatus(String status) {
//        return "published".equals(status) || "draft".equals(status) ||
//                "pending".equals(status) || "rejected".equals(status);
//    }
//
//    /**
//     * 构建安全的更新对象，保护重要字段
//     */
//    private News buildSafeUpdateNews(News existingNews, News newNews) {
//        News updateNews = new News();
//
//        // 设置ID
//        updateNews.setId(existingNews.getId());
//
//        // 允许更新的字段
//        updateNews.setTitle(newNews.getTitle());
//        updateNews.setContent(newNews.getContent());
//        updateNews.setIntroduction(newNews.getIntroduction());
//        updateNews.setTypename(newNews.getTypename());
//        updateNews.setPicture(newNews.getPicture());
//        updateNews.setHeadportrait(newNews.getHeadportrait());
//        updateNews.setNewsStatus(newNews.getNewsStatus());
//
//        // 保护重要字段不被覆盖
//        updateNews.setAddtime(existingNews.getAddtime()); // 创建时间
//        updateNews.setName(existingNews.getName()); // 发布人
//        updateNews.setClicknum(existingNews.getClicknum()); // 点击量
//        updateNews.setClicktime(existingNews.getClicktime()); // 最后点击时间
//        updateNews.setThumbsupnum(existingNews.getThumbsupnum()); // 点赞数
//        updateNews.setCrazilynum(existingNews.getCrazilynum()); // 踩数
//        updateNews.setStoreupnum(existingNews.getStoreupnum()); // 收藏数
//
//        return updateNews;
//    }
//
//    /**
//     * 部分更新招聘资讯（只更新非空字段）
//     */
//    public ApiResponse<?> partialUpdateNews(Long id, News news) {
//        try {
//            if (id == null || id <= 0) {
//                return ApiResponse.error(400, "资讯ID不能为空且必须大于0");
//            }
//
//            // 检查资讯是否存在
//            News existingNews = newsMapper.selectById(id);
//            if (existingNews == null) {
//                return ApiResponse.error(404, "未找到ID为 " + id + " 的招聘资讯");
//            }
//
//            // 只更新传入的字段
//            boolean hasUpdate = false;
//            if (StringUtils.hasText(news.getTitle())) {
//                existingNews.setTitle(news.getTitle());
//                hasUpdate = true;
//            }
//            if (StringUtils.hasText(news.getContent())) {
//                existingNews.setContent(news.getContent());
//                hasUpdate = true;
//            }
//            if (StringUtils.hasText(news.getIntroduction())) {
//                existingNews.setIntroduction(news.getIntroduction());
//                hasUpdate = true;
//            }
//            if (StringUtils.hasText(news.getTypename())) {
//                existingNews.setTypename(news.getTypename());
//                hasUpdate = true;
//            }
//            if (StringUtils.hasText(news.getPicture())) {
//                existingNews.setPicture(news.getPicture());
//                hasUpdate = true;
//            }
//            if (StringUtils.hasText(news.getHeadportrait())) {
//                existingNews.setHeadportrait(news.getHeadportrait());
//                hasUpdate = true;
//            }
//            if (StringUtils.hasText(news.getNewsStatus())) {
//                existingNews.setNewsStatus(news.getNewsStatus());
//                hasUpdate = true;
//            }
//
//            if (!hasUpdate) {
//                return ApiResponse.error(400, "没有需要更新的字段");
//            }
//
//            int result = newsMapper.updateById(existingNews);
//            if (result > 0) {
//                News updatedNews = newsMapper.selectById(id);
//                return ApiResponse.success("资讯更新成功", updatedNews);
//            } else {
//                return ApiResponse.error(500, "资讯更新失败");
//            }
//
//        } catch (Exception e) {
//            return ApiResponse.error(500, "系统错误，资讯更新失败");
//        }
//    }
//    @Override
//    public ApiResponse<List<News>> getNewsByType(String type) {
//        if (type == null || type.trim().isEmpty()) {
//            throw BusinessException.of("资讯类型不能为空");
//        }
//
//        List<News> newsList = newsMapper.selectByType(type.trim());
//        return ApiResponse.success(newsList);
//    }
//
//    @Override
//    public ApiResponse<List<News>> getLatestNews(int limit) {
//        if (limit <= 0 || limit > 50) {
//            limit = 10;
//        }
//
//        List<News> newsList = newsMapper.selectLatestNews(limit);
//        return ApiResponse.success(newsList);
//    }
//
//    @Override
//    public ApiResponse<News> getNewsDetail(Long id) {
//        News news = newsMapper.selectById(id);
//        if (news == null) {
//            throw BusinessException.DATA_NOT_FOUND;
//        }
//
//        if (!"published".equals(news.getNewsStatus())) {
//            throw BusinessException.of("该资讯未发布");
//        }
//
//        // 增加点击量
//        newsMapper.incrementClickCount(id);
//
//        return ApiResponse.success(news);
//    }
//
//    @Override
//    public ApiResponse<?> createNews(News news) {
//        if (news.getTitle() == null || news.getTitle().trim().isEmpty()) {
//            throw BusinessException.of("资讯标题不能为空");
//        }
//        if (news.getContent() == null || news.getContent().trim().isEmpty()) {
//            throw BusinessException.of("资讯内容不能为空");
//        }
//
//        news.setId(IDGenerator.generateId());
//        news.setClicknum(0);
//        news.setThumbsupnum(0);
//        news.setCrazilynum(0);
//        news.setStoreupnum(0);
//        news.setNewsStatus("published");
//        news.setClicktime(LocalDateTime.now());
//
//        int result = newsMapper.insert(news);
//        if (result > 0) {
//            return ApiResponse.success("资讯发布成功");
//        } else {
//            throw BusinessException.OPERATION_FAILED;
//        }
//    }
//
//    @Override
//    public ApiResponse<?> updateNews(News news) {
//        News existing = newsMapper.selectById(news.getId());
//        if (existing == null) {
//            throw BusinessException.DATA_NOT_FOUND;
//        }
//
//        int result = newsMapper.updateById(news);
//        if (result > 0) {
//            return ApiResponse.success("资讯更新成功");
//        } else {
//            throw BusinessException.OPERATION_FAILED;
//        }
//    }
//
//    @Override
//    public ApiResponse<?> deleteNews(Long id) {
//        News news = newsMapper.selectById(id);
//        if (news == null) {
//            throw BusinessException.DATA_NOT_FOUND;
//        }
//
//        int result = newsMapper.deleteById(id);
//        if (result > 0) {
//            return ApiResponse.success("资讯删除成功");
//        } else {
//            throw BusinessException.OPERATION_FAILED;
//        }
//    }
//
//    @Override
//    public ApiResponse<?> incrementClickCount(Long id) {
//        News news = newsMapper.selectById(id);
//        if (news == null) {
//            throw BusinessException.DATA_NOT_FOUND;
//        }
//
//        int result = newsMapper.incrementClickCount(id);
//        if (result > 0) {
//            return ApiResponse.success("点击计数更新成功");
//        } else {
//            throw BusinessException.OPERATION_FAILED;
//        }
//    }
//
//    @Override
//    public ApiResponse<?> likeNews(Long id) {
//        News news = newsMapper.selectById(id);
//        if (news == null) {
//            throw BusinessException.DATA_NOT_FOUND;
//        }
//
//        int result = newsMapper.incrementThumbsUp(id);
//        if (result > 0) {
//            return ApiResponse.success("点赞成功");
//        } else {
//            throw BusinessException.OPERATION_FAILED;
//        }
//    }
//
//    @Override
//    public ApiResponse<?> dislikeNews(Long id) {
//        News news = newsMapper.selectById(id);
//        if (news == null) {
//            throw BusinessException.DATA_NOT_FOUND;
//        }
//
//        int result = newsMapper.incrementCrazily(id);
//        if (result > 0) {
//            return ApiResponse.success("点踩成功");
//        } else {
//            throw BusinessException.OPERATION_FAILED;
//        }
//    }
//
//    @Override
//    public ApiResponse<?> changeNewsStatus(Long id, String status) {
//        News news = newsMapper.selectById(id);
//        if (news == null) {
//            throw BusinessException.DATA_NOT_FOUND;
//        }
//
//        if (!"published".equals(status) && !"draft".equals(status)) {
//            throw BusinessException.of("无效的资讯状态");
//        }
//
//        news.setNewsStatus(status);
//        int result = newsMapper.updateById(news);
//        if (result > 0) {
//            String message = "published".equals(status) ? "资讯发布成功" : "资讯保存为草稿成功";
//            return ApiResponse.success(message);
//        } else {
//            throw BusinessException.OPERATION_FAILED;
//        }
//    }
//
//    @Override
//    public ApiResponse<List<News>> getNewsByStatus(String status) {
//        if (status == null || status.trim().isEmpty()) {
//            throw BusinessException.of("状态参数不能为空");
//        }
//
//        List<News> allNews = newsMapper.selectList(null);
//        List<News> filteredNews = allNews.stream()
//                .filter(news -> status.equals(news.getNewsStatus()))
//                .collect(java.util.stream.Collectors.toList());
//
//        return ApiResponse.success(filteredNews);
//    }
//
//    @Override
//    public ApiResponse<Integer> getPublishedNewsCount() {
//        int count = newsMapper.countPublishedNews();
//        return ApiResponse.success(count);
//    }
//}
package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.dto.PageResult;
import com.chaohu.campusparttime.entity.News;
import com.chaohu.campusparttime.mapper.NewsMapper;
import com.chaohu.campusparttime.service.NewsService;
import com.chaohu.campusparttime.service.UserOperationService;
import com.chaohu.campusparttime.util.UserContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 招聘资讯服务实现类
 */
@Service
@Transactional
public class NewsServiceImpl implements NewsService {

    @Autowired
    private NewsMapper newsMapper;
    @Autowired
    private UserOperationService userOperationService;

    @Override
    public List<News> getNewsByCondition(String category, String status,
                                         String startDate, String endDate) {
        return newsMapper.findNewsByCondition(category, status, startDate, endDate);
    }

//    @Override
//    public News getNewsById(Long id) {
//        return newsMapper.findById(id);
//    }

    @Override
    public boolean createNews(News news) {
        // 设置默认值
        if (news.getClicknum() == null) {
            news.setClicknum(0);
        }
        if (news.getThumbsupnum() == null) {
            news.setThumbsupnum(0);
        }
        if (news.getCrazilynum() == null) {
            news.setCrazilynum(0);
        }
        if (news.getStoreupnum() == null) {
            news.setStoreupnum(0);
        }

        // 设置ID
        if (news.getId() == null) {
            news.setId(generateId());
        }
        news.setAddtime(LocalDateTime.now());
        int result = newsMapper.insert(news);
        return result > 0;
    }

    @Override
    public boolean updateNews(Long id, News news) {
        news.setId(id);
        int result = newsMapper.update(news);
        return result > 0;
    }

    @Override
    public boolean updateNewsStatus(Long id, String status) {
        News news = newsMapper.findById(id);
        if (news == null) {
            throw new RuntimeException("资讯不存在");
        }

        int result = newsMapper.updateStatus(id, status);
        return result > 0;
    }

    @Override
    public boolean deleteNews(Long id) {
        News news = newsMapper.findById(id);
        if (news == null) {
            throw new RuntimeException("资讯不存在");
        }

        int result = newsMapper.delete(id);
        return result > 0;
    }

    /**
     * 生成ID
     */
    private Long generateId() {
        return System.currentTimeMillis();
    }












    @Override
    @Transactional
    public boolean incrementThumbsUp(Long id) {
        // 从请求上下文获取真实用户ID
        Long currentUserId = UserContext.getCurrentUserId();

        // 检查是否已经点赞
        if (userOperationService.hasUserOperated(currentUserId, "news", id, "like")) {
            // 已经点赞过，执行取消点赞
            boolean cancelSuccess = userOperationService.cancelUserOperation(currentUserId, "news", id, "like");
            if (cancelSuccess) {
                return newsMapper.decrementThumbsUp(id) > 0;
            }
            return false;
        } else {
            // 未点赞过，执行点赞
            boolean recordSuccess = userOperationService.recordUserOperation(
                    currentUserId,
                    UserContext.getCurrentUserRole(),
                    "news",
                    id,
                    "like"
            );
            if (recordSuccess) {
                return newsMapper.incrementThumbsUp(id) > 0;
            }
            return false;
        }
    }

    @Override
    @Transactional
    public boolean incrementStoreUp(Long id) {
        // 从请求上下文获取真实用户ID
        Long currentUserId = UserContext.getCurrentUserId();

        // 检查是否已经收藏
        if (userOperationService.hasUserOperated(currentUserId, "news", id, "collect")) {
            // 已经收藏过，执行取消收藏
            boolean cancelSuccess = userOperationService.cancelUserOperation(currentUserId, "news", id, "collect");
            if (cancelSuccess) {
                return newsMapper.decrementStoreUp(id) > 0;
            }
            return false;
        } else {
            // 未收藏过，执行收藏
            boolean recordSuccess = userOperationService.recordUserOperation(
                    currentUserId,
                    UserContext.getCurrentUserRole(),
                    "news",
                    id,
                    "collect"
            );
            if (recordSuccess) {
                return newsMapper.incrementStoreUp(id) > 0;
            }
            return false;
        }
    }

    @Override
    public PageResult<News> getNewsByPage(Integer page, Integer size, String typename) {
        int offset = (page - 1) * size;

        List<News> newsList = newsMapper.findNewsByPage(typename, "published", offset, size);
        Long total = newsMapper.countNewsByCondition(typename, "published");

        // 检查用户操作状态
        Long currentUserId = UserContext.getCurrentUserId();
        for (News news : newsList) {
            news.setLiked(userOperationService.hasUserOperated(currentUserId, "news", news.getId(), "like"));
            news.setCollected(userOperationService.hasUserOperated(currentUserId, "news", news.getId(), "collect"));
        }

        PageResult<News> result = new PageResult<>();
        result.setList(newsList);
        result.setTotal(total);
        result.setPage(page);
        result.setSize(size);

        return result;
    }

    @Override
    public News getNewsById(Long id) {
        News news = newsMapper.findById(id);
        if (news != null) {
            // 检查用户操作状态
            Long currentUserId = UserContext.getCurrentUserId();
            news.setLiked(userOperationService.hasUserOperated(currentUserId, "news", id, "like"));
            news.setCollected(userOperationService.hasUserOperated(currentUserId, "news", id, "collect"));
        }
        return news;
    }





    @Override
    @Transactional
    public boolean incrementClickCount(Long id) {
        return newsMapper.incrementClickCount(id) > 0;
    }



    @Override
    public Map<String, Object> getNewsCategories() {
        Map<String, Object> result = new HashMap<>();

        // 这里可以添加分类统计逻辑
        result.put("industry", "行业动态");
        result.put("policy", "就业政策");
        result.put("skill", "求职技巧");
        result.put("company", "企业招聘");

        return result;
    }



}
