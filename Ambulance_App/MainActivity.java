package com.example.b;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import java.io.IOException;
import java.util.Set;
import java.util.UUID;

public class MainActivity extends AppCompatActivity {

    TextView status;
    ListView listView;
    Button listDevices, next;
    static BluetoothSocket mSocket;
    static BluetoothAdapter bluetoothAdapter;
    BluetoothDevice[] btArray;
    ArrayAdapter<String> btArrayAdapter;

    static final String APP_NAME = "Ambulance";
    static final String uuid = "00001101-0000-1000-8000-00805F9B34FB";
    static final UUID MY_UUID = UUID.fromString(uuid);
    static final int STATE_CONNECTING = 1;
    static final int STATE_CONNECTED = 2;
    static final int STATE_CONNECTION_FAILED = 3;
    final int REQUEST_ENABLE_BLUETOOTH = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        findViewByIdes();
        bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        if (!bluetoothAdapter.isEnabled()) {
            Intent enableIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
            startActivityForResult(enableIntent, REQUEST_ENABLE_BLUETOOTH);
        }
        implementListeners();
    }

    Handler handler = new Handler(new Handler.Callback() {
        @Override
        public boolean handleMessage(Message msg) {

            switch (msg.what) {
                case STATE_CONNECTING:
                    status.setText("CONNECTING...");
                    break;
                case STATE_CONNECTED:
                    status.setText("CONNECTED");
                    LinearLayout.LayoutParams listDevice_params = (LinearLayout.LayoutParams) listDevices.getLayoutParams();
                    listDevice_params.width = 0;
                    listDevices.setLayoutParams(listDevice_params);
                    next.setVisibility(View.VISIBLE);
                    break;
                case STATE_CONNECTION_FAILED:
                    status.setText("CONNECTION FAILED !");
                    break;
            }
            return true;
        }
    });

    private void findViewByIdes() {
        //main_activity variables
        status = (TextView) findViewById(R.id.status);
        listView = (ListView) findViewById(R.id.listView);
        listDevices = (Button) findViewById(R.id.listDevices_button);
        next = (Button) findViewById(R.id.next_button);
    }

    private void implementListeners() {
        listDevices.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Set<BluetoothDevice> bt = bluetoothAdapter.getBondedDevices();
                btArrayAdapter = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1);
                //BluetoothDevice bt=bluetoothAdapter.getRemoteDevice(address);
                String[] strings = new String[bt.size()];
                btArray = new BluetoothDevice[bt.size()];
                int index = 0;
                if (bt.size() > 0) {
                    for (BluetoothDevice device : bt) {
                        btArray[index] = device;
                        strings[index] = device.getName();
                        index++;
                        btArrayAdapter.add(device.getName() + "\n" + device.getAddress());
                    }
                    //ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1, strings);
                    listView.setAdapter(btArrayAdapter);
                }
            }
        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                status.setText("CONNECTING...");
                String info = ((TextView) view).getText().toString();
                String address = info.substring(info.length() - 17);
                String name = info.substring(0, info.length() - 17);
                //ClientClass clientClass=new ClientClass(btArray[position]);
                ClientClass clientClass = new ClientClass(bluetoothAdapter.getRemoteDevice(address));
                clientClass.start();
            }
        });

        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent nextIntent;
                nextIntent = new Intent(MainActivity.this, VerifyPatient.class);
                startActivity(nextIntent);
            }
        });
    }

    public class ClientClass extends Thread {
        private BluetoothDevice device;
        private BluetoothSocket socket;

        public ClientClass(BluetoothDevice device1) {
            device = device1;
        }

        public void run() {
            try {
                socket = device.createRfcommSocketToServiceRecord(MY_UUID);
                mSocket = socket;
            } catch (IOException e) {
                e.printStackTrace();
            }
            try {
                socket.connect();
                Message message = Message.obtain();
                message.what = STATE_CONNECTED;
                handler.sendMessage(message);
                //receive=new Receive(socket);
                //receive.start();
            } catch (IOException el) {
                el.printStackTrace();
                Message message = Message.obtain();
                message.what = STATE_CONNECTION_FAILED;
                handler.sendMessage(message);
            }
        }
    }

    public static BluetoothSocket getBTSocket() {
        return mSocket;
    }
}