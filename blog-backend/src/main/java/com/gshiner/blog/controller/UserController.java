package com.gshiner.blog.controller;

import com.gshiner.blog.entity.User;
import com.gshiner.blog.service.UserService;
import com.gshiner.blog.util.JwtUtil;
import com.gshiner.blog.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> loginData) {
        String username = loginData.get("username");
        String password = loginData.get("password");
        
        User user = userService.login(username, password);
        if (user != null) {
            String token = jwtUtil.generateToken(user.getUsername());
            Map<String, Object> result = new HashMap<>();
            result.put("token", token);
            result.put("user", user);
            return Result.success(result);
        }
        return Result.error("用户名或密码错误");
    }
    
    @PostMapping("/register")
    public Result<User> register(@RequestBody User user) {
        if (userService.getUserByUsername(user.getUsername()) != null) {
            return Result.error("用户名已存在");
        }
        User newUser = userService.register(user);
        return Result.success(newUser);
    }
    
    @GetMapping("/info")
    public Result<User> info(@RequestHeader("Authorization") String token) {
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        if (jwtUtil.validateToken(token)) {
            String username = jwtUtil.getUsernameFromToken(token);
            User user = userService.getUserByUsername(username);
            return Result.success(user);
        }
        return Result.error("无效的token");
    }
    
    @PutMapping("/{id}")
    public Result<User> update(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        if (userService.updateUser(user)) {
            return Result.success(user);
        }
        return Result.error("更新失败");
    }
}
