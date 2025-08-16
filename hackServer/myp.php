<?php
if($_SERVER['REQUEST']=="post"){

$con=mysqli_connect('localhost','root','','vraj');
$que="SELECT * FROM ambulance";
$res=$con->query($que);
if($res->num_rows>0)
{
	while($row=$res->fetch_assoc())
	{
		$result['p_id']=$row['patient_id'];
		$result['sta']=$row['status'];
		if($row['status']==1)
		{
			echo json_encode($row);
		}
		else
		{
			echo 'else : ';
			echo json_encode($row);
		}
	}
}

}
?>