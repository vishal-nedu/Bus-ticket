<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Bus info</title>
 <link rel="stylesheet" href="busi.css">
</head>
<body>
<div class="header">
         <div class="title">&#128652 Busticket</div> 
        <div class="info"><p><%=request.getParameter("source") %> -><%= request.getParameter("destination") %> | Date:<%= request.getParameter("date") %></p></div>
    </div>
    <div class="fun">
    <div class="resul">
        <div class="resull">
            <div class="inf">
                 ${size} buses found
            </div>
        </div>
    </div>
    <c:forEach var="bus" items="${details}">
    <div class="buses">
        <div class="bus">
            <div class="bus-title">
                <div class="bt">
                    <p>${bus.bus_name}</p>
                    <div class="ratings">
                    <button class="rev">Reviews</button>
                     <div class="review-cont" style="display: none;" ><p>User reviews:</p></div>
                    </div>
                </div>
                <div class="subtitle">
                    <p>${bus.company_name}<p>
                </div>
            </div>
            <div class="details">
                <div class="det">
                    <p id="">DEPARTURE</p>
                    <P>${bus.departure_time}</P>
                </div>
                <div class="det">
                    <p>ARRIVAL</p>
                    <P>${bus.arrival_time}</P>
                </div>
                <div class="det">
                    <p>DURATION</p>
                    <P>${bus.duration}</P>
                </div>
                <div class="det">
                    <p>SEATS AVAILABLE</p>
                    <P>${bus.seats_availability}</P>
                </div>
            </div>
            <div class="features">
            	<c:forEach var="feature" items="${fn:split(bus.features,',') }">
              		  <div class="feat"><p>${feature}</p></div>
              </c:forEach>		  
            </div>
            <hr>
            <div class="payment">
                <div class="amount">
                    <p>&#8377; ${bus.ticket_price}</p>
                    <p>per seat</p>
                </div>
                <div class="book">
                <form action="seatinglayout" method="get">
                       <input type="hidden" name="bus_id" value="${bus.bus_id}">
                       <input type="hidden" name="ticket_price" value="${bus.ticket_price}">
                       <input type="hidden" name="trip_id" value="${bus.trip_id}">
                       <input type="hidden" name="date" value="<%= request.getParameter("date") %>">
                    <button id="bo" type="submit">Book Now</button>
                    </form>
                </div>
            </div>
        </div>
     </div>
        </c:forEach>
</div>
</body>
<script src="bussear.js"></script>
</html>