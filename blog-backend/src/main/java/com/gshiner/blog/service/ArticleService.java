package com.gshiner.blog.service;

import com.gshiner.blog.dto.ArticleRequest;
import com.gshiner.blog.dto.ArticleResponse;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

public interface ArticleService {
    
    ArticleResponse createArticle(ArticleRequest request, Long authorId);
    
    ArticleResponse updateArticle(Long id, ArticleRequest request);
    
    void deleteArticle(Long id);
    
    ArticleResponse getArticleById(Long id);
    
    Page<ArticleResponse> getArticleList(Integer page, Integer size);
    
    List<ArticleResponse> getPublishedArticles();
}
