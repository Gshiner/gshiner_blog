package com.gshiner.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gshiner.blog.entity.ArticleTag;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ArticleTagMapper extends BaseMapper<ArticleTag> {
    
    void deleteByArticleId(@Param("articleId") Long articleId);
}
