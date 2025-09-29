<%--
  Created by IntelliJ IDEA.
  User: 84941
  Date: 9/26/2025
  Time: 7:42 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>Phòng ban</title></head>
<body>
<h2>Thêm/Sửa phòng ban</h2>
<form action="departments" method="post">
  <label>Tên phòng ban:</label>
  <input type="text" name="name" value="${department.name}" required />
  <input type="submit" value="Lưu" />
</form>
</body>
</html>
