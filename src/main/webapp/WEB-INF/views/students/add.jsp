<%--
  Created by IntelliJ IDEA.
  User: Linh
  Date: 9/22/2025
  Time: 8:52 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head><title>Thêm sinh viên</title></head>
<body>
<h1>Thêm sinh viên</h1>
<form action="${pageContext.request.contextPath}/students/add" method="post">
  Mã: <input type="text" name="id" value="${studentForm.id}"/><br/>
  <c:if test="${errors['id'] != null}"><span style="color:red">${errors['id']}</span><br/></c:if>

  Họ tên: <input type="text" name="name" value="${studentForm.name}"/><br/>
  <c:if test="${errors['name'] != null}"><span style="color:red">${errors['name']}</span><br/></c:if>

  GPA: <input type="text" name="gpa" value="${studentForm.gpa}"/><br/>
  <c:if test="${errors['gpa'] != null}"><span style="color:red">${errors['gpa']}</span><br/></c:if>

  <button type="submit">Lưu</button>
  <a href="${pageContext.request.contextPath}/students">Hủy</a>
</form>
</body>
</html>