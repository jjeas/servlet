<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원 수정</title>
</head>
<body>
	<h1>회원수정</h1>
	<form action="update" method="post">
		번호:<input type="text" name="no" value='${z.no}'/><br>
		이름:<input type="text" name="name" value='${z.name}'/><br>
		이메일:<input type="text" name="email" value='${z.email}'/><br>
		암호:<input type="password" name="password" value='${z.password}'/><br>
		<input type="submit" value="수정"/>
		<input type="reset" value="삭제"/>
	</form>
</body>
</html>