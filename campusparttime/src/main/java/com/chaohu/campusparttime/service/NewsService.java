package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.PageResult;
import com.chaohu.campusparttime.entity.News;
import java.util.List;
import java.util.Map;

public interface NewsService {




        /**
         * 分页查询招聘资讯
         * @param category 分类
         * @param status 状态
         * @param startDate 开始日期
         * @param endDate 结束日期
         * @return 资讯列表
         */
        List<News> getNewsByCondition(String category, String status,
                                      String startDate, String endDate);

        /**
         * 根据ID获取资讯
         * @param id 资讯ID
         * @return 资讯信息
         */
        News getNewsById(Long id);

        /**
         * 创建招聘资讯
         * @param news 资讯信息
         * @return 是否成功
         */
        boolean createNews(News news);

        /**
         * 更新招聘资讯
         * @param id 资讯ID
         * @param news 资讯信息
         * @return 是否成功
         */
        boolean updateNews(Long id, News news);

        /**
         * 更新资讯状态
         * @param id 资讯ID
         * @param status 新状态
         * @return 是否成功
         */
        boolean updateNewsStatus(Long id, String status);

        /**
         * 删除资讯
         * @param id 资讯ID
         * @return 是否成功
         */
        boolean deleteNews(Long id);

        //-------------------
        /**
         * 分页查询资讯
         */
        PageResult<News> getNewsByPage(Integer page, Integer size, String typename);


        /**
         * 增加点击量
         */
        boolean incrementClickCount(Long id);

        /**
         * 增加点赞数
         */
        boolean incrementThumbsUp(Long id);

        /**
         * 增加收藏数
         */
        boolean incrementStoreUp(Long id);

        /**
         * 获取资讯分类
         */
        Map<String, Object> getNewsCategories();
}
