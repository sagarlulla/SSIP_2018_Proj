package com.example.b;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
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

import java.util.HashMap;
import java.util.Map;

public class VerifyPatient extends AppCompatActivity {

    EditText pat_ID;
    Button submit,next,bt;
    String pat_Name;
    static String local_patient_id,local_doc_id,local_patname;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verify_patient);
        findViewByIdes();
        implementListeners();
    }
    private void findViewByIdes() {
        pat_ID=findViewById(R.id.patient_id);
        submit=findViewById(R.id.submit_button);
        next=findViewById(R.id.next_button);
        bt=findViewById(R.id.connect_Bluetooth);
    }
    private void implementListeners() {
        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logIn();
            }
        });
        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent nextActivity;
                nextActivity=new Intent(VerifyPatient.this,IOTDataActivity.class);
                startActivity(nextActivity);
                finish();
            }
        });
        /*bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i;
                i = new Intent(VerifyPatient.this,MainActivity.class);
                startActivity(i);
            }
        });*/
    }
    private void logIn() {
        local_patient_id=pat_ID.getText().toString().trim();
        String VerifyURL="http://192.168.43.99/hackServer/validate.php";
        StringRequest stringRequest;
        stringRequest = new StringRequest(Request.Method.POST, VerifyURL, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    Log.e("RESUt =====",response);
                    //if any response comes
                    //It will fetch out the JSON formatted data
                    Log.e("=======",response);
                    JSONObject jsonObject = new JSONObject(response);
                    //to get the result for the query fired
                    String success = jsonObject.getString("success");
                    //local_patname=jsonObject.getString("n");
                    if (success.equals("1")) {
                        LinearLayout.LayoutParams params=(LinearLayout.LayoutParams)next.getLayoutParams();
                        params.weight=1;
                        next.setVisibility(View.VISIBLE);
                    }
                    else
                    {
                        Toast.makeText(VerifyPatient.this, "Patient not found!", Toast.LENGTH_LONG).show();
                        LinearLayout.LayoutParams params=(LinearLayout.LayoutParams)next.getLayoutParams();
                        params.weight=0;
                        next.setVisibility(View.GONE);
                    }
                } catch (JSONException e) {
                    Log.e("Json=====",e.toString());
                    e.printStackTrace();
                    Toast.makeText(VerifyPatient.this, "JOSNObj " + e.toString(), Toast.LENGTH_SHORT).show();
                    LinearLayout.LayoutParams params=(LinearLayout.LayoutParams)next.getLayoutParams();
                    params.weight=0;
                    next.setVisibility(View.GONE);

                }
            }
        }, new Response.ErrorListener()
        {
            @Override
            public void onErrorResponse(VolleyError error)
            {
                Log.e("Volley Error =======",error.toString());
                Toast.makeText(VerifyPatient.this, "Volley  "+error.toString(), Toast.LENGTH_SHORT).show();
                LinearLayout.LayoutParams params=(LinearLayout.LayoutParams)next.getLayoutParams();
                params.weight=0;
                next.setVisibility(View.GONE);
            }
        }
        )
        {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String,String> params = new HashMap<>();
                params.put("patient_id",local_patient_id);
                return params;
            }
        };
        RequestQueue requestQueue= Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }
    public static String getDocs(){return local_doc_id;}
    public static String getPats(){return local_patient_id;}
    public static String getPatname(){ return local_patname;}
}
