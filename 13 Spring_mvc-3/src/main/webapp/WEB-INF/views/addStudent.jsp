<!doctype html>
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
				<h2>Add Student</h2>
				<h3>${message}</h3>
				<form action="${pageContext.request.contextPath}/addStudent" method="post">
					<input
						type="text"
						placeholder="Enter Username"
						name="username"
						id="username"
					> <br>
					<input
						type="email"
						placeholder="Enter Email"
						name="email"
						id="email"
					> <br>
					<input
						type="password"
						placeholder="Enter Password"
						name="password"
						id="password"
					> <br>
					<input
						type="text"
						placeholder="Enter Address"
						name="address"
						id="address"
					> <br>
					<input
						type="submit"
						value="Add Student"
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