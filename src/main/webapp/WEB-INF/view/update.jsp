<%@page import="com.cjc.model.Student"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body style="background-color: aqua;">
   <h1 style="text-align: center;">WELCOME TO CJC</h1>
   <hr>
   <%
   
       Student student=(Student)request.getAttribute("student");
   
   %>
   
   <div align="center">
      <form action="update">
           
           <input type="hidden" name="id" value="<%=student.getId()%>"><br><br>
           <label>NAME :</label>
           <input type="text" name="name" value=<%=student.getName() %>> <br><br>
           
           <label>ADDRESS :</label>
           <input type="text" name="address" value=<%=student.getAddress() %>> <br><br>
           
           <label>EMAIL ID :</label>
           <input type="text" name="email" value=<%=student.getEmail() %>> <br><br>
           
           <label>CONTACT NO :</label>
           <input type="text" name="contactNo" value=<%=student.getContactNo() %>> <br><br>
           
           
           <input type="hidden" name="gender" value="<%=student.getGender()%>">
    
           <br><br>
          
        <input type="submit" value="update">
      </form>
      
   
   
   </div>
   
</body>
</html>