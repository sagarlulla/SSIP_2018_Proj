<?php
if ($_SERVER['REQUEST_METHOD']=='POST')
{
	$pat_ID =$_POST['patient_id'];
	$doc_ID=$_POST['doctor_id'];
	$new_message=$_POST['new_message'];
	$conn = mysqli_connect("localhost","root","","hackathon");
	$cur_date=date('');
	$sqlq = "INSERT INTO mess (dt,message,sender,receiver) VALUES ('$cur_date','$new_message','$pat_ID','$doc_ID');";
	$result=mysqli_query($conn,$sqlq);
	$row=mysqli_fetch_assoc($result);
	#echo $result;
	if($row['message']){
		$resu['success']='1';
		$resu['message']='success';
		echo"Success";
		echo json_encode($resu);
		mysqli_close($conn);
	}
	else
	{
		$resu['success']='0';
		$resu['message']='error';
		echo json_encode($resu);
		mysqli_close($conn);
	}
}
//echo "great job";
?>