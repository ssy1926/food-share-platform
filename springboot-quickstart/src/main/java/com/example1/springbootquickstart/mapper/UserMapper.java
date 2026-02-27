package com.example1.springbootquickstart.mapper;

import com.example1.springbootquickstart.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    // MyBatis-Plus 会自动提供 insert, select, update, delete 等方法
    // 这里暂时不需要写额外的 SQL
}