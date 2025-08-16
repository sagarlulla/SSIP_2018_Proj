<?php
if ($_SERVER['REQUEST_METHOD']=='POST')
{
	$pulse =$_POST['pat__id'];
	$m=$_POST['Message'];
	$tablee=$_POST['table_name'];
	$conn = mysqli_connect("localhost","root","","hackathon");
	$sqlq="INSERT INTO mess (message) VALUES (`$m`)";
	$result=mysqli_query($conn,$sqlq);
	mysqli_close($conn);
}
//echo "great job";
?>