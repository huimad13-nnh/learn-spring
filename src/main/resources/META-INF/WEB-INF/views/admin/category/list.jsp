<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<html>
<head><title>Categories</title></head>
<body>
	<a href="/admin/categories/add">Add category</a>

	<!-- Hiển thông báo -->
	<c:if test="${message != null}">
		<i>${message}</i>
	</c:if>
	<!-- Hết thông báo -->

	<form action="/admin/categories/searchpaginated">
		<input type="text" name="name" id="name" value="<c:out value='${name}'/>"
			placeholder="Nhập từ khóa để tìm" />
		<button>Search</button>
	</form>

	<c:if test="${!categoryPage.hasContent()}">
		No Category
	</c:if>

	<c:if test="${categoryPage.hasContent()}">
		<table>
			<tr>
				<th>STT</th>
				<th>Images</th>
				<th>Category name</th>
				<th>Status</th>
				<th>Action</th>
			</tr>
			<c:forEach items="${categoryPage.content}" var="cate" varStatus="STT">
				<tr>
					<td>${categoryPage.number * categoryPage.size + STT.index + 1}</td>
					<td><c:out value="${cate.images}" /></td>
					<td><c:out value="${cate.name}" /></td>
					<td>${cate.status ? 'Hoạt động' : 'Khóa'}</td>
					<td>
						<a href="/admin/categories/edit/${cate.id}">Sửa</a>
						<form method="post" action="/admin/categories/delete/${cate.id}" style="display:inline"
							onsubmit="return confirm('Xóa category này?')"><button>Xóa</button></form>
					</td>
				</tr>
			</c:forEach>
		</table>
	</c:if>

	<form action="">
		<input type="hidden" name="name" value="<c:out value='${name}'/>" />
		Page size:
		<select name="size" id="size" onchange="this.form.submit()">
			<option ${categoryPage.size == 3 ? 'selected':''} value="3">3</option>
			<option ${categoryPage.size == 5 ? 'selected':''} value="5">5</option>
			<option ${categoryPage.size == 10 ? 'selected':''} value="10">10</option>
			<option ${categoryPage.size == 15 ? 'selected':''} value="15">15</option>
			<option ${categoryPage.size == 20 ? 'selected':''} value="20">20</option>
		</select>
	</form>

	<c:if test="${categoryPage.totalPages > 1}">
		<ul class="pagination">
			<c:forEach items="${pageNumbers}" var="pageNumber">
				<li class="${pageNumber == categoryPage.number + 1 ? 'page-item active' : 'page-item'}">
					<c:url var="pageUrl" value="/admin/categories/searchpaginated">
						<c:param name="name" value="${name}" />
						<c:param name="size" value="${categoryPage.size}" />
						<c:param name="page" value="${pageNumber}" />
					</c:url>
					<a href="${pageUrl}">${pageNumber}</a>
				</li>
			</c:forEach>
		</ul>
	</c:if>
</body>
</html>
