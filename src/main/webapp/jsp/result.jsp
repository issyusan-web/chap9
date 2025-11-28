<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="domain.Login"%>
<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>スコープの結果</title>
<link rel="stylesheet" type="text/css" href="/chap9/css/style.css" />
</head>

<body>
	<p>リクエストスコープの場合:
	${requestScope.login.userId} 
	</p>
	<p>セッションスコープの場合:
		${sessionScope.login.userId} 
	</p>
	<p>アプリケーションスコープの場合:
		${applicationScope.login.userId} 
	</p>
	<form action="/chap9/login" method="get">
		<input type="submit" value="リクエストを発生させる">
	</form>
</body>

</html>