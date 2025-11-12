<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User information</title>
<link rel="stylesheet" href="userin.css">
</head>
<body>
	<div class="userd">
        <div class="use">
        <p id="title">User details</p>
        <form id="fr" action="payment"  method="post">
            <label id ="la">Enter the user name</label>
            <input type="text" id="user-name" name="user" required>
            <label id="la">Enter the mobile number:</label>
            <input type="text" id="mobile" name="mobile" required>
            <label id="la">Enter the Email id</label>
            <input type="email"id="mail" name="mail" required>
            <p id="la">Seats booked:<%= session.getAttribute("seats") %></p>
            <p id="la">Total amount:<%= session.getAttribute("amount") %></p>
            <button type="submit" id="pay"> Pay Now</button>
        </form>
        </div>
       </div>
        <div id="loading" style=display:none>
        	<p>Processing Payment</p>
        </div>
     <script  src="us.js"></script>
</body>
</html>