package com.chaohu.campusparttime.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;
@Mapper
public interface ResetPasswordMapper {
    /**
     * 重置用户密码
     * @param studentId 用户ID
     * @param newPassword 新密码（已加密）
     * @return 更新影响的行数
     */
    @Update("UPDATE student SET mima = #{newPassword} WHERE id = #{studentId}")
    int resetStudentPassword(@Param("studentId") Long studentId, @Param("newPassword") String newPassword);

    @Update("UPDATE student SET mima = #{newPassword} WHERE id = #{companyId}")
    int resetCompanyPassword(@Param("companyId") Long companyId, @Param("newPassword") String newPassword);
}
