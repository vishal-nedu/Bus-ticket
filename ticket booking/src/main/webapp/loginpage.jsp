<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
 <link rel="stylesheet" href="logi.css">
</head>
<body>
<%
    String error = request.getParameter("error");
    if("1".equals(error)) {
%>
    <script>
        alert("Login failed! Try again");
    </script>
<%
    }
%>
	 <div class="cred">
        <div class="title">
            <p id="titl">BusTicket</p>
            <p id="log">Log In</p>
        </div>
        <div class="form">
        <form action="login" method="post">
        <label> 
            Enter the user name:
        </label>
        <br>
        <input type="text" id="un" name="user">
        <br>
        <label>Enter the password</label>
        <br>
        <input type="password" id="ps" name="password">
        <br>
        <button type="submit" id="but">Login</button>
    </form>
    </div> 
    <hr>
    <div class="new">
    <button type="button" onclick="location.href='registerpage.jsp'" id="reg">create account</button>
    <button id="gue" type="button" onclick="location.href='guest'">continue as guest</button>
    </div>
    </div>

</div>
</body>
</html>