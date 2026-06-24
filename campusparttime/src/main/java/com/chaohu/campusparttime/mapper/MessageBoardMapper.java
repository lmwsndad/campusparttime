//package com.chaohu.campusparttime.mapper;
//
//import com.chaohu.campusparttime.entity.MessageBoard;
//import com.baomidou.mybatisplus.core.mapper.BaseMapper;
//import org.apache.ibatis.annotations.Mapper;
//import org.apache.ibatis.annotations.Param;
//import org.apache.ibatis.annotations.Select;
//import org.apache.ibatis.annotations.Update;
//import java.util.List;
//
//@Mapper
//public interface MessageBoardMapper extends BaseMapper<MessageBoard> {
//
//    @Select("SELECT * FROM message_board WHERE userid = #{userId} ORDER BY addtime DESC")
//    List<MessageBoard> selectByUserId(@Param("userId") Long userId);
//
//    @Select("SELECT * FROM message_board WHERE status = #{status} ORDER BY addtime DESC")
//    List<MessageBoard> selectByStatus(@Param("status") String status);
//
//    @Update("UPDATE message_board SET reply = #{reply}, reply_time = NOW(), status = 'replied' WHERE id = #{id}")
//    int updateReply(@Param("id") Long id, @Param("reply") String reply);
//
//    @Select("SELECT COUNT(*) FROM message_board WHERE status = 'pending'")
//    int countPendingMessages();
//
//
//
//
//}
package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.entity.MessageBoard;
import com.chaohu.campusparttime.dto.MessageQueryDTO;
import com.chaohu.campusparttime.dto.MessageVO;
import com.chaohu.campusparttime.dto.MessageStatsDTO;
import org.apache.ibatis.annotations.*;
import java.util.List;

/**
 * 留言板Mapper接口
 */
@Mapper
public interface MessageBoardMapper {

