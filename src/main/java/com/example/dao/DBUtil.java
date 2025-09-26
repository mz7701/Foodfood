package com.example.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/abc?serverTimezone=Asia/Seoul&useSSL=false",
                "root", "xkqtop12"); // ← 본인 MySQL 계정/비번 수정
    }
}
