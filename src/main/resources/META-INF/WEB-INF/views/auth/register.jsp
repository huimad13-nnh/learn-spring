<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<html>
<head><title>Đăng ký</title></head>
<body>
	<h2>Đăng ký tài khoản</h2>
	<c:if test="${not empty error}"><p style="color:#c00">${error}</p></c:if>
	<form method="post" action="/register">
		<p><label>Tên đăng nhập<br>
			<input name="username" value="<c:out value='${username}'/>" required minlength="3" maxlength="50"></label></p>
		<p><label>Họ tên<br>
			<input name="fullname" value="<c:out value='${fullname}'/>"></label></p>
		<p><label>Mật khẩu<br>
			<input name="password" type="password" required minlength="6"></label></p>
		<p><label>Nhập lại mật khẩu<br>
			<input name="confirmPassword" type="password" required minlength="6"></label></p>
		<button>Đăng ký</button>
	</form>
	<p>Đã có tài khoản? <a href="/login">Đăng nhập</a></p>
</body>
</html>
