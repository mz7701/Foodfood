<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>레시피 등록</title>
    <style>
        body { font-family: 'Noto Sans KR', sans-serif; background:#fff8f0; }
        .container { max-width:600px; margin:50px auto; background:#fff; padding:30px;
            border-radius:12px; box-shadow:0 4px 12px rgba(0,0,0,0.1);}
        h2 { text-align:center; color:#ff6f61; margin-bottom:20px; }
        label { display:block; margin-top:15px; font-weight:bold; color:#444; }
        input, textarea { width:100%; padding:12px; margin-top:5px;
            border:1px solid #ddd; border-radius:6px; font-size:14px; }
        .btn { margin-top:20px; padding:12px 20px; border:none; border-radius:6px;
            cursor:pointer; font-size:15px; }
        .btn-submit { background:#ff6f61; color:white; }
        .btn-submit:hover { background:#e85c50; }
        .btn-back { background:#888; color:white; margin-left:10px; text-decoration:none; }
        .btn-back:hover { background:#666; }
    </style>
</head>
<body>
<div class="container">
    <h2>🍳 레시피 등록</h2>
    <form action="recipe" method="post">
        <input type="hidden" name="action" value="insert">

        <label>제목</label>
        <input type="text" name="title" required>

        <label>내용</label>
        <textarea name="content" rows="6" required></textarea>

        <label>작성자</label>
        <input type="text" name="author" required>

        <label>카테고리 (직접 입력)</label>
        <input type="text" name="categoryName" placeholder="예: 한식, 디저트" required>

        <button type="submit" class="btn btn-submit">등록하기</button>
        <a href="recipe?action=list" class="btn btn-back">돌아가기</a>
    </form>
</div>
</body>
</html>
