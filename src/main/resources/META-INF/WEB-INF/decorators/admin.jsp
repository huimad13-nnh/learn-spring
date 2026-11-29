<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin - <sitemesh:write property="title" /></title>
<style>
table { border-collapse: collapse; }
th, td { border: 1px solid #999; padding: 4px 8px; }
ul.pagination { list-style: none; padding: 0; display: flex; gap: 4px; }
.page-item a { display: block; padding: 4px 10px; border: 1px solid #999; text-decoration: none; }
.page-item.active a { background: #0d6efd; color: #fff; }
</style>
<sitemesh:write property="head" />
</head>
<body>
	<header>
		<b>ADMIN</b> | <a href="/admin">Dashboard</a> |
		<a href="/admin/categories/searchpaginated">Categories</a> | <a href="/admin/users/searchpaginated">Users</a> | <a href="/">Về trang web</a> |
		<c:out value="${sessionScope.account.username}" /> | <a href="/logout">Đăng xuất</a>
	</header>
	<hr>
	<sitemesh:write property="body" />
</body>
</html>
