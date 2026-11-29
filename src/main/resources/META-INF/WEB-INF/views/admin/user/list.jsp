<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<html>
<head><title>Users</title></head>
<body>
	<a href="/admin/users/add">Add user</a>

	<c:if test="${message != null}">
		<i>${message}</i>
	</c:if>

	<form action="/admin/users/searchpaginated">
		<input type="text" name="keyword" value="<c:out value='${keyword}'/>"
			placeholder="Tìm theo tên đăng nhập / họ tên" />
		<button>Search</button>
	</form>

	<c:if test="${!userPage.hasContent()}">
		No User
	</c:if>

	<c:if test="${userPage.hasContent()}">
		<table>
			<tr>
				<th>STT</th>
				<th>Username</th>
				<th>Full name</th>
				<th>Action</th>
			</tr>
			<c:forEach items="${userPage.content}" var="u" varStatus="STT">
				<tr>
					<td>${userPage.number * userPage.size + STT.index + 1}</td>
					<td><c:out value="${u.username}" /></td>
					<td><c:out value="${u.fullname}" /></td>
					<td>
						<a href="/admin/users/edit/${u.id}">Sửa</a>
						<form method="post" action="/admin/users/delete/${u.id}" style="display:inline"
							onsubmit="return confirm('Xóa user này?')"><button>Xóa</button></form>
					</td>
				</tr>
			</c:forEach>
		</table>
	</c:if>

	<form action="">
		<input type="hidden" name="keyword" value="<c:out value='${keyword}'/>" />
		Page size:
		<select name="size" onchange="this.form.submit()">
			<c:forEach items="${[3, 5, 10, 15, 20]}" var="s">
				<option ${userPage.size == s ? 'selected':''} value="${s}">${s}</option>
			</c:forEach>
		</select>
	</form>

	<c:if test="${userPage.totalPages > 1}">
		<ul class="pagination">
			<c:forEach items="${pageNumbers}" var="pageNumber">
				<li class="${pageNumber == userPage.number + 1 ? 'page-item active' : 'page-item'}">
					<c:url var="pageUrl" value="/admin/users/searchpaginated">
						<c:param name="keyword" value="${keyword}" />
						<c:param name="size" value="${userPage.size}" />
						<c:param name="page" value="${pageNumber}" />
					</c:url>
					<a href="${pageUrl}">${pageNumber}</a>
				</li>
			</c:forEach>
		</ul>
	</c:if>
</body>
</html>
