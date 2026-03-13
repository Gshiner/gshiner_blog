package com.gshiner.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gshiner.blog.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {
    
    @Select("SELECT a.*, u.username as authorName, c.name as categoryName " +
            "FROM article a " +
            "LEFT JOIN user u ON a.author_id = u.id " +
            "LEFT JOIN category c ON a.category_id = c.id " +
            "WHERE a.status = 1 AND a.deleted = 0 " +
            "ORDER BY a.create_time DESC")
    List<Article> selectPublishedArticles();
    
    @Select("SELECT a.*, u.username as authorName, c.name as categoryName " +
            "FROM article a " +
            "LEFT JOIN user u ON a.author_id = u.id " +
            "LEFT JOIN category c ON a.category_id = c.id " +
            "WHERE a.id = #{id} AND a.deleted = 0")
    Article selectArticleDetail(@Param("id") Long id);
    
    @Select("SELECT a.* FROM article a " +
            "INNER JOIN article_tag at ON a.id = at.article_id " +
            "WHERE at.tag_id = #{tagId} AND a.status = 1 AND a.deleted = 0")
    List<Article> selectArticlesByTagId(@Param("tagId") Long tagId);
}
