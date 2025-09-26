<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c"  uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>전재석</title>
</head>
<body>
	<jsp:include page="/Header.jsp"/>
	<ul>
		<c:forEach var="i" items="${members}">
			${i.no},
			<a href='update?no=${i.no}'>${i.name}</a>,${i.email},${i.createdDate}
			<a href ='delete?no=${i.no}'>[삭제]</a><br/>
		</c:forEach>
	</ul>
	<hr/>
	<jsp:include page="/Tail.jsp"/>
</body>
</html>