<?php
if ($_SERVER['REQUEST_METHOD']=='POST')
{
	$name =$_POST['name'];
	$pass =$_POST['pass'];
	$email =$_POST['email'];
	$pass1=md5($pass);
	$conn = mysqli_connect("localhost","root","","user");
	$sql = "INSERT INTO user_tab (name,pass,email) VALUES ('$name','$pass1','$email')";
	if (mysqli_query($conn,$sql) )
	{
		$result['success']='1';
		$result['message']='success';
		echo json_encode($result);
		mysqli_close($conn);
	}
	else
	{
		$result['success']='0';
		$result['message']='error';
		echo json_encode($result);
		mysqli_close($conn);
	}
}
echo "great job";
?>