package com.example.b;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothSocket;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Text;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Map;

public class IOTDataActivity extends AppCompatActivity {

    TextView pat_id_label, pat_id;
    //Button stop, send;
    TextView pulse_view, bodyheat_view, message_view;
    EditText messageBox;
    BluetoothAdapter bluetoothAdapter;
    BluetoothSocket socket;
    int k = 1;
    static final int STATE_MESSAGE_RECEIVED = 1;
    //static final int STATE_SEND_TO_SERVER = 2;
    //static final int REQUEST_ENABLE_BLUETOOTH = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_iot_data);
        bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        if (!bluetoothAdapter.isEnabled()) {
            Intent i;
            i = new Intent(IOTDataActivity.this, VerifyPatient.class);
            startActivity(i);
        }
        socket = MainActivity.getBTSocket();
        findViewByIdes();
        //Receive receive = new Receive(socket);
        sendServer sendserver=new sendServer();
        //receive.start();
        sendserver.start();
    }

    Handler handler = new Handler(new Handler.Callback() {
        @Override
        public boolean handleMessage(Message msg) {

            switch (msg.what) {
                case STATE_MESSAGE_RECEIVED:
                    byte[] readBuffer = (byte[]) msg.obj;
                    String tempMsg = new String(readBuffer, 0, msg.arg1);
                    if (k == 1) {
                        pulse_view.setText(tempMsg);
                        k = 2;
                    } else {
                        bodyheat_view.setText(tempMsg);
                        k = 1;
                    }
                    break;
            }
            return true;
        }
    });

    void findViewByIdes() {
        pat_id_label = (TextView) findViewById(R.id.pat_id);
        pat_id = (TextView) findViewById(R.id.pat_name);
        pulse_view = (TextView) findViewById(R.id.pulse_data);
        bodyheat_view = (TextView) findViewById(R.id.bodyheat_data);
        message_view = (TextView) findViewById(R.id.view_message);
        messageBox = (EditText) findViewById(R.id.optional_message);
        pat_id_label.setText(VerifyPatient.getPats());
        pat_id_label.setText(VerifyPatient.getPatname());
    }

    public void sendButton(View view) {
        final String str_pulse = pulse_view.getText().toString();
        final String str_bodyheat = bodyheat_view.getText().toString();
        final String VerifyURL = "http://192.168.43.99/hackServer/health_sensors.php";
        StringRequest stringRequest;
        stringRequest = new StringRequest(Request.Method.POST, VerifyURL, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    Log.e("RESULT =====", response);
                    //if any response comes
                    //It will fetch out the JSON formatted data
                    JSONObject jsonObject = new JSONObject(response);
                    //to get the result for the query fired
                    String success = jsonObject.getString("success");
                    if (success.equals("1")) {
                        Toast.makeText(IOTDataActivity.this, "Data written!", Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(IOTDataActivity.this, "Patient not found!", Toast.LENGTH_LONG).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                    Toast.makeText(IOTDataActivity.this, "JOSNObj " + e.toString(), Toast.LENGTH_SHORT).show();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("Volley Error =======", error.toString());
                Toast.makeText(IOTDataActivity.this, "Volley  " + error.toString(), Toast.LENGTH_SHORT).show();
            }
        }
        ) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("Message", messageBox.getText().toString());
                params.put("pat__id",pat_id_label.getText().toString());
                return params;
            }
        };
        RequestQueue requestQueue = Volley.newRequestQueue(IOTDataActivity.this);
        requestQueue.add(stringRequest);
    }
    public void stopButton(View view)
    {
        Intent i;
        i=new Intent(IOTDataActivity.this,VerifyPatient.class);
        startActivity(i);
    }
    private class Receive extends Thread
    {
        private final BluetoothSocket bluetoothSocket;
        private final InputStream inputStream;
        //private final InputStream inputStream2;

        public Receive(BluetoothSocket socket)
        {
            bluetoothSocket=socket;
            InputStream tempIn=null;

            try {
                tempIn=bluetoothSocket.getInputStream();
            } catch (IOException e) {
                e.printStackTrace();
            }
            inputStream=tempIn;
        }
        public void run()
        {
            byte[] buffer=new byte[1024];
            int bytes;
            while (true)
            {
                try {
                    bytes=inputStream.read(buffer);
                    handler.obtainMessage(STATE_MESSAGE_RECEIVED,bytes,-1,buffer).sendToTarget();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    private class sendServer extends Thread
    {
        final String str_pulse;
        final String str_bodyheat;
        final String VerifyURL;
        sendServer()
        {
            str_pulse = pulse_view.getText().toString();
            str_bodyheat = bodyheat_view.getText().toString();
            VerifyURL = "http://192.168.43.99/hackServer/health_sensors.php";
        }
        public void run() {
        StringRequest stringRequest;
        stringRequest = new StringRequest(Request.Method.POST, VerifyURL, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    Log.e("RESULT =====", response);
                    //if any response comes
                    //It will fetch out the JSON formatted data
                    JSONObject jsonObject = new JSONObject(response);
                    //to get the result for the query fired
                    String success = jsonObject.getString("success");
                    if (success.equals("1")) {
                        Toast.makeText(IOTDataActivity.this, "Data written!", Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(IOTDataActivity.this, "Patient not found!", Toast.LENGTH_LONG).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                    Toast.makeText(IOTDataActivity.this, "JOSNObj " + e.toString(), Toast.LENGTH_SHORT).show();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("Volley Error =======", error.toString());
                Toast.makeText(IOTDataActivity.this, "Volley  " + error.toString(), Toast.LENGTH_SHORT).show();
            }
        }
        ) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("pulse", str_pulse);
                params.put("body_heat", str_bodyheat);
                params.put("pat__id",VerifyPatient.getPats());
                return params;
            }
        };
        RequestQueue requestQueue = Volley.newRequestQueue(IOTDataActivity.this);
        requestQueue.add(stringRequest);
        }
    }
}
