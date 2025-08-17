<%@page import="com.cjc.model.Student"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
    <script type="text/javascript">
    
       function editData() 
       {
    	   alert('Hii Edit')
    	   document.myForm.action="edit";
    	   document.myForm.submit();
	    }
       function deleteData() 
       {
    	   alert('Hii Delete')
    	   document.myForm.action="delete";
    	   document.myForm.submit();
		
	    }
    
    
    
    
    
    </script>
</head>
<body style="background-color: aqua;">
  <%
  
     List<Student> list=(List<Student>)request.getAttribute("list");
  
  %>
  <h1 style="text-align: center;color: red;font-size: 25px">WELCOME TO CJC</h1>
   <hr>
   <form name="myForm">
      <div align="center">
   
      <table border="2px">
        <caption>STUDENTS DETAILS</caption>
      
         <thead>
              <tr>
                 <th>SELECT</th>
                 <th>STUDENT ID</th>
                 <th>STUDENT NAME</th>
                 <th>STUDENT ADDRESS</th>
                 <th>STUDENT EMAIL</th>
                 <th>STUDENT CONTACT NO</th>
                 <th>STUDENT GENDER</th>   
              </tr>
         </thead>
         <tbody>
            <%
              for(Student stu:list){
            %>
            <tr>
               <td><input type="radio" name="id" value="<%=stu.getId()%>"></td>
               <td><%=stu.getId() %></td>
               <td><%=stu.getName() %></td>
               <td><%=stu.getAddress() %></td>
               <td><%=stu.getEmail() %></td>
               <td><%=stu.getContactNo() %></td>
               <td><%=stu.getGender() %></td>
               
            </tr>
         <%} %>
         </tbody>
      
      
      
      </table>
   
     <button onclick="editData()" style="background-color: green;">EDIT</button> &nbsp;&nbsp;
     <button onclick="deleteData()" style="background-color: red;">DELETE</button>
   </div>
   
   
   </form>



</body>
</html>