<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Upload Material</title>

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css">

</head>
<body>

	<jsp:include page="admindashboard.jsp"></jsp:include>

	<div class="container mt-5">
		<div class="card shadow p-4">

			<h3 class="text-center mb-4">Upload Study Material</h3>

			<form action="${pageContext.request.contextPath}/upload/savematerial"
				method="post" enctype="multipart/form-data">

				<!-- Topic -->
				<div class="mb-3">
					<label class="form-label">Topic Name</label> <input type="text"
						name="name" class="form-control" placeholder="Enter topic name"
						required>
				</div>

				<!-- File -->
				<div class="mb-3">
					<label class="form-label">Select File</label> <input type="file"
						name="material" class="form-control" required>
				</div>

				<!-- Course -->
				<div class="mb-3">
					<label class="form-label">Select Course</label> <select
						name="course" class="form-select" required>
						<option value="">Select Course</option>
						<c:forEach var="course" items="${clist}">
							<option value="${course.id}">${course.course}</option>
						</c:forEach>
					</select>
				</div>


				<!-- Submit -->
				<div class="mb-3">
					<button type="submit" class="btn btn-primary w-100">
						Upload Material</button>
				</div>

			</form>

			<h5 style="color: green">${msg}</h5>

		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>