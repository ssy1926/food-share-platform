package com.example1.springbootquickstart.controller;

import com.example1.springbootquickstart.entity.Food;
import com.example1.springbootquickstart.mapper.FoodMapper;
import org.springframework.beans.factory.annotation.Autowired; // 引入注解
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@CrossOrigin(origins = "http://localhost:9090")
public class FoodController {

    // 1. 声明一个 Mapper 成员变量
    private final FoodMapper foodMapper;

    // 2. 使用构造函数注入（推荐写法）
    // IDEA 会提示你生成构造函数，或者你可以手动写
    @Autowired
    public FoodController(FoodMapper foodMapper) {
        this.foodMapper = foodMapper;
    }

    // 获取所有美食列表
    @GetMapping("/list")
    public List<Food> getAllFoods() {
        // 3. 直接使用注入的 Mapper
        return foodMapper.findAll();
    }

    // 测试接口
    @GetMapping("/hello")
    public String hello() {
        return "欢迎来到美食分享平台！";
    }
}