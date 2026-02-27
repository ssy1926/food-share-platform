package com.example1.springbootquickstart.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example1.springbootquickstart.entity.User;
import com.example1.springbootquickstart.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserMapper userMapper;

    /**
     * 用户注册接口
     * 前端传过来：{username: "xxx", password: "xxx", nickname: "xxx"}
     */
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody User user) {
        Map<String, Object> result = new HashMap<>();

        try {
            // 1. 检查用户名是否已存在
            User existingUser = userMapper.selectOne(
                    new QueryWrapper<User>().eq("username", user.getUsername())
            );

            if (existingUser != null) {
                result.put("success", false);
                result.put("message", "用户名已存在");
                return result;
            }

            // 2. 设置创建时间
            user.setCreateTime(LocalDateTime.now());

            // 3. 插入数据库（ID会自动生成，因为数据库id是AUTO_INCREMENT）
            userMapper.insert(user);

            result.put("success", true);
            result.put("message", "注册成功");
            result.put("user", user); // 返回用户信息（包含生成的ID）

        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "注册失败：" + e.getMessage());
        }

        return result;
    }
    @PostMapping("/login")
    public User login(@RequestBody User loginUser) {
        // 使用 MyBatis-Plus 的 QueryWrapper 构建查询条件
        // 查找 username 和 password 都匹配的用户
        User user = userMapper.selectOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<User>()
                        .eq("username", loginUser.getUsername())
                        .eq("password", loginUser.getPassword())
        );

        if (user != null) {
            // 登录成功，返回用户信息
            return user;
        } else {
            // 登录失败，返回 null（前端可以根据这个判断）
            return null;
        }
    }

    /**
     * 获取所有用户列表（用于测试）
     */
    @GetMapping("/list")
    public List<User> getAllUsers() {
        return userMapper.selectList(null);
    }
}