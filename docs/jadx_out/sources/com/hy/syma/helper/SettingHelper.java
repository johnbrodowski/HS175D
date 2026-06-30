package com.hy.syma.helper;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hy.syma.model.GalleryInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import zendesk.support.Request;

/* JADX INFO: loaded from: classes.dex */
public class SettingHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SharedPreferences f5783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SettingHelper f5784b;

    public SettingHelper(Context context) {
        f5783a = context.getSharedPreferences("my_prefs", 0);
    }

    public static SettingHelper O(Context context) {
        if (f5784b == null) {
            f5784b = new SettingHelper(context);
        }
        return f5784b;
    }

    public static Locale p(Context context) {
        return context.getResources().getConfiguration().getLocales().get(0);
    }

    public static boolean t() {
        return f5783a.getString("key_language", Locale.SIMPLIFIED_CHINESE.getLanguage()).equals(Locale.CHINESE.getLanguage());
    }

    public String A() {
        return f5783a.getString("KEY_EMAIL", "");
    }

    public boolean A0() {
        return f5783a.getBoolean("KEY_REJECT_PREMISSION", false);
    }

    public void A1(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_LOGIN_NUM", str);
        editorEdit.commit();
    }

    public String B() {
        return f5783a.getString("KEY_FW_VERSION", "N/A");
    }

    public boolean B0() {
        return f5783a.getBoolean("KEY_SHOW_OSD", false);
    }

    public void B1(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_MALL_INFO", str);
        editorEdit.commit();
    }

    public int C() {
        return f5783a.getInt("key_firmware_update", 0);
    }

    public boolean C0() {
        return f5783a.getBoolean("KEY_SOUND_OPEN", true);
    }

    public void C1(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_MAP_MODEL_SELECT", i7);
        editorEdit.commit();
    }

    public float D() {
        return f5783a.getFloat("KEY_FLY_LAT", 0.0f);
    }

    public boolean D0() {
        return f5783a.getBoolean("KEY_SOUND_TIPS", true);
    }

    public void D1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("key_mode", z7);
        editorEdit.commit();
    }

    public float E() {
        return f5783a.getFloat("KEY_FLY_LON", 0.0f);
    }

    public boolean E0() {
        return f5783a.getBoolean("KEY_STREAM_FORMAT", false);
    }

    public void E1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("key_net_first", z7);
        editorEdit.commit();
    }

    public ArrayList F() {
        ArrayList arrayList = new ArrayList();
        String string = f5783a.getString("key_mediacodec_mp4_list", null);
        return string == null ? arrayList : (ArrayList) new Gson().fromJson(string, new TypeToken<ArrayList<GalleryInfo>>() { // from class: com.hy.syma.helper.SettingHelper.2
        }.getType());
    }

    public boolean F0() {
        return f5783a.getBoolean("KEY_TF_TIPS", true);
    }

    public void F1(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("key_net_type", i7);
        editorEdit.commit();
    }

    public int G() {
        return f5783a.getInt("KEY_GIFT_BIG", 0);
    }

    public void G0(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("key_acc_mode", z7);
        editorEdit.commit();
    }

    public void G1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_NOVICE_MODE", z7);
        editorEdit.commit();
    }

    public int H() {
        return f5783a.getInt("KEY_GIFT_SMALL", 0);
    }

    public void H0(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_APP_ID", i7);
        editorEdit.commit();
    }

    public void H1(float f7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putFloat("KEY_PHONE_LAT", f7);
        editorEdit.commit();
    }

    public String I() {
        return f5783a.getString("KEY_HardwareVersion", "");
    }

    public void I0(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_APP_TAG", i7);
        editorEdit.commit();
    }

    public void I1(float f7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putFloat("KEY_PHONE_LON", f7);
        editorEdit.commit();
    }

    public boolean J() {
        return f5783a.getBoolean("key_helper_grids", false);
    }

    public void J0(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_USER_AVATAR", i7);
        editorEdit.commit();
    }

    public void J1(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("key_platform", i7);
        editorEdit.commit();
    }

    public boolean K() {
        return f5783a.getBoolean("KEY_HELPER_STAR", false);
    }

    public void K0(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_BOOTVersion", str);
        editorEdit.commit();
    }

    public void K1(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("key_platform_data", str);
        editorEdit.commit();
    }

    public boolean L() {
        return f5783a.getBoolean("KEY_HELPER_X", false);
    }

    public void L0(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_BLUETOOTH_MAC", str);
        editorEdit.commit();
    }

    public void L1(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_PLATFORM_FACTORY_ID", i7);
        editorEdit.commit();
    }

    public boolean M() {
        return f5783a.getBoolean("KEY_HW_ACC", false);
    }

    public void M0(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_BOTTOM_TIPS", z7);
        editorEdit.commit();
    }

    public void M1(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_PLATFORM_ID", i7);
        editorEdit.commit();
    }

    public int N() {
        return f5783a.getInt("KEY_IMAGE_RATIO", 0);
    }

    public void N0(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("key_camera_id", i7);
        editorEdit.commit();
    }

    public void N1(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_PLATFORM_VERSION", str);
        editorEdit.commit();
    }

    public void O0(com.hy.syma.model.b bVar) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        try {
            if (bVar == null) {
                editorEdit.putString("key_camera_info", "");
            } else {
                editorEdit.putString("key_camera_info", bVar.X().toString());
            }
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        editorEdit.commit();
    }

    public void O1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_PORTRAIT", z7);
        editorEdit.commit();
    }

    public String P() {
        return f5783a.getString("KEY_USER_TYPE", NotificationCompat.CATEGORY_EMAIL);
    }

    public void P0(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_CARD_STATUS", z7);
        editorEdit.commit();
    }

    public void P1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("key_record_audio", z7);
        editorEdit.commit();
    }

    public String Q() {
        String language = Locale.getDefault().getLanguage();
        Locale locale = Locale.CHINA;
        if (language.equals(locale.getLanguage())) {
            return f5783a.getString("key_language", locale.getLanguage());
        }
        if (language.equals(Locale.JAPAN.getLanguage())) {
            return f5783a.getString("key_language", Locale.JAPANESE.getLanguage());
        }
        Locale locale2 = Locale.GERMAN;
        return language.equals(locale2.getLanguage()) ? f5783a.getString("key_language", locale2.getLanguage()) : f5783a.getString("key_language", Locale.ENGLISH.getLanguage());
    }

    public void Q0(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_POLICY", z7);
        editorEdit.commit();
    }

    public void Q1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_REJECT_PREMISSION", z7);
        editorEdit.commit();
    }

    public int R() {
        return f5783a.getInt("KEY_LAST_GOHOME_HEIGHT", 50);
    }

    public void R0(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_PRIVACY", z7);
        editorEdit.commit();
    }

    public synchronized void R1(Request request) {
        try {
            List listK0 = k0();
            int i7 = 0;
            while (true) {
                if (i7 >= listK0.size()) {
                    listK0.add(request);
                    break;
                } else {
                    if (((Request) listK0.get(i7)).getId().equals(request.getId())) {
                        listK0.set(i7, request);
                        break;
                    }
                    i7++;
                }
            }
            SharedPreferences.Editor editorEdit = f5783a.edit();
            editorEdit.putString("KEY_REQUEST", new Gson().toJson(listK0));
            editorEdit.commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    public int S() {
        return f5783a.getInt("KEY_LAST_HEIGHT", 120);
    }

    public void S0(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_CLICK_GET_FREE", i7);
        editorEdit.commit();
    }

    public void S1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_SHOW_OSD", z7);
        editorEdit.commit();
    }

    public String T() {
        return f5783a.getString("key_last_pic_name", "");
    }

    public void T0(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_CONNECT_TIPS", z7);
        editorEdit.commit();
    }

    public void T1(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_SoftwareVersion", str);
        editorEdit.commit();
    }

    public int U() {
        return f5783a.getInt("KEY_LAST_RADIUS", 1000);
    }

    public void U0(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_CREATE_NUM", str);
        editorEdit.commit();
    }

    public void U1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_SOUND_OPEN", z7);
        editorEdit.commit();
    }

    public String V() {
        return f5783a.getString("KEY_LOCATION_CITY", "");
    }

    public void V0(String str) {
        if (str == null) {
            str = "";
        }
        if (str.length() > 10) {
            str = str.substring(0, 10);
        }
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_CREATE_TIME", str);
        editorEdit.commit();
    }

    public void V1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_SOUND_TIPS", z7);
        editorEdit.commit();
    }

    public String W() {
        return f5783a.getString("KEY_LOCATION_COUNTRY", "");
    }

    public void W0(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_DEF_GOHOME_HEIGHT", i7);
        editorEdit.commit();
    }

    public void W1(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_STABILITATION", i7);
        editorEdit.commit();
    }

    public String X() {
        return f5783a.getString("KEY_LOCATION_PROVINCE", "");
    }

    public void X0(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_DEF_HEIGHT", i7);
        editorEdit.commit();
    }

    public void X1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_STREAM_FORMAT", z7);
        editorEdit.commit();
    }

    public String Y() {
        return f5783a.getString("KEY_LOGIN_NUM", "");
    }

    public void Y0(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_DEF_RADIUS", i7);
        editorEdit.commit();
    }

    public void Y1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_TF_TIPS", z7);
        editorEdit.commit();
    }

    public String Z() {
        return f5783a.getString("KEY_MALL_INFO", "");
    }

    public void Z0(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_DEF_LANGUAGE", str);
        editorEdit.commit();
    }

    public void Z1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_TAKE_HD", z7);
        editorEdit.commit();
    }

    public boolean a() {
        return f5783a.getBoolean("key_acc_mode", false);
    }

    public int a0() {
        return f5783a.getInt("KEY_MAP_MODEL_SELECT", 0);
    }

    public void a1(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("key_detection_mode", i7);
        editorEdit.commit();
    }

    public void a2(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_UNIT_INT", i7);
        editorEdit.commit();
    }

    public int b() {
        return f5783a.getInt("KEY_APP_ID", 0);
    }

    public boolean b0() {
        return f5783a.getBoolean("key_net_first", true);
    }

    public void b1(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_DEVICE_ID", str);
        editorEdit.commit();
    }

    public void b2(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_USER_ID", i7);
        editorEdit.commit();
    }

    public int c() {
        return f5783a.getInt("KEY_USER_AVATAR", 0);
    }

    public int c0() {
        return f5783a.getInt("key_net_type", 1);
    }

    public void c1(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_DRONE_MODEL", str);
        editorEdit.commit();
    }

    public void c2(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_USER_NAME", str);
        editorEdit.commit();
    }

    public String d() {
        return f5783a.getString("KEY_BOOTVersion", "");
    }

    public float d0() {
        return f5783a.getFloat("KEY_PHONE_LAT", 35.414177f);
    }

    public void d1(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_DRONE_VERSION", str);
        editorEdit.commit();
    }

    public void d2(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_USER_PWD", str);
        editorEdit.commit();
    }

    public String e() {
        return f5783a.getString("KEY_BLUETOOTH_MAC", "");
    }

    public float e0() {
        return f5783a.getFloat("KEY_PHONE_LON", 137.5458f);
    }

    public void e1(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_DRONE_VERSION_NUM", str);
        editorEdit.commit();
    }

    public void e2(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_VERSION_BATE", z7);
        editorEdit.commit();
    }

    public boolean f() {
        return f5783a.getBoolean("KEY_BOTTOM_TIPS", false);
    }

    public String f0() {
        return f5783a.getString("key_platform_data", "N/A");
    }

    public void f1(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_EMAIL", str);
        editorEdit.commit();
    }

    public void f2(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_VERSION_STR", str);
        editorEdit.commit();
    }

    public int g() {
        return f5783a.getInt("key_camera_id", 0);
    }

    public int g0() {
        return f5783a.getInt("KEY_PLATFORM_FACTORY_ID", -1);
    }

    public void g1(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_EquipmentType", str);
        editorEdit.commit();
    }

    public com.hy.syma.model.b h() {
        try {
            return com.hy.syma.model.b.w(f5783a.getString("key_camera_info", ""));
        } catch (JSONException unused) {
            return null;
        }
    }

    public int h0() {
        return f5783a.getInt("KEY_PLATFORM_ID", -1);
    }

    public void h1(float f7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putFloat("KEY_FLY_LAT", f7);
        editorEdit.commit();
    }

    public String i() {
        return f5783a.getString("key_camera_version", "N/A");
    }

    public String i0() {
        return f5783a.getString("KEY_PLATFORM_VERSION", "--");
    }

    public void i1(float f7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putFloat("KEY_FLY_LON", f7);
        editorEdit.commit();
    }

    public boolean j() {
        return f5783a.getBoolean("KEY_CARD_STATUS", false);
    }

    public boolean j0() {
        return f5783a.getBoolean("key_record_audio", false);
    }

    public void j1(ArrayList arrayList) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("key_mediacodec_mp4_list", new Gson().toJson(arrayList));
        editorEdit.commit();
    }

    public int k() {
        return f5783a.getInt("KEY_CLICK_GET_FREE", 0);
    }

    public List k0() {
        ArrayList arrayList = new ArrayList();
        String string = f5783a.getString("KEY_REQUEST", null);
        return string == null ? arrayList : (List) new Gson().fromJson(string, new TypeToken<ArrayList<Request>>() { // from class: com.hy.syma.helper.SettingHelper.3
        }.getType());
    }

    public void k1(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_GIFT_BIG", i7);
        editorEdit.commit();
    }

    public List l() {
        ArrayList arrayList = new ArrayList();
        String string = f5783a.getString("key_music_collection", null);
        return string == null ? arrayList : (List) new Gson().fromJson(string, new TypeToken<ArrayList<com.hy.syma.model.l>>() { // from class: com.hy.syma.helper.SettingHelper.1
        }.getType());
    }

    public int l0() {
        return f5783a.getInt("KEY_SHOW_GET_FREE", 0);
    }

    public void l1(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_GIFT_SMALL", i7);
        editorEdit.commit();
    }

    public int m() {
        return f5783a.getInt("key_control_mode", 2);
    }

    public String m0() {
        return f5783a.getString("KEY_SoftwareVersion", "");
    }

    public void m1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("key_hand_mode", z7);
        editorEdit.commit();
    }

    public String n() {
        return f5783a.getString("KEY_CREATE_NUM", "");
    }

    public int n0() {
        return f5783a.getInt("KEY_STABILITATION", 0);
    }

    public void n1(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_HardwareVersion", str);
        editorEdit.commit();
    }

    public String o() {
        return f5783a.getString("KEY_CREATE_TIME", "");
    }

    public boolean o0() {
        return f5783a.getBoolean("KEY_TAKE_HD", false);
    }

    public void o1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("key_helper_grids", z7);
        editorEdit.commit();
    }

    public int p0() {
        return f5783a.getInt("KEY_UNIT_INT", 1);
    }

    public void p1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_HELPER_STAR", z7);
        editorEdit.commit();
    }

    public int q() {
        return f5783a.getInt("KEY_DEF_GOHOME_HEIGHT", 30);
    }

    public int q0() {
        return f5783a.getInt("KEY_USER_ID", 0);
    }

    public void q1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_HELPER_X", z7);
        editorEdit.commit();
    }

    public int r() {
        return f5783a.getInt("KEY_DEF_HEIGHT", 30);
    }

    public String r0() {
        return f5783a.getString("KEY_USER_NAME", "");
    }

    public void r1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_HW_ACC", z7);
        editorEdit.commit();
    }

    public int s() {
        return f5783a.getInt("KEY_DEF_RADIUS", 30);
    }

    public String s0() {
        return f5783a.getString("KEY_USER_PWD", "");
    }

    public void s1(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_IMAGE_RATIO", i7);
        editorEdit.commit();
    }

    public boolean t0() {
        return f5783a.getBoolean("KEY_VERSION_BATE", false);
    }

    public void t1(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("KEY_USER_TYPE", str);
        editorEdit.commit();
    }

    public String u() {
        return f5783a.getString("KEY_DEF_LANGUAGE", null);
    }

    public String u0() {
        return f5783a.getString("KEY_VERSION_STR", "N/A");
    }

    public void u1(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("key_language", str);
        editorEdit.commit();
    }

    public int v() {
        return f5783a.getInt("key_detection_mode", 0);
    }

    public boolean v0() {
        return f5783a.getBoolean("KEY_POLICY", false);
    }

    public void v1(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_LAST_GOHOME_HEIGHT", i7);
        editorEdit.commit();
    }

    public String w() {
        return f5783a.getString("KEY_DEVICE_ID", "N/A");
    }

    public boolean w0() {
        return f5783a.getBoolean("KEY_PRIVACY", false);
    }

    public void w1(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_LAST_HEIGHT", i7);
        editorEdit.commit();
    }

    public String x() {
        return f5783a.getString("KEY_DRONE_MODEL", "N/A");
    }

    public boolean x0() {
        return f5783a.getBoolean("KEY_CONNECT_TIPS", true);
    }

    public void x1(String str) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putString("key_last_pic_name", str);
        editorEdit.commit();
    }

    public String y() {
        return f5783a.getString("KEY_DRONE_VERSION", "HS175D");
    }

    public boolean y0() {
        return f5783a.getBoolean("KEY_USER_LOGIN", false);
    }

    public void y1(int i7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putInt("KEY_LAST_RADIUS", i7);
        editorEdit.commit();
    }

    public String z() {
        return f5783a.getString("KEY_DRONE_VERSION_NUM", "");
    }

    public boolean z0() {
        return f5783a.getBoolean("KEY_NOVICE_MODE", true);
    }

    public void z1(boolean z7) {
        SharedPreferences.Editor editorEdit = f5783a.edit();
        editorEdit.putBoolean("KEY_USER_LOGIN", z7);
        editorEdit.commit();
    }
}
