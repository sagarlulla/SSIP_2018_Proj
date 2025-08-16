package tech.geekx.android.bluejar.BlueJar_Instant;

import android.app.DownloadManager;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothServerSocket;
import android.bluetooth.BluetoothSocket;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.StringRes;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.view.textclassifier.TextSelection;
import android.widget.Button;
import android.widget.TextView;

import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

import tech.geekx.android.bluejar.BlueJar_Instant.R;

public class IOTDataActivity extends AppCompatActivity  {

    TextView eeg,ecg,pulse,bodyheat,roomheat,bloodmeter;
    Button send;

    static final int STATE_MESSAGE_RECEIVED=1;
    static final String APP_NAME="BlueJar";
    static final String uuid="8f0d2c6c-7657-4b03-80d8-69bfcffd3bd6";
    static final UUID MY_UUID=UUID.fromString(uuid);
    final int REQUEST_ENABLE_BLUETOOTH=1;
    //MainActivity n;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_iot_data);
        BluetoothSocket sock=MainActivity.getBTSocket();
        if (!MainActivity.bluetoothAdapter.isEnabled()) {
            Intent enableBt = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
            startActivityForResult(enableBt, REQUEST_ENABLE_BLUETOOTH);
        }
        findViewByIdes();
        Receive receive = new Receive(sock);
        receive.start();
        implementListeners();
    }

    private void implementListeners() {

        send.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //STEP 1: Convert data to jSON/XML
                //STEP 2: Send data to server
                //We will code this part later on
            }
        });
    }

    private void findViewByIdes()
    {
        //iot_data_activity variables
        send=(Button) findViewById(R.id.send);
        eeg=(TextView) findViewById(R.id.eeg_data);
        ecg=(TextView) findViewById(R.id.ecg_data);
        pulse=(TextView) findViewById(R.id.pulse_data);
        bodyheat=(TextView) findViewById(R.id.bodyheat_data);
        roomheat=(TextView) findViewById(R.id.roomheat_data);
        bloodmeter=(TextView) findViewById(R.id.bloodmeter_data);
    }

    private class Receive extends Thread
    {
        private final BluetoothSocket bluetoothSocket;
        private final InputStream inputStream;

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

    private class SendDataToBlueWEB extends Thread
    {

    }

    Handler handler=new Handler(new Handler.Callback() {
        @Override
        public boolean handleMessage(Message msg) {

            switch (msg.what)
            {
                case STATE_MESSAGE_RECEIVED:
                    byte[] readBuffer=(byte[]) msg.obj;
                    String tempMsg=new String(readBuffer,0,msg.arg1);
                    eeg.setText(tempMsg);
                    break;
            }
            return true;
        }
    });
}
