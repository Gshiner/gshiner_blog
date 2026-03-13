package com.gshiner.blog.service;

import com.gshiner.blog.entity.Tag;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface TagService extends IService<Tag> {
    
    List<Tag> getAllTags();
    
    Tag createTag(Tag tag);
    
    List<Tag> getTagsByArticleId(Long articleId);
    
    void deleteTag(Long id);
}
