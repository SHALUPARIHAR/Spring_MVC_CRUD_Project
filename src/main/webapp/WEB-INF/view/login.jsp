<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body style="background-color: aqua;">
   <h1 style="text-align: center;color: red;">WELCOME TO LOGIN</h1>
   
   <div align="center">
   <form action="login" method="post">
       <label>USERNAME</label>
       <input type="text" name="username" placeholder="Enter Username Here" required="required"> <br><br>
       
       <label>PASSWORD</label>
       <input type="password" name="password" placeholder="Enter Password Here" required="required"> <br><br>
       
      <input type="submit">
   
   </form>
    </div>
    
</body>
</html>