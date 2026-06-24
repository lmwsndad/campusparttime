package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.entity.News;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface NewsMapper{


    /**
     * 招聘资讯Mapper接口
     */

        /**
         * 分页查询招聘资讯
         * @param category 分类
         * @param status 状态
         * @param startDate 开始日期
         * @param endDate 结束日期
         * @return 资讯列表
         */
        @Select("<script>" +
                "SELECT * FROM news WHERE 1=1 " +
                "<if test='category != null and category != \"\"'>" +
                "   AND typename = #{category} " +
                "</if>" +
                "<if test='status != null and status != \"\"'>" +
                "   AND news_status = #{status} " +
                "</if>" +
                "<if test='startDate != null and startDate != \"\"'>" +
                "   AND DATE(addtime) >= #{startDate} " +
                "</if>" +
                "<if test='endDate != null and endDate != \"\"'>" +
                "   AND DATE(addtime) &lt;= #{endDate} " +
                "</if>" +
                "ORDER BY addtime DESC" +
                "</script>")
        List<News> findNewsByCondition(@Param("category") String category,
                                       @Param("status") String status,
                                       @Param("startDate") String startDate,
                                       @Param("endDate") String endDate);

        /**
         * 根据ID查询资讯
         * @param id 资讯ID
         * @return 资讯信息
         */
        @Select("SELECT * FROM news WHERE id = #{id}")
        News findById(Long id);

        /**
         * 插入新资讯
         * @param news 资讯信息
         * @return 影响行数
         */
        @Insert("INSERT INTO news (id, addtime, title, introduction, typename, name, " +
                "headportrait, clicknum, clicktime, thumbsupnum, crazilynum, storeupnum, " +
                "picture, content, news_status) " +
                "VALUES (#{id}, #{addtime}, #{title}, #{introduction}, #{typename}, #{name}, " +
                "#{headportrait}, #{clicknum}, #{clicktime}, #{thumbsupnum}, #{crazilynum}, " +
                "#{storeupnum}, #{picture}, #{content}, #{newsStatus})")
        int insert(News news);

        /**
         * 更新资讯
         * @param news 资讯信息
         * @return 影响行数
         */
        @Update("UPDATE news SET title = #{title}, introduction = #{introduction}, " +
                "typename = #{typename}, name = #{name}, headportrait = #{headportrait}, " +
                "picture = #{picture}, content = #{content}, news_status = #{newsStatus} " +
                "WHERE id = #{id}")
        int update(News news);

        /**
         * 删除资讯
         * @param id 资讯ID
         * @return 影响行数
         */
        @Delete("DELETE FROM news WHERE id = #{id}")
        int delete(Long id);

        /**
         * 更新资讯状态
         * @param id 资讯ID
         * @param status 状态
         * @return 影响行数
         */
        @Update("UPDATE news SET news_status = #{status} WHERE id = #{id}")
        int updateStatus(@Param("id") Long id, @Param("status") String status);


        /**
         * 分页查询资讯
         */
        @Select("<script>" +
                "SELECT * FROM news WHERE news_status = 'published' " +
                "<if test='typename != null and typename != \"\"'>" +
                "   AND typename = #{typename} " +
                "</if>" +
                "ORDER BY addtime DESC " +
                "LIMIT #{offset}, #{size}" +
                "</script>")
        List<News> findNewsByPage(@Param("typename") String typename,
                                  @Param("status") String status,
                                  @Param("offset") int offset,
                                  @Param("size") int size);

        /**
         * 统计资讯数量
         */
        @Select("<script>" +
                "SELECT COUNT(*) FROM news WHERE news_status = 'published' " +
                "<if test='typename != null and typename != \"\"'>" +
                "   AND typename = #{typename} " +
                "</if>" +
                "</script>")
        Long countNewsByCondition(@Param("typename") String typename,
                                  @Param("status") String status);


        /**
         * 增加点击量
         */
        @Update("UPDATE news SET clicknum = clicknum + 1, clicktime = NOW() WHERE id = #{id}")
        int incrementClickCount(Long id);

        /**
         * 增加点赞数
         */
        @Update("UPDATE news SET thumbsupnum = thumbsupnum + 1 WHERE id = #{id}")
        int incrementThumbsUp(Long id);

        /**
         * 增加收藏数
         */
        @Update("UPDATE news SET storeupnum = storeupnum + 1 WHERE id = #{id}")
        int incrementStoreUp(Long id);


        /**
         * 减少点赞数
         */
        @Update("UPDATE news SET thumbsupnum = thumbsupnum - 1 WHERE id = #{id} AND thumbsupnum > 0")
        int decrementThumbsUp(Long id);

        /**
         * 减少收藏数
         */
        @Update("UPDATE news SET storeupnum = storeupnum - 1 WHERE id = #{id} AND storeupnum > 0")
        int decrementStoreUp(Long id);
}