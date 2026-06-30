package t4;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.hy.syma.model.GalleryInfo;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f10960a = false;

    public static String a(t3.c cVar, int i7, int i8) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("region", i7);
            jSONObject2.put("channel", i8);
            jSONObject.put("CMD", cVar.ordinal());
            jSONObject.put("PARAM", jSONObject2);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        if (f10960a) {
            Log.d("JsonObjectIUtil", "createParamJson :" + jSONObject.toString() + jSONObject.toString().length());
        }
        return jSONObject.toString();
    }

    public static String b(t3.c cVar, int i7) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("CMD", cVar.ordinal());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("control", i7);
            jSONObject.put("PARAM", jSONObject2);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        if (f10960a) {
            Log.d("JsonObjectIUtil", "creatJson :" + jSONObject.toString() + jSONObject.toString().length());
        }
        return jSONObject.toString();
    }

    public static String c(t3.c cVar, int i7, int i8, int i9, int i10, int i11, int i12) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("YEAR", i7);
            jSONObject2.put("MONTH", i8);
            jSONObject2.put("DAY", i9);
            jSONObject2.put("HOUR", i10);
            jSONObject2.put("MINUTE", i11);
            jSONObject2.put("SECOND", i12);
            jSONObject.put("CMD", cVar.ordinal());
            jSONObject.put("PARAM", jSONObject2);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        if (f10960a) {
            Log.d("JsonObjectIUtil", "createParamJson :" + jSONObject.toString() + jSONObject.toString().length());
        }
        return jSONObject.toString();
    }

    public static String d(t3.c cVar, int i7) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("camera", i7);
            jSONObject.put("CMD", cVar.ordinal());
            jSONObject.put("PARAM", jSONObject2);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        if (f10960a) {
            Log.d("JsonObjectIUtil", "createParamJson :" + jSONObject.toString() + jSONObject.toString().length());
        }
        return jSONObject.toString();
    }

    public static String e(t3.c cVar, int i7) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("CMD", cVar.ordinal());
            jSONObject.put("PARAM", i7);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        if (f10960a) {
            Log.d("JsonObjectIUtil", "creatJson :" + jSONObject.toString() + jSONObject.toString().length());
        }
        return jSONObject.toString();
    }

    public static String f(t3.c cVar, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("CMD", cVar.ordinal());
            jSONObject.put("PARAM", str);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        if (f10960a) {
            Log.d("JsonObjectIUtil", "createJson :" + jSONObject.toString() + jSONObject.toString().length());
        }
        return jSONObject.toString();
    }

    public static String g(t3.c cVar, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("CMD", cVar.ordinal());
            jSONObject.put("PARAM", jSONArray);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        if (f10960a) {
            Log.d("JsonObjectIUtil", "createJson :" + jSONObject.toString() + jSONObject.toString().length());
        }
        return jSONObject.toString();
    }

    public static String h(t3.c cVar, int i7, ArrayList arrayList) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("CMD", cVar.ordinal());
            JSONArray jSONArray = new JSONArray();
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                jSONArray.put(((GalleryInfo) arrayList.get(i8)).C());
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", i7);
            jSONObject2.put("flist", jSONArray);
            jSONObject.put("PARAM", jSONObject2);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        if (f10960a) {
            Log.d("JsonObjectIUtil", "creatJson :" + jSONObject.toString() + jSONObject.toString().length());
        }
        return jSONObject.toString();
    }

    public static String i(int i7, String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("operation", i7);
            jSONObject2.put("format", str);
            jSONObject.put("CMD", t3.c.CMD_STREAM_FORMAT.ordinal());
            jSONObject.put("PARAM", jSONObject2);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        if (f10960a) {
            Log.d("JsonObjectIUtil", "createParamJson :" + jSONObject.toString() + jSONObject.toString().length());
        }
        return jSONObject.toString();
    }

    public static String j(t3.c cVar, int i7, int i8) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("PALM_X", i7);
            jSONObject2.put("PALM_Y", i8);
            jSONObject.put("CMD", cVar.ordinal());
            jSONObject.put("PARAM", jSONObject2);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        if (f10960a) {
            Log.d("JsonObjectIUtil", "createParamJson :" + jSONObject.toString() + jSONObject.toString().length());
        }
        return jSONObject.toString();
    }

    public static String k(t3.c cVar, String str, int i7) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(str, i7);
            jSONObject.put("CMD", cVar.ordinal());
            jSONObject.put("PARAM", jSONObject2);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        if (f10960a) {
            Log.d("JsonObjectIUtil", "createParamJson :" + jSONObject.toString() + jSONObject.toString().length());
        }
        return jSONObject.toString();
    }

    public static String l(t3.c cVar, int i7, String str, int i8) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("camera", i7);
            jSONObject2.put("reso", str);
            jSONObject2.put("fps", i8);
            jSONObject.put("CMD", cVar.ordinal());
            jSONObject.put("PARAM", jSONObject2);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        if (f10960a) {
            Log.d("JsonObjectIUtil", "createParamJson :" + jSONObject.toString() + jSONObject.toString().length());
        }
        return jSONObject.toString();
    }

    public static String m(int i7, int i8, int i9) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("CMD", t3.c.FOLLOW_MODEL.ordinal());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(ExifInterface.LONGITUDE_WEST, i8);
            jSONObject2.put("H", i9);
            jSONObject2.put("Type", i7);
            jSONObject.put("PARAM", jSONObject2);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        if (f10960a) {
            Log.d("JsonObjectIUtil", "createJson :" + jSONObject.toString() + jSONObject.toString().length());
        }
        return jSONObject.toString();
    }

    public static String n(t3.c cVar, int i7, int i8, int i9) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("CMD", cVar.ordinal());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", i7);
            jSONObject2.put("height", i8);
            jSONObject2.put("fps", i9);
            jSONObject.put("PARAM", jSONObject2);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        if (f10960a) {
            Log.d("JsonObjectIUtil", "createJson :" + jSONObject.toString() + jSONObject.toString().length());
        }
        return jSONObject.toString();
    }
}
