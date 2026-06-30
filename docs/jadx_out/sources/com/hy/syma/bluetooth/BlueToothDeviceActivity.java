package com.hy.syma.bluetooth;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.hy.hs_fly2.R;
import com.hy.syma.bluetooth.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import s3.f;
import s3.j;
import t4.d0;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"MissingPermission"})
public class BlueToothDeviceActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private s3.e f5667c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BluetoothAdapter f5670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.hy.syma.bluetooth.a f5671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private LocationManager f5672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Button f5673i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5665a = BlueToothDeviceActivity.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListView f5666b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f5668d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f5669e = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final BroadcastReceiver f5674j = new a();

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (!"android.bluetooth.device.action.FOUND".equals(action)) {
                if (!"android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action)) {
                    if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(action) && intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE) == 10) {
                        BlueToothDeviceActivity.this.finish();
                        return;
                    }
                    return;
                }
                BlueToothDeviceActivity.this.setProgressBarIndeterminateVisibility(false);
                BlueToothDeviceActivity.this.setTitle(R.string.complete);
                StringBuilder sb = new StringBuilder();
                sb.append("finish discovery");
                sb.append(BlueToothDeviceActivity.this.f5667c.getCount() - 2);
                Log.i("tag", sb.toString());
                return;
            }
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            f fVar = new f();
            short s7 = intent.getExtras().getShort("android.bluetooth.device.extra.RSSI");
            if (bluetoothDevice == null || bluetoothDevice.getName() == null) {
                fVar.e("unKnow");
            } else {
                fVar.e(bluetoothDevice.getName());
            }
            fVar.d(bluetoothDevice.getAddress());
            fVar.f(((int) s7) + "");
            Log.e(BlueToothDeviceActivity.this.f5665a, "\nBlueToothName:\t" + bluetoothDevice.getName() + "\nMacAddress:\t" + bluetoothDevice.getAddress() + "\nrssi:\t" + ((int) s7));
            if (bluetoothDevice.getBondState() != 12) {
                Iterator it = BlueToothDeviceActivity.this.f5669e.iterator();
                while (it.hasNext()) {
                    if (((f) it.next()).a().equals(fVar.a())) {
                        return;
                    }
                }
                BlueToothDeviceActivity.this.f5669e.add(fVar);
                Collections.sort(BlueToothDeviceActivity.this.f5669e, new e());
                BlueToothDeviceActivity.this.f5667c.notifyDataSetChanged();
                return;
            }
            for (int i7 = 0; i7 < BlueToothDeviceActivity.this.f5668d.size(); i7++) {
                if (((f) BlueToothDeviceActivity.this.f5668d.get(i7)).a().equals(fVar.a())) {
                    ((f) BlueToothDeviceActivity.this.f5668d.get(i7)).f(fVar.c());
                    BlueToothDeviceActivity.this.f5667c.notifyDataSetChanged();
                    return;
                }
            }
            BlueToothDeviceActivity.this.f5668d.add(fVar);
            BlueToothDeviceActivity.this.f5667c.notifyDataSetChanged();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BlueToothDeviceActivity.this.b0();
        }
    }

    class c implements AdapterView.OnItemClickListener {
        c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i7, long j7) {
            String strA = ((f) BlueToothDeviceActivity.this.f5668d.get(i7)).a();
            BlueToothDeviceActivity.this.f5670f.cancelDiscovery();
            Log.d(BlueToothDeviceActivity.this.f5665a, "onItemClick_mac: " + strA);
            Intent intent = new Intent();
            intent.putExtra("address", strA);
            BlueToothDeviceActivity.this.setResult(-1, intent);
            BlueToothDeviceActivity.this.finish();
        }
    }

    class d implements a.b {

        class a implements DialogInterface.OnClickListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i7) {
                Intent intent = new Intent();
                intent.setAction("android.settings.LOCATION_SOURCE_SETTINGS");
                intent.addFlags(268435456);
                BlueToothDeviceActivity.this.startActivityForResult(intent, 3);
            }
        }

        d() {
        }

        @Override // com.hy.syma.bluetooth.a.b
        public void a(String... strArr) {
            if (Build.VERSION.SDK_INT < 29 || BlueToothDeviceActivity.this.f5672h.isProviderEnabled("gps")) {
                BlueToothDeviceActivity.this.e0();
            } else {
                new AlertDialog.Builder(BlueToothDeviceActivity.this).setTitle(BlueToothDeviceActivity.this.getString(R.string.tip)).setMessage(BlueToothDeviceActivity.this.getString(R.string.gps_permission)).setIcon(R.mipmap.ic_launcher).setPositiveButton(BlueToothDeviceActivity.this.getString(R.string.ok), new a()).create().show();
            }
        }

        @Override // com.hy.syma.bluetooth.a.b
        public void b(String... strArr) {
            for (String str : strArr) {
                str.hashCode();
                if (str.equals("android.permission.ACCESS_FINE_LOCATION")) {
                    BlueToothDeviceActivity blueToothDeviceActivity = BlueToothDeviceActivity.this;
                    j.a(blueToothDeviceActivity, blueToothDeviceActivity.getString(R.string.no_permission));
                }
            }
        }
    }

    static class e implements Comparator {
        e() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((f) obj).c().compareTo(((f) obj2).c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.f5670f = defaultAdapter;
        if (defaultAdapter == null) {
            d0.h(this, "Bluetooth is not supported by the device", 1);
            return;
        }
        if (!defaultAdapter.isEnabled()) {
            startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 2);
            return;
        }
        this.f5672h = (LocationManager) getSystemService("location");
        com.hy.syma.bluetooth.a aVar = new com.hy.syma.bluetooth.a(this);
        this.f5671g = aVar;
        aVar.i(getString(R.string.permission), new d(), "android.permission.ACCESS_FINE_LOCATION");
    }

    private void c0() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.device.action.FOUND");
            intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            if (Build.VERSION.SDK_INT >= 26) {
                registerReceiver(this.f5674j, intentFilter, 4);
            } else {
                registerReceiver(this.f5674j, intentFilter);
            }
        } catch (Exception unused) {
        }
    }

    private void d0() {
        this.f5666b = (ListView) findViewById(R.id.lv_devices);
        Button button = (Button) findViewById(R.id.btn_search);
        this.f5673i = button;
        button.setOnClickListener(new b());
        s3.e eVar = new s3.e(this.f5668d, this.f5669e, this);
        this.f5667c = eVar;
        this.f5666b.setAdapter((ListAdapter) eVar);
        this.f5666b.setOnItemClickListener(new c());
    }

    public void e0() {
        this.f5673i.setVisibility(8);
        setTitle(getString(R.string.searching));
        setProgressBarIndeterminateVisibility(true);
        this.f5670f.startDiscovery();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i7, int i8, Intent intent) {
        super.onActivityResult(i7, i8, intent);
        if (i7 != 2) {
            if (i7 == 3 && i8 == -1) {
                b0();
                return;
            }
            return;
        }
        if (i8 == -1) {
            b0();
        } else {
            d0.f(this, R.string.bluetooth_is_not_enabled, 0);
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(2);
        requestWindowFeature(5);
        setContentView(R.layout.activity_bluetooth);
        d0();
        b0();
        c0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        try {
            BluetoothAdapter bluetoothAdapter = this.f5670f;
            if (bluetoothAdapter != null) {
                bluetoothAdapter.cancelDiscovery();
            }
            BroadcastReceiver broadcastReceiver = this.f5674j;
            if (broadcastReceiver != null) {
                unregisterReceiver(broadcastReceiver);
            }
        } catch (Exception unused) {
        }
    }
}
