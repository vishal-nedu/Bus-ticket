<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Ticket cancellation</title>
<link rel="stylesheet" href="userin.css">
</head>
<body>
	<div class="userd">
        <div class="use">
        <p id="title">Ticket Cancellation Form</p>
        <form id="fr" action="cancel" method=post>
            <label id ="la">Enter the user name</label>
            <input type="text" id="name" name="name" required>
            <label id="la">Enter the mobile number</label>
            <input type="text" id="mobile" name="mobile" required>
            <label id="la">Enter the ticket id</label>
            <input type="text"id="ticket" name="ticket" required>
            <label id="la">Enter the trip id</label>
            <input type="text"id="trip" name="trip" required>
            <label id="la">Enter the date</label>
            <input type="date"id="date"  name="date" required>
            <button type="submit" id="pay">cancel ticket</button>
        </form>
        </div>
    </div>
</body>
</html>