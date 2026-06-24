package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.entity.NewsCategory;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface NewsCategoryMapper extends BaseMapper<NewsCategory> {

    @Select("SELECT COUNT(*) FROM news_category WHERE typename = #{typeName}")
    int countByTypeName(@Param("typeName") String typeName);
}