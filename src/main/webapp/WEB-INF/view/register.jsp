<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body style="background-color: aqua;">
    <h1 style="color: red; text-align: center;">WELCOME TO REGISTRATION </h1>
    <hr>
    <div align="center">
        <form action="register" method="post">
           <label>NAME</label>
           <input type="text" name="name" placeholder="Enter name Here"> <br><br>
           
           <label>ADDRESS</label>
           <input type="text" name="address" placeholder="Enter Address Here"> <br><br>
           
           <label>EMAIL ID</label>
           <input type="text" name="email" placeholder="Enter Email Id Here"> <br><br>
           
           <label>CONTACT NO</label>
           <input type="text" name="contactNo" placeholder="Enter Contact No Here"> <br><br>
        
           <label>SELECT GENDER</label>
           <input type="radio" name="gender" value="MALE">MALE
           <input type="radio" name="gender" value="FEMALE">FEMALE
           <br><br>
           
        <input type="submit">
        
        </form>
    
    
    
    </div>

</body>
</html>