<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Pound page</title>
</head>
<body>

	<div class="container">
	
		<%
		
			int amount = Integer.parseInt(request.getParameter("txtAmount"));	
		
			int ans = amount / 90;
			
		%>
					
		<h1>Your amount in dollar is : <%=ans%><h1>
		
		
	
	
	</div>
	
</body>
</html>