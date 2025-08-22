<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>JSP Servlet</title>
</head>
<body>
	<h1>Bem-vindo ${sessionScope.account.username}!</h1>
	<form action="/logout" method="post">
		<input type="submit" value="Sair">
	</form>
</body>
</html>