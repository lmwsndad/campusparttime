package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.entity.Admin;
import org.apache.ibatis.annotations.*;

@Mapper
public interface AdminProfileMapper {

    @Select("SELECT * FROM admin WHERE id = #{id}")
    Admin findById(@Param("id") Long id);

    @Update("UPDATE admin SET username = #{username}, image = #{image} WHERE id = #{id}")
    int updateProfile(Admin admin);

    @Update("UPDATE admin SET password = #{password} WHERE id = #{id}")
    int updatePassword(@Param("id") Long id, @Param("password") String password);

    @Select("SELECT password FROM admin WHERE id = #{id}")
    String getPasswordById(@Param("id") Long id);

    @Update("UPDATE admin SET image = #{image} WHERE id = #{id}")
    int updateById(Admin admin);
}