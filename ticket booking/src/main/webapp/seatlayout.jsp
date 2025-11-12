<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SeatLayout </title>
 <link rel="stylesheet" href="saetlay.css">
</head>
<body>
 <div class="header">
         <div class="title">&#128652 Busticket</div>    
    </div>
    <div class="main">
        <div class="layout">
            <div class="A">
               <div id="A1" class="seat ${seats['A1']}" onclick="toggleseat('A1','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">1A</div>
                <div id="A2" class="seat ${seats['A2']}" onclick="toggleseat('A2','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">2A</div>
                <div id="A3" class="seat ${seats['A3']}" onclick="toggleseat('A3','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">3A</div>
                <div id="A4" class="seat ${seats['A4']}" onclick="toggleseat('A4','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">4A</div>
                <div id="A5" class="seat ${seats['A5']}" onclick="toggleseat('A5','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">5A</div>
                <div id="A6" class="seat ${seats['A6']}" onclick="toggleseat('A6','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">6A</div>
            </div>
            <div class="B">
                <div id="B1" class="seat ${seats['B1']}" onclick="toggleseat('B1','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">1B</div>
                <div id="B2" class="seat ${seats['B2']} "onclick="toggleseat('B2','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">2B</div>
                <div class="E"></div>
                <div class="E"></div>
                <div id="B3" class="seat ${seats['B3']}" onclick="toggleseat('B3','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">3B
                </div>
                <div id="B4" class="seat ${seats['B4']}" onclick="toggleseat('B4','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">4B</div>
            </div>
            <div class="C">
                <div id="C1" class="seat ${seats['C1']}" onclick="toggleseat('C1','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">1C</div>
                <div id="C2" class="seat ${seats['C2']}" onclick="toggleseat('C2','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">2C</div>
                <div  class="E"></div>
                <div class="E"></div>
                <div id="C3" class="seat ${seats['C3']}" onclick="toggleseat('C3','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">3C</div>
                <div id="C4" class="seat ${seats['C4']}" onclick="toggleseat('C4','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">4C</div>
            </div>
             <div class="B">
                <div id="D1" class="seat ${seats['D1']}" onclick="toggleseat('D1','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">1D</div>
                <div id="D2" class="seat ${seats['D2']}" onclick="toggleseat('D2','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">2D</div>
                <div class="E"></div>
                <div class="E"></div>
                <div id="D3" class="seat ${seats['D3']}" onclick="toggleseat('D3','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">3D</div>
                <div id="D4" class="seat ${seats['D4']}" onclick="toggleseat('D4','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')">4D</div>
            </div>
             <div class="B">
                <div id="E1" class="seat ${seats['E1']}" onclick="toggleseat('E1','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >1E</div>
                 <div id="E2" class="seat ${seats['E2']}" onclick="toggleseat('E2','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >2E</div>
                <div class="E"></div>
                <div class="E"></div>
                 <div id="E3" class="seat ${seats['E3']}" onclick="toggleseat('E3','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >3E</div>
                 <div id="E4" class="seat ${seats['E4']}" onclick="toggleseat('E4','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >4E
                </div>
            </div>
            <div class="B">
                 <div id="F1" class="seat ${seats['F1']}" onclick="toggleseat('F1','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >1F</div>
                 <div id="F2" class="seat ${seats['F2']}" onclick="toggleseat('F2','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >2F</div>
                <div class="E"></div>
                <div class="E"></div>
                 <div id="F3" class="seat ${seats['F3']}" onclick="toggleseat('F3','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >3F</div>
                 <div id="F4" class="seat ${seats['F4']}" onclick="toggleseat('F4','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >4F</div>
            </div>
            <div class="B">
                 <div id="G1" class="seat ${seats['G1']}" onclick="toggleseat('G1','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >1G</div>
                 <div id="G2" class="seat ${seats['G2']}" onclick="toggleseat('G2','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >2G</div>
                <div class="E"></div>
                <div class="E"></div>
                 <div id="G3" class="seat ${seats['G3']}" onclick="toggleseat('G3','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >3G</div>
                 <div id="G4" class="seat ${seats['G4']}" onclick="toggleseat('G4','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >4G</div>
            </div>
            <div class="B">
                 <div id="H1" class="seat ${seats['H1']}" onclick="toggleseat('H1','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >1H</div>
                 <div id="H2" class="seat ${seats['H2']}" onclick="toggleseat('H2','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >2H</div>
                <div class="E"></div>
                <div class="E"></div>
                 <div id="H3" class="seat ${seats['H3']}" onclick="toggleseat('H3','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >3H</div>
                 <div id="H4" class="seat ${seats['H4']}" onclick="toggleseat('H4','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >4H</div>
            </div>
            <div class="B">
                 <div id="I1" class="seat ${seats['I1']}" onclick="toggleseat('I1','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >1I</div>
                 <div id="I2" class="seat ${seats['I2']}" onclick="toggleseat('I2','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >2I</div>
                <div class="E"></div>
                <div class="E"></div>
                 <div id="I3" class="seat ${seats['I3']}" onclick="toggleseat('I3','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >3I</div>
                 <div id="I4" class="seat ${seats['I4']}" onclick="toggleseat('I4','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >4I</div>
            </div>
            <div class="B">
                 <div id="J1" class="seat ${seats['J1']}" onclick="toggleseat('J1','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >1J</div>
                 <div id="J2" class="seat ${seats['J2']}" onclick="toggleseat('J2','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >2J</div>
                <div class="E"></div>
                <div class="E"></div>
                 <div id="J3" class="seat ${seats['J3']}" onclick="toggleseat('J3','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >3J</div>
                 <div id="J4" class="seat ${seats['J4']}" onclick="toggleseat('J4','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >4J</div>
            </div>
            <div class="B">
                 <div id="K1" class="seat ${seats['K1']}" onclick="toggleseat('K1','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >1K</div>
                 <div id="K2" class="seat ${seats['K2']}" onclick="toggleseat('K2','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >2K</div>
                <div class="E"></div>
                <div class="E"></div>
                 <div id="K3" class="seat ${seats['K3']}" onclick="toggleseat('K3','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >3K</div>
                 <div id="K4" class="seat ${seats['K4']}" onclick="toggleseat('K4','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >4K</div>
            </div>
            <div class="B">
                <div class="E"></div>
                <div class="E"></div>
                <div class="E"></div>
                <div class="E"></div>
                <div class="E"></div>
                 <div id="L1" class="seat ${seats['L1']}" onclick="toggleseat('L1','<%= request.getAttribute("price")%>','<%= session.getId()%>','<%=request.getAttribute("trip_id") %>')" >1L</div>
            </div>
            <div class="booking">
               <!--   <div class="m">
                    <div class="in"></div>
                    <p>Male</p>
                </div>
                <div class="f">
                    <div class="inf"></div>
                    <p>Female</p>
                </div>-->
                <div class="sp">
                    <div class="ins"></div>
                    <p>Available</p>
                </div>
                <div class="b">
                    <div class="inb"></div>
                    <p>Booked</p>
                </div>
            </div>
        </div>
        <div class="bkinfo">
            <div class="titl">
                Ticket Details
            </div>
            <div class="sdetails">
                <p id="sd">Seat details</p>
                <p id="sn"></p>
            </div>
            <div class="sinfo">
                <p id="lefts">selected seats</p>
                <p id="rights">0</p>
            </div>
             <hr>
            <div class="tota">
                <p id="left">Total amount</p>
                <p id="right">0</p>
            </div>
            <div class="bok">
            <form action="booking" method="post">
            <input type="hidden"  name="date" value="<%= request.getAttribute("date")%>">
            <input type="hidden"  name="bus_id" value="<%= request.getAttribute("bus_id")%>">
            <input type="hidden" id="selectedseats" name="seats" value="">
            <input type="hidden" id="totalamount" name="amount">
            <input type="hidden" id="trip_id" name="trip_id" value="<%= request.getAttribute("trip_id")%>">
            <button class="bk" type="submit">Book Now</button>
            </form>
            </div>
        </div>
    </div>
    <script  src="seaat.js"></script>
</body>

</html>