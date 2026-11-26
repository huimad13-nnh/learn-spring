<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%-- /login được loại khỏi SiteMesh nên trang này tự có đủ HTML --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Đăng nhập</title>
<style>
body { font-family: sans-serif; max-width: 360px; margin: 60px auto; }
label { display: block; margin-top: 10px; }
input { width: 100%; padding: 6px; box-sizing: border-box; }
button { margin-top: 14px; padding: 6px 16px; }
.error { color: #c00; } .message { color: #080; }
</style>
</head>
<body>
	<h2>Đăng nhập</h2>
	<c:if test="${not empty message}"><p class="message">${message}</p></c:if>
	<c:if test="${not empty error}"><p class="error">${error}</p></c:if>
	<form method="post" action="/login">
		<label for="username">Tên đăng nhập</label>
		<input id="username" name="username" value="<c:out value='${username}'/>" required autofocus>
		<label for="password">Mật khẩu</label>
		<input id="password" name="password" type="password" required>
		<button>Đăng nhập</button>
	</form>
	<p>Chưa có tài khoản? <a href="/register">Đăng ký</a> · <a href="/">Trang chủ</a></p>
</body>
</html>
