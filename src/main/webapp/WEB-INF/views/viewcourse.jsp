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
   
  
   <table class="table table-striped">
   <tr> <th>Course Id</th><th>Course Name</th> <th>Delete</th> <th>Update</th></tr>
   <c:forEach var="course" items="${clist }">
           <tr>
            <td>${course.getId() }</td>
            <td>${course.getCourse()}</td>
            <td><a href="${pageContext.request.contextPath}/course/deletecourse?cid=${course.getId() }">Delete</a></td>
            <td><a href="${pageContext.request.contextPath}/course/updcourse?cid=${course.getId()}&name=${course.getCourse()}">
        Update</a></td>           </tr>
           
   </c:forEach>
   </table>
   
   </div>
   
   
</body>
</html>