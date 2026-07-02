<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Study Material</title>

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css">

</head>
<body>

	<jsp:include page="admindashboard.jsp" />

	<div class="container mt-4">

		<h3 class="text-center mb-4">Study Material List</h3>

		<table class="table table-bordered table-striped">

			<thead>
				<tr>
					<th>ID</th>
					<th>Topic</th>
					<th>File Name</th>
					<th>Download material</th>
					<th>Update</th>
					<th>Delete</th>
				</tr>
			</thead>

			<tbody>

				<c:forEach var="m" items="${mlist}">

					<tr>

						<td>${m.smid}</td>

						<td>${m.name}</td>

						<td>${m.filename}</td>

						<td><a class="btn btn-success btn-sm"
							href="${pageContext.request.contextPath}/upload/download?fileName=${m.filename}">
								Download </a></td>


						<td><a class="btn btn-warning btn-sm"
							href="${pageContext.request.contextPath}/upload/editmaterial?smid=${m.smid}">
								Update </a></td>

						<td><a class="btn btn-danger btn-sm"
							onclick="return confirm('Are you sure?')"
							href="${pageContext.request.contextPath}/upload/deletematerial?smid=${m.smid}">
								Delete </a></td>

					</tr>

				</c:forEach>

			</tbody>

		</table>

	</div>

</body>
</html>