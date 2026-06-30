package s3;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import b3.a;
import com.hy.hs_fly2.R;
import com.hy.syma.bluetooth.BlueToothDeviceActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t4.d0;

/* JADX INFO: loaded from: classes.dex */
public class d extends u4.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ListView f10515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Button f10516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f10517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ProgressBar f10518j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private s3.e f10520l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private BluetoothAdapter f10523o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final e f10524p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f10525q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f10528t;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f10519k = BlueToothDeviceActivity.class.getSimpleName();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List f10521m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List f10522n = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    Handler f10526r = new c(Looper.getMainLooper());

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final BroadcastReceiver f10527s = new C0132d();

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i7, long j7) {
            String strA = ((f) d.this.f10521m.get(i7)).a();
            d.this.f10523o.cancelDiscovery();
            d.this.y(strA);
        }
    }

    class c extends Handler {
        c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (d.this.getActivity() != null) {
                d.this.f10515g.setEnabled(true);
                d0.e(d.this.getActivity(), ((Integer) message.obj).intValue());
            }
        }
    }

    /* JADX INFO: renamed from: s3.d$d, reason: collision with other inner class name */
    class C0132d extends BroadcastReceiver {
        C0132d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (!"android.bluetooth.device.action.FOUND".equals(action)) {
                if ("android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action)) {
                    d.this.f10517i.setVisibility(8);
                    d.this.f10518j.setVisibility(8);
                    d.this.f10516h.setEnabled(true);
                    StringBuilder sb = new StringBuilder();
                    sb.append("finish discovery");
                    sb.append(d.this.f10520l.getCount() - 2);
                    Log.i("tag", sb.toString());
                    return;
                }
                if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(action)) {
                    d.this.f10516h.setEnabled(true);
                    int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
                    if (intExtra == 10) {
                        d0.g(d.this.getActivity(), "蓝牙已关闭");
                    }
                    if (intExtra == 12) {
                        d0.g(d.this.getActivity(), "蓝牙已开启");
                        return;
                    }
                    return;
                }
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
            Log.e(d.this.f10519k, "\nBlueToothName:\t" + bluetoothDevice.getName() + "\nMacAddress:\t" + bluetoothDevice.getAddress() + "\nrssi:\t" + ((int) s7));
            if (bluetoothDevice.getBondState() != 12) {
                Iterator it = d.this.f10522n.iterator();
                while (it.hasNext() && !((f) it.next()).a().equals(fVar.a())) {
                }
                return;
            }
            for (int i7 = 0; i7 < d.this.f10521m.size(); i7++) {
                if (((f) d.this.f10521m.get(i7)).a().equals(fVar.a())) {
                    ((f) d.this.f10521m.get(i7)).f(fVar.c());
                    d.this.f10520l.notifyDataSetChanged();
                    return;
                }
            }
            d.this.f10521m.add(fVar);
            d.this.f10520l.notifyDataSetChanged();
        }
    }

    public interface e {
        void a(String str);
    }

    public d(e eVar) {
        this.f10524p = eVar;
    }

    private void r(View view) {
        this.f10515g = (ListView) view.findViewById(R.id.lv_devices);
        this.f10516h = (Button) view.findViewById(R.id.btn_search);
        this.f10517i = (TextView) view.findViewById(R.id.tv_search);
        this.f10518j = (ProgressBar) view.findViewById(R.id.pb_search);
        View viewFindViewById = view.findViewById(R.id.btn_search);
        this.f10528t = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: s3.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f10514a.v(view2);
            }
        });
    }

    private void s() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.f10523o = defaultAdapter;
        if (defaultAdapter == null) {
            d0.h(getActivity(), "Bluetooth is not supported by the device", 1);
        } else if (defaultAdapter.isEnabled()) {
            x();
        } else {
            startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 2);
        }
    }

    private void t() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.device.action.FOUND");
            intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            if (Build.VERSION.SDK_INT >= 26) {
                getActivity().registerReceiver(this.f10527s, intentFilter, 4);
            } else {
                getActivity().registerReceiver(this.f10527s, intentFilter);
            }
        } catch (Exception unused) {
        }
    }

    private void u() {
        s3.e eVar = new s3.e(this.f10521m, this.f10522n, getActivity());
        this.f10520l = eVar;
        this.f10515g.setAdapter((ListAdapter) eVar);
        this.f10515g.setOnItemClickListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(View view) {
        w();
    }

    private void w() {
        s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(String str) {
        this.f10515g.setEnabled(false);
        this.f10525q = false;
        Log.d(this.f10519k, "testConnect: ");
        h.d().b(new a.b().t(getContext()).s(e3.d.BLUETOOTH).u(str).r(e3.c.TSC).q(new b(str)).p());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_bluetooth, viewGroup, false);
        r(viewInflate);
        e();
        u();
        s();
        t();
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        try {
            BluetoothAdapter bluetoothAdapter = this.f10523o;
            if (bluetoothAdapter != null) {
                bluetoothAdapter.cancelDiscovery();
            }
            if (this.f10527s != null) {
                getActivity().unregisterReceiver(this.f10527s);
            }
        } catch (Exception unused) {
        }
    }

    public void x() {
        this.f10516h.setEnabled(false);
        this.f10517i.setVisibility(0);
        this.f10518j.setVisibility(0);
        this.f10523o.startDiscovery();
    }

    class b implements e3.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10530a;

        b(String str) {
            this.f10530a = str;
        }

        @Override // e3.b
        public void P() {
            d dVar = d.this;
            dVar.f10525q = true;
            Handler handler = dVar.f10526r;
            handler.sendMessage(handler.obtainMessage(0, Integer.valueOf(R.string.conn_fail)));
        }

        @Override // e3.b
        public void r(b3.a aVar) {
            Handler handler = d.this.f10526r;
            handler.sendMessage(handler.obtainMessage(0, Integer.valueOf(R.string.conn_success)));
            d dVar = d.this;
            dVar.f10525q = true;
            if (dVar.f10524p != null) {
                d.this.f10524p.a(this.f10530a);
            }
            d.this.dismiss();
        }

        @Override // e3.b
        public void y() {
            d dVar = d.this;
            dVar.f10525q = true;
            Handler handler = dVar.f10526r;
            handler.sendMessage(handler.obtainMessage(0, Integer.valueOf(R.string.conn_fail)));
        }

        @Override // e3.b
        public void R() {
        }

        @Override // e3.b
        public void i() {
        }

        @Override // e3.b
        public void Q(byte[] bArr) {
        }
    }
}
