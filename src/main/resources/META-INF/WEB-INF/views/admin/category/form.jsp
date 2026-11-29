<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<html>
<head><title>${empty category.id ? 'Add' : 'Edit'} category</title></head>
<body>
	<h2>${empty category.id ? 'Thêm' : 'Sửa'} category</h2>
	<c:if test="${not empty error}"><p style="color:#c00">${error}</p></c:if>
	<form method="post" action="/admin/categories/save">
		<input type="hidden" name="id" value="${category.id}">
		<p><label>Tên category<br>
			<input name="name" value="<c:out value='${category.name}'/>" required maxlength="255"></label></p>
		<p><label>Images<br>
			<input name="images" value="<c:out value='${category.images}'/>"></label></p>
		<p><label><input type="checkbox" name="status" value="true" ${category.status ? 'checked' : ''}> Hoạt động</label></p>
		<button>Lưu</button>
		<a href="/admin/categories/searchpaginated">Hủy</a>
	</form>
</body>
</html>
