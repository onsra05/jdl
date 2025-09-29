<%--
  Created by IntelliJ IDEA.
  User: 84941
  Date: 9/26/2025
  Time: 7:42 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>Nhân viên</title></head>
<body>
<h2>them/sua nhan vien</h2>
<form action="employees" method="post">
    <label>Phòng ban:</label>
    <select name="departmentId" required>
        <c:forEach var="dept" items="${departments}">
            <option value="${dept.id}">${dept.name}</option>
        </c:forEach>
    </select><br/>

    <label>Tên nhân viên:</label>
    <input type="text" name="name" required /><br/>

    <label>Lương:</label>
    <input type="number" name="salary" step="0.01" required /><br/>

    <input type="submit" value="Thêm nhân viên" />
</form>

</body>
</html>
