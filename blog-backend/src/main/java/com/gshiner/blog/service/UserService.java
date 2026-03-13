package com.gshiner.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gshiner.blog.entity.User;

public interface UserService extends IService<User> {
    
    User login(String username, String password);
    
    User register(User user);
    
    User getUserByUsername(String username);
    
    boolean updateUser(User user);
}
