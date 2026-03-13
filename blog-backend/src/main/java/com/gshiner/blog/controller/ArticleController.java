package com.gshiner.blog.controller;

import com.gshiner.blog.dto.ArticleRequest;
import com.gshiner.blog.dto.ArticleResponse;
import com.gshiner.blog.service.ArticleService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/articles")
@CrossOrigin(origins = "*")
public class ArticleController {
    
    private final ArticleService articleService;
    
    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }
    
    @GetMapping
    public ResponseEntity<?> getArticles(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        Page<ArticleResponse> articles = articleService.getArticleList(page, size);
        return ResponseEntity.ok(articles);
    }
    
    @GetMapping("/published")
    public ResponseEntity<?> getPublishedArticles() {
        List<ArticleResponse> articles = articleService.getPublishedArticles();
        return ResponseEntity.ok(articles);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getArticleById(@PathVariable Long id) {
        ArticleResponse article = articleService.getArticleById(id);
        return ResponseEntity.ok(article);
    }
    
    @PostMapping
    public ResponseEntity<?> createArticle(@RequestBody ArticleRequest request, Authentication authentication) {
        // Get user ID from authentication
        Long authorId = 1L; // Placeholder, should get from authentication
        ArticleResponse article = articleService.createArticle(request, authorId);
        return ResponseEntity.ok(article);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateArticle(@PathVariable Long id, @RequestBody ArticleRequest request) {
        ArticleResponse article = articleService.updateArticle(id, request);
        return ResponseEntity.ok(article);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteArticle(@PathVariable Long id) {
        articleService.deleteArticle(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "文章删除成功");
        return ResponseEntity.ok(response);
    }
}
