<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title><sitemesh:write property="title" /></title>
<sitemesh:write property="head" />
</head>
<body>
	<header>
		<a href="/">Trang chủ</a> | <a href="/admin">Admin</a> |
		<c:choose>
			<c:when test="${not empty sessionScope.account}">
				Xin chào <b><c:out value="${empty sessionScope.account.fullname ? sessionScope.account.username : sessionScope.account.fullname}" /></b>
				| <a href="/logout">Đăng xuất</a>
			</c:when>
			<c:otherwise><a href="/login">Đăng nhập</a> | <a href="/register">Đăng ký</a></c:otherwise>
		</c:choose>
	</header>
	<hr>
	<sitemesh:write property="body" />
	<hr>
	<footer>learn-spring</footer>
</body>
</html>
