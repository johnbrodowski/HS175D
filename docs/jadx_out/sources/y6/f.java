package y6;

import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class f implements e, x6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SimpleDateFormat f13218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SimpleDateFormat f13219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13220c = false;

    public f() {
        e("MMM d yyyy");
        f("MMM d HH:mm");
    }

    private void e(String str) {
        if (str != null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
            this.f13218a = simpleDateFormat;
            simpleDateFormat.setLenient(false);
        }
    }

    private void f(String str) {
        if (str != null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
            this.f13219b = simpleDateFormat;
            simpleDateFormat.setLenient(false);
        }
    }

    private void g(String str) {
        TimeZone timeZone = TimeZone.getDefault();
        if (str != null) {
            timeZone = TimeZone.getTimeZone(str);
        }
        this.f13218a.setTimeZone(timeZone);
        SimpleDateFormat simpleDateFormat = this.f13219b;
        if (simpleDateFormat != null) {
            simpleDateFormat.setTimeZone(timeZone);
        }
    }

    @Override // x6.a
    public void a(x6.d dVar) {
        String strD = dVar.d();
        String strG = dVar.g();
        DateFormatSymbols dateFormatSymbolsA = strG != null ? x6.d.a(strG) : strD != null ? x6.d.i(strD) : x6.d.i("en");
        String strC = dVar.c();
        if (strC == null) {
            this.f13219b = null;
        } else {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(strC, dateFormatSymbolsA);
            this.f13219b = simpleDateFormat;
            simpleDateFormat.setLenient(false);
        }
        String strB = dVar.b();
        if (strB == null) {
            throw new IllegalArgumentException("defaultFormatString cannot be null");
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(strB, dateFormatSymbolsA);
        this.f13218a = simpleDateFormat2;
        simpleDateFormat2.setLenient(false);
        g(dVar.f());
        this.f13220c = dVar.h();
    }

    @Override // y6.e
    public Calendar b(String str) {
        return d(str, Calendar.getInstance());
    }

    public TimeZone c() {
        return this.f13218a.getTimeZone();
    }

    public Calendar d(String str, Calendar calendar) throws ParseException {
        Date date;
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.setTimeZone(c());
        Calendar calendar3 = (Calendar) calendar2.clone();
        calendar3.setTimeZone(c());
        ParsePosition parsePosition = new ParsePosition(0);
        if (this.f13219b != null) {
            if (this.f13220c) {
                calendar2.add(5, 1);
            }
            date = this.f13219b.parse(str, parsePosition);
        } else {
            date = null;
        }
        if (date == null || parsePosition.getIndex() != str.length()) {
            if (this.f13219b != null) {
                parsePosition = new ParsePosition(0);
                String str2 = str + " " + calendar2.get(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.f13219b.toPattern() + " yyyy", this.f13219b.getDateFormatSymbols());
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(this.f13219b.getTimeZone());
                date = simpleDateFormat.parse(str2, parsePosition);
            }
            if (date == null || parsePosition.getIndex() != str.length() + 5) {
                ParsePosition parsePosition2 = new ParsePosition(0);
                Date date2 = this.f13218a.parse(str, parsePosition2);
                if (date2 == null || parsePosition2.getIndex() != str.length()) {
                    throw new ParseException("Timestamp could not be parsed with older or recent DateFormat", parsePosition2.getErrorIndex());
                }
                calendar3.setTime(date2);
            } else {
                calendar3.setTime(date);
            }
        } else {
            calendar3.setTime(date);
            calendar3.set(1, calendar2.get(1));
            if (calendar3.after(calendar2)) {
                calendar3.add(1, -1);
            }
        }
        return calendar3;
    }
}
