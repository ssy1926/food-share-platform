package com.example1.springbootquickstart.mapper;

import com.example1.springbootquickstart.entity.Food;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface FoodMapper {

    // 1. 查询所有美食
    @Select("SELECT id, title, description, category, image_url, user_id, create_time, view_count, like_count FROM food ORDER BY create_time DESC")
    List<Food> findAll();

    // 2. 根据ID查询单个美食
    @Select("SELECT * FROM food WHERE id = #{id}")
    Food findById(@Param("id") Long id);

    // 3. 根据分类查询美食
    @Select("SELECT * FROM food WHERE category = #{category} ORDER BY create_time DESC")
    List<Food> findByCategory(@Param("category") String category);

    // 4. 插入新的美食
    @Insert("INSERT INTO food (title, description, category, image_url, user_id) " +
            "VALUES (#{title}, #{description}, #{category}, #{imageUrl}, #{userId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Food food);

    // 5. 更新美食信息
    @Update("UPDATE food SET title = #{title}, description = #{description}, category = #{category}, " +
            "image_url = #{imageUrl} WHERE id = #{id}")
    int update(Food food);

    // 6. 删除美食
    @Delete("DELETE FROM food WHERE id = #{id}")
    int deleteById(@Param("id") Long id);

    // 7. 增加浏览量
    @Update("UPDATE food SET view_count = view_count + 1 WHERE id = #{id}")
    int incrementViewCount(@Param("id") Long id);

    // 8. 增加点赞数
    @Update("UPDATE food SET like_count = like_count + 1 WHERE id = #{id}")
    int incrementLikeCount(@Param("id") Long id);
}