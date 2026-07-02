<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<jsp:include page="admindashboard.jsp"></jsp:include>
	<div class="container m-5 p-5 bg-primary">
		<form name='frm'
			action="${pageContext.request.contextPath}/course/save">
			<div class="form-group">
				<input type='text' name='course' value='' class="form-control" />
			</div>

			<div class="form-group m-2">
				<input type='submit' name='s' value='add new Course'
					class="form-control" />
			</div>
			
			<div class="form-group m-2">
				${msg}
			</div>
		</form>
	</div>


</body>
</html>