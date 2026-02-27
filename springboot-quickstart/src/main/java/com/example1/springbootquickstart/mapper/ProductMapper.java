package com.example1.springbootquickstart.mapper;

import com.example1.springbootquickstart.entity.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductMapper implements IProductMapper {

    private static final String URL = "jdbc:mysql://localhost:3306/shop";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public List<Product> findAll() {
        List<Product> productList = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            stmt = conn.createStatement();

            // 1. 修改 SQL 语句：查询所有字段
            // 原来是：SELECT id FROM product
            String sql = "SELECT id, name, category, price, stock FROM product";
            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getLong("id"));

                // 2. 新增赋值代码：把数据库里的数据赋值给对象
                product.setName(rs.getString("name"));
                product.setCategory(rs.getString("category"));
                product.setPrice(rs.getBigDecimal("price"));
                product.setStock(rs.getInt("stock"));

                productList.add(product);
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return productList;
    }
}