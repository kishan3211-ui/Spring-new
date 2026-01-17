<!doctype html>
<%@page import="com.spring.entity.StudentEntity"%>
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
				<h2>Update Student</h2>
				<% 
					Object obj = request.getAttribute("studentObj");
					StudentEntity stud = (StudentEntity)obj;
				%>
				<h3>${message}</h3>
				<form action="${pageContext.request.contextPath}/updateStudent" method="post">
					<input
						type="hidden"
						id="sid"
						name="sid"
						value="<%= stud.getSid() %>"
					>
					<input
						type="text"
						placeholder="Enter Username"
						name="username"
						id="username"
						value="<%= stud.getUsername() %>"
					> <br>
					<input
						type="email"
						placeholder="Enter Email"
						name="email"
						id="email"
						value="<%= stud.getEmail() %>"
					> <br>
					<input
						type="text"
						placeholder="Enter Password"
						name="password"
						id="password"
						value="<%= stud.getPassword() %>"
					> <br>
					<input
						type="text"
						placeholder="Enter Address"
						name="address"
						id="address"
						value="<%= stud.getAddress() %>"
					> <br>
					<input
						type="submit"
						value="Update Student"
					>
					<input
						type="reset"
						value="Reset Student"
					>
					
				</form>
			</p>
		</blockquote>
	</body>
</html>