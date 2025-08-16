<?php
if ($_SERVER['REQUEST_METHOD']=='POST')
{
	$pass = $_POST['pass'];
	$email = $_POST['email'];
	$pass=md5($pass);
	$conn = mysqli_connect("localhost","root","","user");
	$sqlq="SELECT * FROM user_tab";
	$coun=0;
	$result = mysqli_query($conn,$sqlq);
	while($row=mysqli_fetch_array($result))
	{
		if($email==$row["email"] && $pass==$row["pass"])
		{
			//echo "".$row["name"]."";
			$coun++;
		}
	}
	if ($coun >= 1)
	{
		$res['success']='1';
		$res['message']='success';
		echo json_encode($res);
		mysqli_close($conn);
	}
	else
	{
		$res['success']='0';
		$res['message']='error';
		echo json_encode($res);
		mysqli_close($conn);
	}
}