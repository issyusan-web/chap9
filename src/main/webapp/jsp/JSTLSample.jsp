<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>スコープの結果</title>
<link rel="stylesheet" type="text/css" href="/chap9/css/style.css" />
</head>

<body>
	<c:if test="${login.userId != null}">
		<p>あなたのユーザーID は${login.userId}です</p>
		<br>
	</c:if>
	<c:if test="${login.password != null}">
		<p>あなたのパスワードは${login.password}です</p>
		<br>
	</c:if>
	<div style="text-align: center;">
		<c:forEach var="i" begin="0" end="9" step="1">
			<c:out value="${i}" />
		</c:forEach>
	</div>
	<br>
	<c:forEach var="loginUser" items="${userList}">
		<p>ユーザーID：${loginUser.userId}、パスワード：${loginUser.password}</p>
		<br>
	</c:forEach>
</body>

</html>