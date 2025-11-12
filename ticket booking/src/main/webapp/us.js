document.getElementById("fr").addEventListener("submit",function(e)
{
    e.preventDefault();
	document.getElementById("loading").style.display="block";
     setTimeout(() => {
           e.target.submit();
       }, 10000);
});