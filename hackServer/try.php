<?php
	$pat_ID="pat001";
	$conn = mysqli_connect("localhost","root","","hackathon");
	if(!$conn){
		echo "hello";
	}
	$sql="select pat_name from patient where pat_id='$pat_ID';";
	$result=mysqli_query($conn,$sql);
	$row=mysqli_fetch_assoc($result);
	//print($row['pat_name']);
	if(count($row)>0){
		$sqll="CREATE TABLE IF NOT EXISTS `$pat_ID` (`dep_date_time` DATETIME, `pulse_data` NUMBER, `status` varchar(20))";
		$result=mysqli_query($conn,$sqll);
	}
	
	echo(date('dmy'));
?>