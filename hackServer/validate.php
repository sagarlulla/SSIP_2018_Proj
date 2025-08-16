<?php
#if ($_SERVER['REQUEST_METHOD']=='POST')
#{
	$pat_ID ="pat001";#$_POST['patient_id'];
	$conn = mysqli_connect("localhost","root","","hackathon");
	$sqlq = "SELECT * FROM patient";
	$result=mysqli_query($conn,$sqlq);
	$count=0;
	while ($row=mysqli_fetch_array($result))
	{
		if($row['pat_id']==$pat_ID)
			$count++;
	}
	if($count>0){
		$resu['success']='1';
		$resu['message']='success';
		#$resu['n']=$row["pat_name"];
		echo json_encode($resu);
		mysqli_close($conn);
	}
	else
	{
		$resu['success']='0';
		$resu['message']='error';
		#$resu['n']=$row['pat_name'];
		echo json_encode($resu);
		mysqli_close($conn);
	}
#}
?>