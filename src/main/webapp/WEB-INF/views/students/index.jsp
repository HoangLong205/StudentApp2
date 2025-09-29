<%--
  Created by IntelliJ IDEA.
  User: Linh
  Date: 9/22/2025
  Time: 8:52 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<html>
<head><title>Danh sách sinh viên</title></head>
<body>
<h1>Danh sách sinh viên</h1>

<c:if test="${not empty message}">
  <div style="color:green">${message}</div>
</c:if>

<form method="get" action="${pageContext.request.contextPath}/students">
  <input type="text" name="q" value="${q}" placeholder="Tìm theo mã hoặc họ tên"/>
  <select name="sort">
    <option value="id" ${sort=='id'?'selected':''}>Mã</option>
    <option value="name" ${sort=='name'?'selected':''}>Họ tên</option>
    <option value="gpa" ${sort=='gpa'?'selected':''}>GPA</option>
  </select>
  <select name="dir">
    <option value="asc" ${dir=='asc'?'selected':''}>Tăng</option>
    <option value="desc" ${dir=='desc'?'selected':''}>Giảm</option>
  </select>
  <select name="size">
    <option value="5" ${size==5?'selected':''}>5</option>
    <option value="10" ${size==10?'selected':''}>10</option>
  </select>
  <button type="submit">Tìm</button>
  <a href="${pageContext.request.contextPath}/students/add">Thêm sinh viên</a>
</form>

<table border="1" cellpadding="6">
  <thead>
  <tr><th>Mã</th><th>Họ tên</th><th>GPA</th><th>Hạng</th><th>Hành động</th></tr>
  </thead>
  <tbody>
  <c:forEach var="s" items="${students}">
    <tr>
      <td><c:out value="${s.id}"/></td>
      <td><c:out value="${s.name}"/></td>
      <td><fmt:formatNumber value="${s.gpa}" type="number" minFractionDigits="1" maxFractionDigits="2"/></td>
      <td><c:out value="${s.rank}"/></td>
      <td>
        <a href="${pageContext.request.contextPath}/students/${s.id}">Chi tiết</a> |
        <a href="${pageContext.request.contextPath}/students/${s.id}/edit">Sửa</a> |
        <form action="${pageContext.request.contextPath}/students/${s.id}/delete" method="post" style="display:inline" onsubmit="return confirm('Xác nhận xóa?')">
          <button type="submit">Xóa</button>
        </form>
      </td>
    </tr>
  </c:forEach>
  <c:if test="${empty students}">
    <tr><td colspan="5">Không có sinh viên</td></tr>
  </c:if>
  </tbody>
</table>

<!-- Pagination -->
<div>
  Trang:
  <c:forEach var="i" begin="1" end="${totalPages}">
    <c:choose>
      <c:when test="${i == page}">
        <strong>${i}</strong>
      </c:when>
      <c:otherwise>
        <a href="?q=${q}&sort=${sort}&dir=${dir}&page=${i}&size=${size}">${i}</a>
      </c:otherwise>
    </c:choose>
    &nbsp;
  </c:forEach>
  <div>Tổng: ${totalItems} sinh viên</div>
</div>

</body>
</html>