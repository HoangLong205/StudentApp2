<%--
  Created by IntelliJ IDEA.
  User: Linh
  Date: 9/22/2025
  Time: 8:52 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head><title>Chi tiết</title></head>
<body>
<h1>Chi tiết sinh viên</h1>
<div>Mã: ${student.id}</div>
<div>Họ tên: ${student.name}</div>
<div>GPA: ${student.gpa}</div>
<div>Hạng: ${student.rank}</div>

<a href="${pageContext.request.contextPath}/students">Quay lại</a> |
<a href="${pageContext.request.contextPath}/students/${student.id}/edit">Sửa</a> |
<form action="${pageContext.request.contextPath}/students/${student.id}/delete" method="post" style="display:inline">
  <button type="submit" onclick="return confirm('Xác nhận xóa?')">Xóa</button>
</form>
</body>
</html>