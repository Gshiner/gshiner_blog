package com.gshiner.blog.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gshiner.blog.entity.Tag;
import com.gshiner.blog.mapper.TagMapper;
import com.gshiner.blog.service.TagService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagServiceImpl extends ServiceImpl<TagMapper, Tag> implements TagService {
    
    private final TagMapper tagMapper;
    
    public TagServiceImpl(TagMapper tagMapper) {
        this.tagMapper = tagMapper;
    }
    
    @Override
    public List<Tag> getAllTags() {
        return this.list();
    }
    
    @Override
    public Tag createTag(Tag tag) {
        this.save(tag);
        return tag;
    }
    
    @Override
    public List<Tag> getTagsByArticleId(Long articleId) {
        return tagMapper.selectTagsByArticleId(articleId);
    }
    
    @Override
    public void deleteTag(Long id) {
        this.removeById(id);
    }
}