    /**
     * 根据ID查询留言
     *
     * @param id 留言ID
     * @return 留言实体
     */
    @Select("SELECT * FROM message_board WHERE id = #{id}")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "addtime", column = "addtime"),
            @Result(property = "userid", column = "userid"),
            @Result(property = "username", column = "username"),
            @Result(property = "content", column = "content"),
            @Result(property = "reply", column = "reply"),
            @Result(property = "replyTime", column = "reply_time"),
            @Result(property = "messageType", column = "message_type"),
            @Result(property = "status", column = "status")
    })
    MessageBoard selectById(Long id);

    /**
     * 查询留言列表（带分页和条件）
     *
     * @param queryDTO 查询条件
     * @return 留言列表
     */
    @Select("<script>" +
            "SELECT mb.*, " +
            "CASE " +
            "   WHEN s.xuehao IS NOT NULL THEN 'student' " +
            "   WHEN c.qiyezhanghao IS NOT NULL THEN 'company' " +
            "   ELSE 'unknown' " +
            "END as user_type, " +
            "COALESCE(s.touxiang, c.yingyezhizhao) as avatar " +
            "FROM message_board mb " +
            "LEFT JOIN student s ON mb.userid = s.id " +
            "LEFT JOIN company c ON mb.userid = c.id " +
            "WHERE 1=1 " +
            "<if test='replyStatus != null and replyStatus == \"pending\"'>" +
            "   AND (mb.reply IS NULL OR mb.reply = '')" +
            "</if>" +
            "<if test='replyStatus != null and replyStatus == \"replied\"'>" +
            "   AND mb.reply IS NOT NULL AND mb.reply != ''" +
            "</if>" +
            "<if test='startTime != null'>" +
            "   AND mb.addtime &gt;= #{startTime}" +
            "</if>" +
            "<if test='endTime != null'>" +
            "   AND mb.addtime &lt;= #{endTime}" +
            "</if>" +
            "<if test='keyword != null and keyword != \"\"'>" +
            "   AND (mb.content LIKE CONCAT('%', #{keyword}, '%') OR mb.username LIKE CONCAT('%', #{keyword}, '%'))" +
            "</if>" +
            "<if test='userType != null and userType != \"\"'>" +
            "   AND (" +
            "       (#{userType} = 'student' AND s.xuehao IS NOT NULL) OR " +
            "       (#{userType} = 'company' AND c.qiyezhanghao IS NOT NULL)" +
            "   )" +
            "</if>" +
            "<if test='messageType != null and messageType != \"\"'>" +
            "   AND mb.message_type = #{messageType}" +
            "</if>" +
            "ORDER BY mb.addtime DESC " +
            "LIMIT #{size} OFFSET #{offset}" +
            "</script>")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "userid", column = "userid"),
            @Result(property = "username", column = "username"),
            @Result(property = "content", column = "content"),
            @Result(property = "reply", column = "reply"),
            @Result(property = "replyTime", column = "reply_time"),
            @Result(property = "messageType", column = "message_type"),
            @Result(property = "status", column = "status"),
            @Result(property = "createTime", column = "addtime"),
            @Result(property = "avatar", column = "avatar"),
            @Result(property = "userType", column = "user_type")
    })
    List<MessageVO> selectMessageList(MessageQueryDTO queryDTO);

    /**
     * 查询留言总数
     *
     * @param queryDTO 查询条件
     * @return 总数
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM message_board mb " +
            "LEFT JOIN student s ON mb.userid = s.id " +
            "LEFT JOIN company c ON mb.userid = c.id " +
            "WHERE 1=1 " +
            "<if test='replyStatus != null and replyStatus == \"pending\"'>" +
            "   AND (mb.reply IS NULL OR mb.reply = '')" +
            "</if>" +
            "<if test='replyStatus != null and replyStatus == \"replied\"'>" +
            "   AND mb.reply IS NOT NULL AND mb.reply != ''" +
            "</if>" +
            "<if test='startTime != null'>" +
            "   AND mb.addtime &gt;= #{startTime}" +
            "</if>" +
            "<if test='endTime != null'>" +
            "   AND mb.addtime &lt;= #{endTime}" +
            "</if>" +
            "<if test='keyword != null and keyword != \"\"'>" +
            "   AND (mb.content LIKE CONCAT('%', #{keyword}, '%') OR mb.username LIKE CONCAT('%', #{keyword}, '%'))" +
            "</if>" +
            "<if test='userType != null and userType != \"\"'>" +
            "   AND (" +
            "       (#{userType} = 'student' AND s.xuehao IS NOT NULL) OR " +
            "       (#{userType} = 'company' AND c.qiyezhanghao IS NOT NULL)" +
            "   )" +
            "</if>" +
            "<if test='messageType != null and messageType != \"\"'>" +
            "   AND mb.message_type = #{messageType}" +
            "</if>" +
            "</script>")
    long countMessages(MessageQueryDTO queryDTO);

    /**
     * 更新留言回复
     *
     * @param id    留言ID
     * @param reply 回复内容
     * @return 更新结果
     */
    @Update("UPDATE message_board SET reply = #{reply}, reply_time = NOW(), status = 'replied' WHERE id = #{id}")
    int updateReply(@Param("id") Long id, @Param("reply") String reply);

    /**
     * 删除留言
     *
     * @param id 留言ID
     * @return 删除结果
     */
    @Delete("DELETE FROM message_board WHERE id = #{id}")
    int deleteById(Long id);

    /**
     * 批量删除留言
     *
     * @param ids 留言ID列表
     * @return 删除结果
     */
    @Delete("<script>" +
            "DELETE FROM message_board WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int batchDelete(@Param("ids") List<Long> ids);

    /**
     * 获取留言统计信息
     *
     * @return 统计信息
     */
    @Select("SELECT " +
            "COUNT(*) as totalCount, " +
            "COUNT(CASE WHEN reply IS NULL OR reply = '' THEN 1 END) as pendingCount, " +
            "COUNT(CASE WHEN reply IS NOT NULL AND reply != '' THEN 1 END) as repliedCount " +
            "FROM message_board")
    MessageStatsDTO selectMessageStats();



    //--------------------------
    /**
     * 新增留言
     *
     * @param message 留言实体
     * @return 插入结果
     */
    @Insert("INSERT INTO message_board (id, addtime, userid, username, content, message_type, status) " +
            "VALUES (#{id}, #{addtime}, #{userid}, #{username}, #{content}, #{messageType}, #{status})")
    int insert(MessageBoard message);

    /**
     * 更新留言内容
     *
     * @param id 留言ID
     * @param content 留言内容
     * @return 更新结果
     */
    @Update("UPDATE message_board SET content = #{content} WHERE id = #{id}")
    int updateContent(@Param("id") Long id, @Param("content") String content);
}

