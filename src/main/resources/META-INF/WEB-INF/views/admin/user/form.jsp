<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<html>
<head><title>${empty user.id ? 'Add' : 'Edit'} user</title></head>
<body>
	<h2>${empty user.id ? 'Thêm' : 'Sửa'} user</h2>
	<c:if test="${not empty error}"><p style="color:#c00">${error}</p></c:if>
	<form method="post" action="/admin/users/save">
		<input type="hidden" name="id" value="${user.id}">
		<p><label>Tên đăng nhập<br>
			<input name="username" value="<c:out value='${user.username}'/>" required minlength="3" maxlength="50"></label></p>
		<p><label>Họ tên<br>
			<input name="fullname" value="<c:out value='${user.fullname}'/>"></label></p>
		<p><label>Mật khẩu${empty user.id ? '' : ' (để trống nếu không đổi)'}<br>
			<input name="password" type="password" minlength="6" ${empty user.id ? 'required' : ''}></label></p>
		<button>Lưu</button>
		<a href="/admin/users/searchpaginated">Hủy</a>
	</form>
</body>
</html>
