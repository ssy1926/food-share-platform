package com.example1.springbootquickstart.entity;

import java.math.BigDecimal;

public class Product {
    private Long id;
    private String name;        // 商品名称
    private String category;    // 商品分类
    private BigDecimal price;   // 价格（用 BigDecimal 防止精度丢失）
    private Integer stock;      // 库存

    // Getter 和 Setter 方法
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}