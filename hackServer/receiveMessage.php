<?php
if ($_SERVER['REQUEST_METHOD']=='POST')
{
	$doc=$_POST['doc_id'];
	$pat=$_POST['pat_id'];//$_POST['patient_id'];
	$conn = mysqli_connect("localhost","root","","hackathon");
	$sqlq = "SELECT TOP 1 message FROM mess where receiver='$pat' and sender='$doc' ORDER BY DT DESC;";
	$result=mysqli_query($conn,$sqlq);
	$row=mysqli_fetch_assoc($result);
	#echo $result;
	if($row['message']){
		$resu['success']='1';
		$resu['message']='success';
		$resu['receive']=$row['message'];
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