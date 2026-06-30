package v3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f12468b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SQLiteDatabase f12469a;

    public a(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i7) {
        super(context, str, cursorFactory, i7);
    }

    public static a c(Context context) {
        if (f12468b == null) {
            f12468b = new a(context, "flyInfo.db", null, 4);
        }
        return f12468b;
    }

    public void a() {
        synchronized (a.class) {
            try {
                a aVar = f12468b;
                if (aVar != null) {
                    SQLiteDatabase writableDatabase = aVar.getWritableDatabase();
                    writableDatabase.delete("fly_table", null, null);
                    writableDatabase.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(String[] strArr) {
        synchronized (a.class) {
            try {
                a aVar = f12468b;
                if (aVar != null) {
                    SQLiteDatabase writableDatabase = aVar.getWritableDatabase();
                    String str = "id=?";
                    for (int i7 = 1; i7 < strArr.length; i7++) {
                        str = str + " or id=?";
                    }
                    Log.i("FlyDBHelper", "deleteData whereClause:" + str);
                    writableDatabase.delete("fly_table", str, strArr);
                    writableDatabase.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(b bVar, String str, float f7, float f8, float f9, int i7, int i8, int i9) {
        synchronized (a.class) {
            try {
                a aVar = f12468b;
                if (aVar != null) {
                    SQLiteDatabase writableDatabase = aVar.getWritableDatabase();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("f_date", bVar.b());
                    contentValues.put("f_start_time", bVar.i());
                    contentValues.put("f_location", bVar.f());
                    contentValues.put("f_time", str);
                    contentValues.put("f_distance", Float.valueOf(f7));
                    contentValues.put("f_altitude", Float.valueOf(f8));
                    contentValues.put("f_speed", Float.valueOf(f9));
                    contentValues.put("f_photo", Integer.valueOf(i7));
                    contentValues.put("f_video", Integer.valueOf(i8));
                    contentValues.put("f_app_id", Integer.valueOf(i9));
                    contentValues.put("f_gpx", bVar.d());
                    writableDatabase.insert("fly_table", null, contentValues);
                    writableDatabase.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List e() {
        Log.i("FlyDBHelper", "create DB sql queryData:");
        try {
            synchronized (a.class) {
                try {
                    if (f12468b == null) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    SQLiteDatabase readableDatabase = f12468b.getReadableDatabase();
                    Cursor cursorQuery = readableDatabase.query("fly_table", new String[]{"id", "f_network_id", "f_app_id", "f_gpx", "f_date", "f_start_time", "f_location", "f_time", "f_distance", "f_altitude", "f_speed", "f_photo", "f_video"}, null, null, null, null, null);
                    while (cursorQuery.moveToNext()) {
                        b bVar = new b();
                        bVar.q(cursorQuery.getInt(cursorQuery.getColumnIndex("id")));
                        bVar.s(cursorQuery.getInt(cursorQuery.getColumnIndex("f_network_id")));
                        bVar.m(cursorQuery.getInt(cursorQuery.getColumnIndex("f_app_id")));
                        bVar.p(cursorQuery.getString(cursorQuery.getColumnIndex("f_gpx")));
                        bVar.n(cursorQuery.getString(cursorQuery.getColumnIndex("f_date")));
                        bVar.v(cursorQuery.getString(cursorQuery.getColumnIndex("f_start_time")));
                        bVar.r(cursorQuery.getString(cursorQuery.getColumnIndex("f_location")));
                        bVar.w(cursorQuery.getString(cursorQuery.getColumnIndex("f_time")));
                        bVar.o(cursorQuery.getFloat(cursorQuery.getColumnIndex("f_distance")));
                        bVar.l(cursorQuery.getFloat(cursorQuery.getColumnIndex("f_altitude")));
                        bVar.u(cursorQuery.getFloat(cursorQuery.getColumnIndex("f_speed")));
                        bVar.t(cursorQuery.getInt(cursorQuery.getColumnIndex("f_photo")));
                        bVar.x(cursorQuery.getInt(cursorQuery.getColumnIndex("f_video")));
                        Log.i("FlyDBHelper", bVar.toString());
                        arrayList.add(bVar);
                    }
                    readableDatabase.close();
                    return arrayList;
                } finally {
                }
            }
        } catch (Exception e8) {
            Log.e("FlyDBHelper", "create DB sql queryData:" + e8.toString());
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.f12469a = sQLiteDatabase;
        Log.i("FlyDBHelper", "create DB sql:create table fly_table(id integer primary key autoincrement,f_network_id int,f_date data,f_app_id int,f_gpx varchar(256),f_start_time data,f_location varchar(30),f_time time,f_distance real,f_altitude real,f_speed real,f_photo int,f_video int)");
        sQLiteDatabase.execSQL("create table fly_table(id integer primary key autoincrement,f_network_id int,f_date data,f_app_id int,f_gpx varchar(256),f_start_time data,f_location varchar(30),f_time time,f_distance real,f_altitude real,f_speed real,f_photo int,f_video int)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i7, int i8) {
        Log.i("FlyDBHelper", "create DB sql:" + i7 + " " + i8 + " ");
        if (i8 > i7) {
            if (i7 != 1) {
                if (i7 == 2) {
                    sQLiteDatabase.execSQL("alter table fly_table add column f_start_time data");
                    return;
                } else {
                    if (i7 != 3) {
                        return;
                    }
                    sQLiteDatabase.execSQL("alter table fly_table add column f_app_id int");
                    return;
                }
            }
            Log.d("FlyDBHelper", "create DB sql queryData:beginTransaction");
            sQLiteDatabase.execSQL("alter table fly_table rename to fly_table_4");
            sQLiteDatabase.execSQL("create table fly_table(id integer primary key autoincrement,f_network_id int,f_gpx varchar(256),f_app_id int,f_date data,f_start_time data,f_location varchar(30),f_time time,f_distance real,f_altitude real,f_speed real,f_photo int,f_video int)");
            sQLiteDatabase.execSQL("insert into fly_table(id   ,f_date ,f_location  ,f_time ,f_distance  ,f_altitude  ,f_speed  ,f_photo  ,f_video) select id   ,f_date ,f_location  ,f_time ,f_distance  ,f_altitude  ,f_speed  ,f_photo  ,f_video from fly_table_4");
            sQLiteDatabase.execSQL("drop table fly_table_4");
            Log.w("FlyDBHelper", "create DB sql queryData:endTransaction");
        }
    }
}
