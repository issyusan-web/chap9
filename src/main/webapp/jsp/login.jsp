<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>ログイン画面</title>
<link rel="stylesheet" type="text/css" href="/chap9/css/style.css" />
</head>

<body>
	<h1>ログイン画面</h1>
	<form action="/chap9/login" method="post">
		<table>
			<tr>
				<th>ユーザーID</th>
				<td><input type="text" name="userId"></td>
			</tr>
			<tr>
				<th>パスワード</th>
				<td><input type="password" name="password"></td>
			</tr>
		</table>
		<input type="submit" value="ログイン">
	</form>
</body>

</html>