<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1
    response.setHeader("Pragma", "no-cache"); // HTTP 1.0
    response.setDateHeader("Expires", 0); // Proxies
	%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Busticket</title>
 <link rel="stylesheet" href="style.css">
</head>
<body>
 <div class="header"> 
        <div class="title">&#128652 Busticket</div> 
        <div class="info"><p>Your Journey Starts Here </p></div>
    </div>
    <div class="center">
            <div class="outer">
                <div class="title1">
                    Book Your Bus Ticket
                </div>
                <form action="bussearch" method="get">
                <div class="dest">
                    <div class="source"> From <input type="text" id="source" name="source" placeholder="Enter boarding place" required></div>
                    <div><img class="twoways" src="icons/twoways.png" alt="" onclick="change()"></div>
                    <div class="destination"> To <input type="text" id="destination" name="destination" placeholder="Enter destination" required></div>
                </div>
                <div class="date">
                    <div class="dtile">
                        Select Travel Date
                    </div>
                    <div class="getdate">
                        Enter the date:  
                    </div>
                    <div class="datet">
                    <div> <input type="date" id="dat" name="date" required></div>
                    <div><button type="button" class="d" onclick="getdate()">Today</button></div>
                    <div><button  type="button"  class="d" onclick="tgetdate()">Tomorrow</button></div>
                    </div>
                </div>
                <div class="sub">
                     <button class="subm">Search buses</button>
                </div>
            </form>
            </div>
    </div>
    <script src="first.js"></script>
</body>
</html>