<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c"  uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<c:forEach var="i" items="${users}">
		<li>수학 : ${i.math} ,국어 : ${i.korea} , 영어 : ${i.eng} , 등급 : ${i.grade}</li>
	</c:forEach>
</body>
</html>