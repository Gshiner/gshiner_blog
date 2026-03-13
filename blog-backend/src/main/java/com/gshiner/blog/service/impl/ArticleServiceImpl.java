package com.gshiner.blog.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gshiner.blog.dto.ArticleRequest;
import com.gshiner.blog.dto.ArticleResponse;
import com.gshiner.blog.dto.TagResponse;
import com.gshiner.blog.entity.Article;
import com.gshiner.blog.entity.ArticleTag;
import com.gshiner.blog.entity.Tag;
import com.gshiner.blog.mapper.ArticleMapper;
import com.gshiner.blog.mapper.ArticleTagMapper;
import com.gshiner.blog.mapper.TagMapper;
import com.gshiner.blog.service.ArticleService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ArticleServiceImpl implements ArticleService {
    
    private final ArticleMapper articleMapper;
    private final ArticleTagMapper articleTagMapper;
    private final TagMapper tagMapper;
    
    public ArticleServiceImpl(ArticleMapper articleMapper, 
                             ArticleTagMapper articleTagMapper,
                             TagMapper tagMapper) {
        this.articleMapper = articleMapper;
        this.articleTagMapper = articleTagMapper;
        this.tagMapper = tagMapper;
    }
    
    @Override
    @Transactional
    public ArticleResponse createArticle(ArticleRequest request, Long authorId) {
        Article article = new Article();
        BeanUtils.copyProperties(request, article);
        article.setAuthorId(authorId);
        article.setViewCount(0);
        
        articleMapper.insert(article);
        
        // Save tags
        if (request.getTagIds() != null && !request.getTagIds().isEmpty()) {
            for (Long tagId : request.getTagIds()) {
                ArticleTag articleTag = new ArticleTag();
                articleTag.setArticleId(article.getId());
                articleTag.setTagId(tagId);
                articleTagMapper.insert(articleTag);
            }
        }
        
        return getArticleResponse(article);
    }
    
    @Override
    @Transactional
    public ArticleResponse updateArticle(Long id, ArticleRequest request) {
        Article article = articleMapper.selectById(id);
        if (article == null) {
            throw new RuntimeException("文章不存在");
        }
        
        BeanUtils.copyProperties(request, article);
        articleMapper.updateById(article);
        
        // Update tags
        articleTagMapper.deleteByArticleId(id);
        if (request.getTagIds() != null && !request.getTagIds().isEmpty()) {
            for (Long tagId : request.getTagIds()) {
                ArticleTag articleTag = new ArticleTag();
                articleTag.setArticleId(id);
                articleTag.setTagId(tagId);
                articleTagMapper.insert(articleTag);
            }
        }
        
        return getArticleResponse(article);
    }
    
    @Override
    @Transactional
    public void deleteArticle(Long id) {
        articleMapper.deleteById(id);
    }
    
    @Override
    public ArticleResponse getArticleById(Long id) {
        Article article = articleMapper.selectById(id);
        if (article == null) {
            throw new RuntimeException("文章不存在");
        }
        return getArticleResponse(article);
    }
    
    @Override
    public Page<ArticleResponse> getArticleList(Integer page, Integer size) {
        Page<Article> pageParam = new Page<>(page, size);
        Page<Article> articlePage = articleMapper.selectPage(pageParam, null);
        
        List<ArticleResponse> records = articlePage.getRecords().stream()
                .map(this::getArticleResponse)
                .collect(Collectors.toList());
        
        Page<ArticleResponse> result = new Page<>();
        BeanUtils.copyProperties(articlePage, result);
        result.setRecords(records);
        return result;
    }
    
    @Override
    public List<ArticleResponse> getPublishedArticles() {
        List<Article> articles = articleMapper.selectPublishedArticles();
        return articles.stream()
                .map(this::getArticleResponse)
                .collect(Collectors.toList());
    }
    
    private ArticleResponse getArticleResponse(Article article) {
        ArticleResponse response = new ArticleResponse();
        BeanUtils.copyProperties(article, response);
        
        // Get tags
        List<Tag> tags = tagMapper.selectTagsByArticleId(article.getId());
        List<TagResponse> tagResponses = tags.stream().map(tag -> {
            TagResponse tr = new TagResponse();
            tr.setId(tag.getId());
            tr.setName(tag.getName());
            return tr;
        }).collect(Collectors.toList());
        response.setTags(tagResponses);
        
        return response;
    }
}
