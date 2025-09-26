<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.example.model.Recipe" %>
<%
    Recipe r = (Recipe) request.getAttribute("recipe");
%>
<html>
<head>
    <title>레시피 상세</title>
    <style>
        body { font-family:'Noto Sans KR', sans-serif; background:#f9f9f9; }
        .container { max-width:700px; margin:50px auto; background:#fff; padding:30px;
            border-radius:12px; box-shadow:0 4px 12px rgba(0,0,0,0.1);}
        h2 { color:#ff6f61; margin-bottom:20px; }
        .btn { display:inline-block; margin-top:15px; padding:10px 16px;
            border-radius:6px; text-decoration:none; font-size:14px; }
        .btn-edit { background:#4caf50; color:white; }
        .btn-delete { background:#f44336; color:white; border:none; cursor:pointer; }
        .btn-back { background:#888; color:white; }
        form { margin-top:20px; }
        input, textarea { width:100%; padding:10px; margin-top:5px;
            border:1px solid #ddd; border-radius:6px; }
    </style>
</head>
<body>
<div class="container">
    <h2>🍲 레시피 상세</h2>
    <p><b>제목:</b> <%= r.getTitle() %></p>
    <p><b>내용:</b> <%= r.getContent() %></p>
    <p><b>작성자:</b> <%= r.getAuthor() %></p>
    <p><b>카테고리:</b> <%= r.getCategoryName() %></p>
    <p><b>작성일:</b> <%= r.getCreatedAt() %></p>

    <!-- 수정 폼 -->
    <h3>✏️ 레시피 수정</h3>
    <form action="recipe" method="post">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="id" value="<%= r.getId() %>">

        <label>제목</label>
        <input type="text" name="title" value="<%= r.getTitle() %>" required>

        <label>내용</label>
        <textarea name="content" rows="5" required><%= r.getContent() %></textarea>

        <label>작성자</label>
        <input type="text" name="author" value="<%= r.getAuthor() %>" required>

        <label>카테고리 (직접 입력)</label>
        <input type="text" name="categoryName" value="<%= r.getCategoryName() %>" required>

        <button type="submit" class="btn btn-edit">수정하기</button>
    </form>

    <!-- 삭제 버튼 -->
    <form action="recipe" method="post" style="margin-top:10px;">
        <input type="hidden" name="action" value="delete">
        <input type="hidden" name="id" value="<%= r.getId() %>">
        <button type="submit" class="btn btn-delete">삭제하기</button>
    </form>

    <a href="recipe?action=list" class="btn btn-back">목록으로</a>
</div>
</body>
</html>
