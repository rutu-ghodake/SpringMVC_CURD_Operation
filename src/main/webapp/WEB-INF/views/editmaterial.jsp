<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="admindashboard.jsp" />
<form action="${pageContext.request.contextPath}/upload/updatematerial"
      method="post">

    <input type="hidden"
           name="smid"
           value="${material.smid}">

    <div class="mb-3">
        <label>Topic</label>
        <input type="text"
               name="name"
               value="${material.name}"
               class="form-control">
    </div>

 <div class="mb-3">
    <label>Course</label>

    <select name="course" class="form-select">

        <c:forEach var="c" items="${clist}">

            <option value="${c.id}"
                <c:if test="${c.id == material.course}">
                    selected="selected"
                </c:if>>
                ${c.course}
            </option>

        </c:forEach>

    </select>

</div>

    <button class="btn btn-primary">
        Update Material
    </button>

</form>
</body>
</html>