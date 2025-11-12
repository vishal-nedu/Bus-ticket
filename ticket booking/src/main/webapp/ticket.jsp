<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ticket summary</title>
    <link rel="stylesheet" href="tick.css">

</head>
<body>
<div class="header">
        <p id="title">&#128652 Busticket</p>
        <p id="info">Your comfortable Journey partner</p>
    </div>
    <div class="ticket">
        <div class="imagedesc">
            <p>&#128652</p>
            <p>${bus.bus_name}</p>
        </div>
        <div class="tickdetails">
            <div class="srcdest">
                <p id="sd">${bus.source}->${bus.destination}</p>
                <p id="bus">${bus.bus_name}</p>
            </div>
            <div class="features">
                <div class="feat"><p>AC</p></div>
            </div>
            <div class="details">
                <div class="det">
                   <p>Date</p>
                   <p><%= session.getAttribute("date") %></p> 
                </div>
                <div class="det">
                   <p>Time</p>
                   <p>${bus.departure_time}</p> 
                </div>
                <div class="det">
                   <p>Seats</p>
                   <p><%= session.getAttribute("seats") %></p> 
                </div>
                <div class="det">
                    <p>Total</p>
                   <p>&#8377;<%= session.getAttribute("amount") %></p> 
                </div>
            </div>
        </div>
        <div class="pass">
            <div class="in">
                <p>BOARDING PASS</p>
                <p>Present this ticket at boarding</p>
                <img src="icons/QR_code_for_mobile_English_Wikipedia.png" alt="" id="im">
            </div>
            <div class="ti">
                <p>UserName:<%= request.getAttribute("username") %></p>
                <p>Ticket Id: <%= request.getAttribute("ticket_id") %></p>
                 <p>Trip Id: <%=request.getAttribute("trip_id") %></p>
                <p>Operator:${bus.company_name}</p>
                <p>Duration:${bus.duration}</p>
            </div>
            <div class="conf">
                <p>&check;</p>
                <p>CONFIRMED</p>
                <P>Booking Successful</P>
            </div>
        </div>
    </div>
</body>
</html>