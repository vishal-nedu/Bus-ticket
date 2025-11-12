
let count=0;
let ticket=[];
function toggleseat(seatid,price,sessionid,trip_id)
{
	console.log(trip_id);
	fetch("bookseat", {
	        method: "POST",
	        headers: {
	            "Content-Type": "application/x-www-form-urlencoded"
	        },
	        body: "seatid=" + encodeURIComponent(seatid)
					+"&sessionid="+encodeURIComponent(sessionid)+
					"&trip_id="+encodeURIComponent(trip_id)
    })
    .then (response=>response.json())
    .then(data=>{
		console.log(data.status);
        if(data.status==='selected')
        {
            document.getElementById(seatid).classList.remove('Available');
            document.getElementById(seatid).classList.add('selected');
			ticket.push(seatid);
			count+=1;
			let p=ticket.join(" ");
			document.getElementById("sn").textContent=p;
			document.getElementById("selectedseats").value=p;
			document.getElementById("rights").textContent=ticket.length;
			document.getElementById("right").textContent=ticket.length*Number(price);
			document.getElementById("totalamount").value=ticket.length*Number(price);
        }
        else if(data.status==='Available')
        {
            document.getElementById(seatid).classList.remove('selected');
            document.getElementById(seatid).classList.add('Available');
			let ind=ticket.indexOf(seatid);
			if(ind!=-1)
			{
			     ticket.splice(ind,1);
			}
			let p=ticket.join(" ");
			document.getElementById("sn").textContent=p;
			document.getElementById("selectedseats").value=p;
			document.getElementById("rights").innerHTML=ticket.length;
			document.getElementById("right").innerHTML=ticket.length*Number(price); 
			document.getElementById("totalamount").value=ticket.length*Number(price);  
        }
        else if(data.status==='error')
        {
            alert("sorry,seat alreaddy taken");
              document.getElementById(seatid).classList.remove('Available');
            document.getElementById(seatid).classList.add('booked');
        }
    }).catch(error=>console.log("Error:",error));
}