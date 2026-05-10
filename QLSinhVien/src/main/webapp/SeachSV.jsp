<%@ page language="java" contentType="text/html; charset=UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<body>
    <h2>Tim kiem thong tin co ban</h2>
    <form action="SeachSV" method="get">
        Nhap ten hoac CMND: <input type="text" name="keyword">
        <button type="submit">Tim Kiem</button>
    </form>

    <table border="1">
        <tr>
            <th>So CMND</th>
            <th>Ho Ten</th>
            <th>Email</th>
            <th>So DT</th>
            <th>Dia Chi</th>
        </tr>
        <c:forEach items="${ketQua}" var="sv">
            <tr>
                <td>${sv.soCMND}</td>
                <td>${sv.hoTen}</td>
                <td>${sv.email}</td>
                <td>${sv.soDT}</td>
                <td>${sv.diaChi}</td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>