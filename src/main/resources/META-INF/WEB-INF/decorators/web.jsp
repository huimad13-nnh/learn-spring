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
		<a href="/">Trang chủ</a> | <a href="/admin">Admin</a>
	</header>
	<hr>
	<sitemesh:write property="body" />
	<hr>
	<footer>learn-spring</footer>
</body>
</html>
