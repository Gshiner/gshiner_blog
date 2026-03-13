package com.gshiner.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gshiner.blog.entity.Category;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CategoryMapper extends BaseMapper<Category> {
}
