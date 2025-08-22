<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>Curso JSP</title>
<link rel="stylesheet" type="text/css"
	href="${pageContext.request.contextPath}/assets/css/geral.css">
</head>
<body>
	<form action="/login" method="post">
		<h1>Bem-vindo!</h1>
		<div>
			<label>Usuário</label> <input name="username" value="admin"
				required="required">
		</div>
		<div>
			<label>Senha</label> <input name="password" type="password"
				value="admin" required="required">
		</div>
		<button type="submit">Entrar</button>

	</form>
	<c:if test="${not empty message}">
		<div id="messageError">
			<span>${message}</span>
			<button onclick="closeMessageError()">X</button>
		</div>
	</c:if>

	<input type="hidden" value="<%=request.getParameter("url")%>"
		name="url">
	<script type="text/javascript">
	
	
	const closeMessageError = () => {
		document.getElementById("messageError").remove();
	}
	
	setTimeout(() => {
		closeMessageError();
	}, 2000);
</script>
</body>
</html>