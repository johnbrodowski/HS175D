package com.hy.syma.location;

import android.app.Service;
import android.content.Intent;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.helper.f;
import java.util.List;
import m4.d;
import org.libsdl.app.FlySendGPSInfo;

/* JADX INFO: loaded from: classes.dex */
public class MyLocationService extends Service {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f5884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f5885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f5886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FlySendGPSInfo f5887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b4.a f5888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f f5889h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SettingHelper f5891j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private d f5893l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5882a = "MyLocationService";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5883b = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f5890i = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f5892k = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private LocationListener f5894m = new a();

    class a implements LocationListener {
        a() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            Log.d("MyLocationService", "onLocationChanged: " + location.getLatitude() + "," + location.getLongitude());
            MyLocationService.this.f5884c = location.getLatitude();
            MyLocationService.this.f5885d = location.getLongitude();
            MyLocationService.this.f5886e = location.getAltitude();
            MyLocationService.this.f5887f.setFollowGpsLat(new Double(MyLocationService.this.f5884c * 1.0E7d).intValue());
            MyLocationService.this.f5887f.setFollowGpsLon(new Double(MyLocationService.this.f5885d * 1.0E7d).intValue());
            MyLocationService.this.m();
            if (MyLocationService.this.f5886e != 0.0d || MyLocationService.this.f5884c != 0.0d) {
                MyLocationService.this.f5889h.e(MyLocationService.this.f5886e, MyLocationService.this.f5884c, MyLocationService.this.f5885d);
            }
            if (!MyLocationService.this.f5892k) {
                MyLocationService.this.f5892k = true;
                MyLocationService.this.f5891j.H1((float) MyLocationService.this.f5884c);
                MyLocationService.this.f5891j.I1((float) MyLocationService.this.f5885d);
            }
            MyLocationService.this.f5893l.j(location);
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i7, Bundle bundle) {
        }
    }

    public void m() {
        this.f5888g.I(this.f5887f);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.d("MyLocationService", "onCreate");
        this.f5893l = d.h();
        this.f5891j = SettingHelper.O(this);
        if (ContextCompat.checkSelfPermission(getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") == 0 || ContextCompat.checkSelfPermission(getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            this.f5888g = b4.a.n();
            this.f5889h = f.b(this);
            this.f5887f = new FlySendGPSInfo();
            LocationManager locationManager = (LocationManager) getSystemService("location");
            List<String> providers = locationManager.getProviders(true);
            Log.d("MyLocationService", "locationProvider: " + (providers.contains("network") ? "network" : providers.contains("gps") ? "gps" : "passive"));
            Location lastKnownLocation = locationManager.getLastKnownLocation("gps");
            if (lastKnownLocation == null && (lastKnownLocation = locationManager.getLastKnownLocation("network")) == null) {
                lastKnownLocation = locationManager.getLastKnownLocation("passive");
            }
            if (lastKnownLocation != null) {
                this.f5884c = lastKnownLocation.getLatitude();
                this.f5885d = lastKnownLocation.getLongitude();
                this.f5886e = lastKnownLocation.getAltitude();
                com.hy.syma.helper.d.c().p((float) this.f5886e);
                if (!this.f5892k) {
                    this.f5892k = true;
                    this.f5891j.H1((float) this.f5884c);
                    this.f5891j.I1((float) this.f5885d);
                }
                double d8 = this.f5886e;
                if (d8 != 0.0d || this.f5884c != 0.0d) {
                    this.f5889h.e(d8, this.f5884c, this.f5885d);
                }
                Log.d("MyLocationService", "last location:" + lastKnownLocation.getLatitude() + " , " + lastKnownLocation.getLongitude() + " , " + lastKnownLocation.getAltitude());
            }
            locationManager.requestLocationUpdates("gps", 200L, 0.0f, this.f5894m);
        }
    }
}
