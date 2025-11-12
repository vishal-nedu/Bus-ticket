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
 <div class="cred">
        <div class="title">
            <p id="titl">BusTicket</p>
            <p id="log">Log In</p>
        </div>
  <div class="form" >
   <form action="register" method="post">
    <label>Enter Username:</label>
    <br>
    <input type="text" name="user">
    <br>
    <label>Enter Mobile number:
    </label>
    <br>
    <input type="text" name="mobile">
    <br>
    <label>Enter email:</label>
    <br>
    <input type="email" name="mail">
    <br>
    <label>Enter Password:</label>
    <br>
    <input type="password" name="ps">
    <br>
    <button id="regi" type="submit">submit</button>
    </form>
    </div>
</div>
</body>
</html>