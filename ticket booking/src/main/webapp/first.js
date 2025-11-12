function change()
{
   let so= document.getElementById("source").value;
   let dest=document.getElementById("destination").value;
   document.getElementById("source").value=dest;
   document.getElementById("destination").value=so;
}

function getdate()
{
    let d=new Date();
    let s= d.getFullYear() + "-" +
            (d.getMonth() + 1).toString().padStart(2, "0") + "-" +
            d.getDate().toString().padStart(2, "0");
    document.getElementById("dat").value=s;
}
function tgetdate()
{
    let d=new Date();
    let s= d.getFullYear() + "-" +
            (d.getMonth() + 1).toString().padStart(2, "0") + "-" +
            (d.getDate()+1).toString().padStart(2, "0");
    document.getElementById("dat").value=s;
}