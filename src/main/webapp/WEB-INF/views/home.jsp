<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

</head>
<body>
   
   <div class='container m-5 p-5 bg-dark text-white'>
   <form name ='frm' action="validate" method="POST">
     <div class='form-group m-2 p-2 '>
     <input type='text' name ='username' value='' class='form-control'/>
     </div>
     
     <div class='form-group p-2 m-2'>
     <input type='text' name ='password' value='' class='form-control'/>
     </div>
     
     <div class='form-group p-2 m-2 '>
     <input type='submit' name ='s' value='Login' class='form-control'/>
     </div>
     
     <div class='form-group p-2 m-2'>
       ${msg}
     </div>
     </form>
   </div>
   
   <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
   
</body>
</html>