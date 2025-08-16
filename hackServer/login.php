<?php

	require "connection.php";
	$d_id=$_POST['username'];
	$d_psswd=$_POST['password'];
	$query="select * from doctor where doc_id like '$d_id' and password like '$d_psswd';";
	$result=mysqli_query($conn,$query);
	if(mysqli_num_rows($result)>0){
		echo "S";
	}else{
		echo "US";
	}
?>