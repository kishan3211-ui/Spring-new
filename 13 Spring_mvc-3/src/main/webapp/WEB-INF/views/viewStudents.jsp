<!doctype html>
<%@page import="com.spring.entity.StudentEntity"%>
<%@page import="java.util.List"%>
<html>
	<head>
		<title>SpringMVC</title>
	</head>
	<body>
		<blockquote>
			<h2>Example of Spring MVC</h2>
			<hr>
				<a href="${pageContext.request.contextPath}/">Home</a>&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;&nbsp;
				<a href="${pageContext.request.contextPath}/addStudent">AddStudent</a>&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;&nbsp;
				<a href="${pageContext.request.contextPath}/viewStudent">ViewStudent</a>				
			<hr>
			<p>
				<h2>View Student</h2>
				<h3>${message}</h3>
				<% 
					Object obj = request.getAttribute("studentList"); 
					if(obj!=null && obj instanceof List<?>){
						List<StudentEntity> studentList = (List<StudentEntity>)obj;
				%>
				<table border="1" cellspacing="0" cellPadding="8">
					<tr>
						<th>SID</th>
						<th>Name</th>
						<th>Email</th>
						<th>Password</th>
						<th>Address</th>
						<th colspan="2">Action</th>
					</tr>
					<% for(StudentEntity stud :  studentList) {%>
						<tr>
							<td><%= stud.getSid() %></td>
							<td><%= stud.getUsername() %></td>
							<td><%= stud.getEmail() %></td>
							<td><%= stud.getPassword() %></td>
							<td><%= stud.getAddress() %></td>
							<td>
							<a href="${pageContext.request.contextPath}/updateStudent/<%= stud.getSid() %>">Update</a>	
							</td>
							<td>
							<a href="${pageContext.request.contextPath}/deleteStudent?sid=<%=stud.getSid()%>">Delete</a>
							</td>
						</tr>
					<%} %>
				</table>
					<%}else{ %>
						<p>No Record Found</p>
					<%}%>
			</p>
		</blockquote>
	</body>
</html>