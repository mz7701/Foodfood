package com.example.dao;

import com.example.model.Recipe;
import com.example.model.Category;
import java.sql.*;
import java.util.*;

public class RecipeDAO {

    public Recipe getRecipeById;

    public List<Recipe> getAllRecipes() throws Exception {
        List<Recipe> list = new ArrayList<>();
        String sql = "SELECT r.id, r.title, r.content, r.author, r.created_at, " +
                "c.id AS categoryId, c.name AS categoryName " +
                "FROM recipe r JOIN category c ON r.category_id = c.id";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Recipe r = new Recipe();
                r.setId(rs.getInt("id"));
                r.setTitle(rs.getString("title"));
                r.setContent(rs.getString("content"));
                r.setAuthor(rs.getString("author"));
                r.setCreatedAt(rs.getString("created_at"));
                r.setCategoryId(rs.getInt("categoryId"));
                r.setCategoryName(rs.getString("categoryName"));
                list.add(r);
            }
        }
        return list;
    }
    public int getOrCreateCategoryId(String name) throws Exception {
        String selectSql = "SELECT id FROM category WHERE name=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(selectSql)) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }

        // 없으면 새로 insert
        String insertSql = "INSERT INTO category (name) VALUES (?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        throw new Exception("카테고리 생성 실패");
    }

    public void insertRecipe(Recipe r) throws Exception {
        String sql = "INSERT INTO recipe (title, content, author, category_id) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getTitle());
            ps.setString(2, r.getContent());
            ps.setString(3, r.getAuthor());
            ps.setInt(4, r.getCategoryId());
            ps.executeUpdate();
        }
    }

    public Recipe getRecipeById(int id) throws Exception {
        String sql = "SELECT r.*, c.name AS categoryName FROM recipe r JOIN category c ON r.category_id = c.id WHERE r.id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Recipe r = new Recipe();
                    r.setId(rs.getInt("id"));
                    r.setTitle(rs.getString("title"));
                    r.setContent(rs.getString("content"));
                    r.setAuthor(rs.getString("author"));
                    r.setCreatedAt(rs.getString("created_at"));
                    r.setCategoryId(rs.getInt("category_id"));
                    r.setCategoryName(rs.getString("categoryName"));
                    return r;
                }
            }
        }
        return null;
    }

    public void updateRecipe(Recipe r) throws Exception {
        String sql = "UPDATE recipe SET title=?, content=?, category_id=? WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getTitle());
            ps.setString(2, r.getContent());
            ps.setInt(3, r.getCategoryId());
            ps.setInt(4, r.getId());
            ps.executeUpdate();
        }
    }

    public void deleteRecipe(int id) throws Exception {
        String sql = "DELETE FROM recipe WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<Category> getCategories() throws Exception {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM category";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Category c = new Category();
                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                list.add(c);
            }
        }
        return list;
    }
}
