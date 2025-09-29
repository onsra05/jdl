<%--
  Created by IntelliJ IDEA.
  User: 84941
  Date: 9/26/2025
  Time: 7:42 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>Danh sách nhân viên</title></head>
<body>
<h2>Nhân viên phòng ban: ${departments.name}</h2>
<a href="employee-form.jsp?deptId=${departments.id}">Thêm nhân viên</a>
<table border="1">
  <tr>
    <th>ID</th>
    <th>Tên</th>
    <th>Lương</th>
    <th>Hành động</th>
  </tr>
  <c:forEach var="emp" items="${employees}">
    <tr>
      <td>${emp.id}</td>
      <td>${emp.name}</td>
      <td>${emp.salary}</td>
      <td>
        <a href="editEmployee?id=${emp.id}">Sua</a> |
        <a href="deleteEmployee?id=${emp.id}">Xoa</a>
      </td>
    </tr>
  </c:forEach>
</table>
</body>
</html>

