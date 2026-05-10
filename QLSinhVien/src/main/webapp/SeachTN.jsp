<%@ page language="java" contentType="text/html; charset=UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head><title>Form 2 - Tim kiem chi tiet</title></head>
<body>
    <h2>Tim kiem thong tin tot nghiep va viec lam</h2>
    <form action="SeachTN" method="get">
        Nhap So CMND: <input type="text" name="socmnd">
        <button type="submit">Tim Kiem</button>
    </form>

    <table border="1" width="100%">
        <tr>
            <th>So CMND</th>
            <th>Ho Ten</th>
            <th>Ma Nganh (TN)</th>
            <th>Ma Truong (TN)</th>
            <th>Ma Nganh (CV)</th>
            <th>Ten Cong Ty</th>
            <th>Thoi Gian Lam Viec</th>
        </tr>
        <c:forEach items="${ketQua}" var="d">
            <tr>
                <td>${d.soCMND}</td>
                <td>${d.hoTen}</td>
                <td>${d.maNganhTN}</td>
                <td>${d.maTruongTN}</td>
                <td>${d.maNganhCV}</td>
                <td>${d.tenCongTy}</td>
                <td>${d.thoiGianLamViec}</td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>