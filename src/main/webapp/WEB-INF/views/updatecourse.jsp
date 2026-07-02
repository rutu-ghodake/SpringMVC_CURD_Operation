<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Course</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet">

</head>
<body>

	<jsp:include page="admindashboard.jsp"></jsp:include>

	<div class="container p-5">

		<form action="${pageContext.request.contextPath}/course/finalupdate">

			<div class="form-group m-3">

				<label>Course Id</label> <input type="text" name="id" value="${cid}"
					readonly class="form-control" />

			</div>

			<div class="form-group m-3">

				<label>Course Name</label> <input type="text" name="course"
					value="${name}" class="form-control" />

			</div>

			<div class="form-group m-3">

				<input type="submit" value="Update Course" class="btn btn-success" />

			</div>

		</form>

	</div>

</body>
</html>