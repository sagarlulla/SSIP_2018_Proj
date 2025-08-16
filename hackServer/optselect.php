<head>
<style>
#panel, .flip {
  font-size: 16px;
  padding: 10px;
  text-align: center;
  background-color: #4CAF50;
  color: white;
  border: solid 1px #a6d8a8;
  margin: auto;
}

#panel {
  display: none;
}
</style>
</head>

<?php
if(isset($_GET['sub']) && !empty($_GET['select_Patient']) )
{
	$id = $_GET['select_Patient'];
	$db = new mysqli("localhost","root","","vraj");
	
	$sql = "SELECT * from ambulance where patient_id=$id;";
	$result=$db->query($sql);
	
	$db2= mysqli_connect("localhost","root","","hackathon");
	$sql2 = "SELECT pulse from pulse where pat_id=$id;";
	$result2 = $db2->query($sql2);
	
	$sql3 = "SELECT temprature from pulse where pat_id=$id;";
	$result3 = $db2->query($sql3);
	
	#$n=mysqli_num_rows($result);
	echo "<div>";
		echo "<div align='center' height=50% width=50%>
				<img src='user_pic.png' height=100 width=100 align='center'>";
			echo "<table align='center' cellpadding=10 border=1>";
				if($result->num_rows > 0 )	
				{
					while( $data = $result->fetch_assoc() )
					{
						echo '<br><br>';
						echo "<tr>
								<th align='center'><b>Patient ID : </b></th>
								<td align='center'>" . $data['patient_id'] . "</td>
							</tr>";
						echo "<tr>
								<th align='center'><b>Patient Status :</b></th>
								<td align='center'>TRANSIT</td>
							</tr>";
						echo "<tr>
								<th align='center'><b>Patient Name : </b></th>
								<td align='center'>".$data['patient_name']."</td>
							</tr>" ;
						echo "<tr>
								<th align='center'><b>Allocated Doctor: </b></th>
								<td align='center'>".$data['doc_name']."</td>
							</tr>";					
					}
				}
			echo "</table>
		</div>";
	
		echo "<div align='rigth-top' height=50% width=50%>
				<table style='border: 1px solid; float: right;width:15%;height:15%;margin-right:3%' 
				cellpadding=10 border=1>
					<tr>
						<th>PULSES</th>
					</tr>
					<tr>
						<th>";
						if ($result==true)
						{
							if($result2->num_rows>0 )	
							{
								while( $data = $result2->fetch_assoc() )
								{
									echo $data['pulse'];
								}
							}
						}
						else 
							echo "hellp:";
					echo "</th>
					</tr>
				</table>
			</div>";
				
		echo "<div align='left' height=100 width=100>
				<table style='border: 1px solid; float: left;width:15%;height:15%;margin-left:3%' cellpadding=10 border=1>
					<tr>
						<th>TEMPERATURE</th>
					</tr>
					<tr>
						<th>
						";
						if($result3->num_rows > 0 )	
						{
						while( $data3 = $result3->fetch_assoc() )
							{
							echo $data3['temprature'];
							}
						}
					echo "</th>
					</tr>
				</table>
			</div>";
			
		echo "<div style	='display: block;
					margin-top: 10%;
					margin-bottom: 0%;
					margin-left: 40px;
					margin-right: 40px;' height=100 width=100>
				<form>
				<table style='border: 1px solid; float: bottom;' cellpadding=10 border=1>
					<tr>
						<th align='left'>Message:</th>
						<th><textarea rows=10 cols=50 id='msg' name='msg'></textarea></th>
						<th><button type='button' class='flip' onclick='message_send()'>send</button></th>
					</tr>
				</table>
				</form>
			</div>";
	echo "</div>";
}
else
{
	echo "<br><span style='font-size:20;'>No field selected</span>";
}
?>

<script>
	function  message_send()
	{
		var msgg;
		alert('message sent');
		//document.getElementById("msg").innerHTML=mssg;
	}
</script>