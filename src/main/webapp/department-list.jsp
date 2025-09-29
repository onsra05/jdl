<%--
  Created by IntelliJ IDEA.
  User: 84941
  Date: 9/26/2025
  Time: 7:42 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>Danh sách phòng ban</title></head>
<body>
<h2>Danh sách phòng ban</h2>
<a href="department-form.jsp">Thêm phòng ban mới</a>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Tên phòng ban</th>
        <th>Hành động</th>
    </tr>
    <c:forEach var="dept" items="${departments}">
        <tr>
            <td>${dept.id}</td>
            <td>${dept.name}</td>
            <td>
                <a href="editDepartment?id=${dept.id}">Sua</a> |
                <a href="deleteDepartment?id=${dept.id}">Xoa</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
