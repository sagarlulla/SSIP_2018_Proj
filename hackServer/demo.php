
<link href="submit.css" rel="stylesheet" type="text/css" media="all">
<?php
	echo "<div align='center' id='amhttp://localhost/hackServer/amb.pngbulance' style='height:200; width:100%;background-color:#FAF3F3'> 
			<img src='amb.png' align='center' style='height:200;'>
		</div>";
	$db = new mysqli("localhost","root","","vraj");
	$sql = "SELECT * from ambulance where status=1;";
	$result=$db->query($sql);
	$n=mysqli_num_rows($result);
	echo "<h1><p style='color:gray;font-size:25;text-align:center'>Ambulances in Transit <br> Total Patient : <big>". $n . "</p></h1></big>";
	echo '';
	echo '<form align="center" method="GET" action="optselect.php">
			<select name="select_Patient"> 
				<option value="">--Select--</option>';
				if( $n > 0 )	
				{
					while( $data = $result->fetch_assoc() )
					{
						echo '<option value='.$data['patient_id'].'>' . $data['patient_id'] . ' </option>';
					}
				}
		echo '</select>
			<br>
			<br>
			<input id="submit"  type = "submit" value="submit" name="sub" />
		</form>';
?>
