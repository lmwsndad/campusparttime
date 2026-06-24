package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.entity.Admin;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AdminMapper extends BaseMapper<Admin> {

    @Select("SELECT * FROM admin WHERE username = #{username}")
    Admin selectByUsername(@Param("username") String username);

    @Select("SELECT * FROM admin WHERE id = #{id}")
    Admin findselectById(Long id);
}