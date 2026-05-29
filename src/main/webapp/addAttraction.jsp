<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>新增景點</title>
    <style>
        body { font-family: sans-serif; padding: 20px; }
        .error { color: red; font-weight: bold; }
        td { padding: 5px; }
    </style>
</head>
<body>
    <h2>新增景點資料</h2>

    <%-- 這裡用來接收並顯示 Servlet 抓到的「漏填錯誤訊息」 --%>
    <c:if test="${not empty errorMsgs}">
        <ul class="error">
            <c:forEach var="message" items="${errorMsgs}">
                <li>${message.value}</li>
            </c:forEach>
        </ul>
    </c:if>

    <%-- 表單送出後，會去找名為 attraction.do 的 Servlet --%>
    <form method="post" action="attraction.do">
        <table>
            <tr>
                <td>景點名稱 (必填):</td>
                <%-- value="${param.xxx}" 是防呆機制：如果填錯被退回，原本打的字不會不見 --%>
                <td><input type="text" name="attrName" value="${param.attrName}"></td>
            </tr>
            <tr>
                <td>縣市編號 (必填，填數字):</td>
                <td><input type="text" name="regionId" value="${param.regionId}"></td>
            </tr>
            <tr>
                <td>類別編號:</td>
                <td><input type="text" name="categoryId" value="1"></td>
            </tr>
            <tr>
                <td>景點地址 (必填):</td>
                <td><input type="text" name="attrAddress" value="${param.attrAddress}"></td>
            </tr>
            <tr>
                <td>緯度:</td>
                <td><input type="text" name="lat" value="23.5"></td>
            </tr>
            <tr>
                <td>經度:</td>
                <td><input type="text" name="lng" value="121.0"></td>
            </tr>
            <tr>
                <td>聯絡電話:</td>
                <td><input type="text" name="attrTel" value="${param.attrTel}"></td>
            </tr>
            <tr>
                <td>營業時間:</td>
                <td><input type="text" name="openTime" value="${param.openTime}"></td>
            </tr>
            <tr>
                <td>圖片網址:</td>
                <td><input type="text" name="attrImg" value=""></td>
            </tr>
            <tr>
                <td>開放狀態:</td>
                <td>
                    <select name="isOpen">
                        <option value="正常營業">正常營業</option>
                        <option value="暫停營業">暫停營業</option>
                    </select>
                </td>
            </tr>
        </table>
        
        <br>
        <%-- 這行是暗號！Servlet 就是靠這個隱藏欄位知道你這次是要做 "insert" --%>
        <input type="hidden" name="action" value="insert">
        
        <input type="submit" value="送出新增">
    </form>
</body>
</html>