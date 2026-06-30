package e3;

import android.text.TextUtils;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f7758a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7759b = System.getProperty("line.separator");

    public static void a(Object obj) {
        d(5, null, obj);
    }

    public static void b(String str, Object obj) {
        d(5, str, obj);
    }

    private static void c(String str, boolean z7) {
        if (z7) {
            Log.w(str, "╔═══════════════════════════════════════════════════════════════════════════════════════");
        } else {
            Log.w(str, "╚═══════════════════════════════════════════════════════════════════════════════════════");
        }
    }

    private static void d(int i7, String str, Object obj) {
        if (f7758a) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String fileName = stackTrace[4].getFileName();
            String methodName = stackTrace[4].getMethodName();
            int lineNumber = stackTrace[4].getLineNumber();
            if (str == null) {
                str = fileName;
            }
            String str2 = methodName.substring(0, 1).toUpperCase() + methodName.substring(1);
            StringBuilder sb = new StringBuilder();
            sb.append("[ (");
            sb.append(fileName);
            sb.append(":");
            sb.append(lineNumber);
            sb.append(")#");
            sb.append(str2);
            sb.append(" ] ");
            String string = obj == null ? "Log with null Object" : obj.toString();
            if (string != null && i7 != 7) {
                sb.append(string);
            }
            String string2 = sb.toString();
            switch (i7) {
                case 1:
                    Log.v(str, string2);
                    break;
                case 2:
                    Log.d(str, string2);
                    break;
                case 3:
                    Log.i(str, string2);
                    break;
                case 4:
                    Log.w(str, string2);
                    break;
                case 5:
                    Log.e(str, string2);
                    break;
                case 6:
                    Log.wtf(str, string2);
                    break;
                case 7:
                    if (TextUtils.isEmpty(string)) {
                        Log.d(str, "Empty or Null json content");
                    } else {
                        try {
                            String string3 = string.startsWith("{") ? new JSONObject(string).toString(4) : string.startsWith("[") ? new JSONArray(string).toString(4) : null;
                            c(str, true);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(string2);
                            String str3 = f7759b;
                            sb2.append(str3);
                            sb2.append(string3);
                            String[] strArrSplit = sb2.toString().split(str3);
                            StringBuilder sb3 = new StringBuilder();
                            for (String str4 : strArrSplit) {
                                sb3.append("║ ");
                                sb3.append(str4);
                                sb3.append(f7759b);
                            }
                            if (sb3.toString().length() > 3200) {
                                Log.w(str, "jsonContent.length = " + sb3.toString().length());
                                int length = sb3.toString().length() / 3200;
                                int i8 = 0;
                                while (i8 <= length) {
                                    int i9 = i8 + 1;
                                    int i10 = i9 * 3200;
                                    if (i10 >= sb3.toString().length()) {
                                        Log.w(str, sb3.toString().substring(i8 * 3200));
                                    } else {
                                        Log.w(str, sb3.toString().substring(i8 * 3200, i10));
                                    }
                                    i8 = i9;
                                }
                            } else {
                                Log.w(str, sb3.toString());
                            }
                            c(str, false);
                        } catch (JSONException e8) {
                            b(str, e8.getCause().getMessage() + "\n" + string);
                            return;
                        }
                    }
                    break;
            }
        }
    }
}
