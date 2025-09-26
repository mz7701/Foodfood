<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.example.model.Recipe, java.util.List" %>
<%
    List<Recipe> recipes = (List<Recipe>) request.getAttribute("recipes");
%>
<html>
<head>
    <title>레시피 목록</title>
    <style>
        body {
            font-family: 'Noto Sans KR', sans-serif;
            background: #f9f9f9;
            margin: 0;
            padding: 0;
        }
        .container {
            max-width: 900px;
            margin: 50px auto;
            background: #fff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
        }
        h2 {
            text-align: center;
            color: #ff6f61;
            margin-bottom: 20px;
        }
        .btn-add {
            display: inline-block;
            margin-bottom: 20px;
            padding: 10px 16px;
            background: #ff6f61;
            color: white;
            text-decoration: none;
            border-radius: 6px;
            font-size: 14px;
        }
        .btn-add:hover {
            background: #e85c50;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            font-size: 14px;
        }
        th, td {
            padding: 12px;
            border-bottom: 1px solid #eee;
            text-align: center;
        }
        th {
            background: #ffefeb;
            color: #444;
        }
        tr:hover {
            background: #fdf2f0;
            cursor: pointer;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>🍽️ 레시피 목록</h2>
    <a href="recipe?action=form" class="btn-add">+ 레시피 등록</a>
    <table>
        <tr>
            <th>제목</th>
            <th>작성자</th>
            <th>카테고리</th>
            <th>작성일</th>
        </tr>
        <% if (recipes != null && !recipes.isEmpty()) {
            for (Recipe r : recipes) { %>
        <tr onclick="location.href='recipe?action=detail&id=<%= r.getId() %>'">
            <td><%= r.getTitle() %></td>
            <td><%= r.getAuthor() %></td>
            <td><%= r.getCategoryName() %></td>
            <td><%= r.getCreatedAt() %></td>
        </tr>
        <%   }
        } else { %>
        <tr>
            <td colspan="4">등록된 레시피가 없습니다.</td>
        </tr>
        <% } %>
    </table>
</div>
</body>
</html>
