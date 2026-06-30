package d5;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class g extends TypeAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final TimeZone f7666a = TimeZone.getTimeZone("UTC");

    private boolean a(String str, int i7, char c8) {
        return i7 < str.length() && str.charAt(i7) == c8;
    }

    private String b(Date date) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(f7666a, Locale.US);
        gregorianCalendar.setTime(date);
        StringBuilder sb = new StringBuilder(21);
        d(sb, gregorianCalendar.get(1), 4);
        sb.append('-');
        d(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append('-');
        d(sb, gregorianCalendar.get(5), 2);
        sb.append('T');
        d(sb, gregorianCalendar.get(11), 2);
        sb.append(':');
        d(sb, gregorianCalendar.get(12), 2);
        sb.append(':');
        d(sb, gregorianCalendar.get(13), 2);
        sb.append('Z');
        return sb.toString();
    }

    private static int c(String str, int i7) {
        while (i7 < str.length()) {
            char cCharAt = str.charAt(i7);
            if (cCharAt < '0' || cCharAt > '9') {
                return i7;
            }
            i7++;
        }
        return str.length();
    }

    private void d(StringBuilder sb, int i7, int i8) {
        String string = Integer.toString(i7);
        for (int length = i8 - string.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(string);
    }

    private Date e(String str, ParsePosition parsePosition) throws ParseException {
        String str2;
        int i7;
        int i8;
        int iF;
        int i9;
        char cCharAt;
        try {
            int index = parsePosition.getIndex();
            int i10 = index + 4;
            int iF2 = f(str, index, i10);
            if (a(str, i10, '-')) {
                i10 = index + 5;
            }
            int i11 = i10 + 2;
            int iF3 = f(str, i10, i11);
            if (a(str, i11, '-')) {
                i11 = i10 + 3;
            }
            int i12 = i11 + 2;
            int iF4 = f(str, i11, i12);
            boolean zA = a(str, i12, 'T');
            if (!zA && str.length() <= i12) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iF2, iF3 - 1, iF4);
                parsePosition.setIndex(i12);
                return gregorianCalendar.getTime();
            }
            if (zA) {
                int i13 = i11 + 5;
                int iF5 = f(str, i11 + 3, i13);
                if (a(str, i13, ':')) {
                    i13 = i11 + 6;
                }
                int i14 = i13 + 2;
                int iF6 = f(str, i13, i14);
                if (a(str, i14, ':')) {
                    i14 = i13 + 3;
                }
                if (str.length() <= i14 || (cCharAt = str.charAt(i14)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
                    iF = 0;
                    i9 = 0;
                    i8 = iF6;
                    i12 = i14;
                    i7 = iF5;
                } else {
                    int i15 = i14 + 2;
                    iF = f(str, i14, i15);
                    if (iF > 59 && iF < 63) {
                        iF = 59;
                    }
                    if (a(str, i15, '.')) {
                        int i16 = i14 + 3;
                        int iC = c(str, i14 + 4);
                        int iMin = Math.min(iC, i14 + 6);
                        int iF7 = f(str, i16, iMin);
                        int i17 = iMin - i16;
                        if (i17 == 1) {
                            iF7 *= 100;
                        } else if (i17 == 2) {
                            iF7 *= 10;
                        }
                        i7 = iF5;
                        i12 = iC;
                        i8 = iF6;
                        i9 = iF7;
                    } else {
                        i7 = iF5;
                        i12 = i15;
                        i9 = 0;
                        i8 = iF6;
                    }
                }
            } else {
                i7 = 0;
                i8 = 0;
                iF = 0;
                i9 = 0;
            }
            if (str.length() <= i12) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 != 'Z') {
                throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt2 + "'");
            }
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(f7666a);
            gregorianCalendar2.setLenient(false);
            gregorianCalendar2.set(1, iF2);
            gregorianCalendar2.set(2, iF3 - 1);
            gregorianCalendar2.set(5, iF4);
            gregorianCalendar2.set(11, i7);
            gregorianCalendar2.set(12, i8);
            gregorianCalendar2.set(13, iF);
            gregorianCalendar2.set(14, i9);
            parsePosition.setIndex(i12 + 1);
            return gregorianCalendar2.getTime();
        } catch (IndexOutOfBoundsException e8) {
            if (str == null) {
                str2 = null;
            } else {
                str2 = '\"' + str + "'";
            }
            String message = e8.getMessage();
            if (message == null || message.isEmpty()) {
                message = "(" + e8.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(e8);
            throw parseException;
        }
    }

    private int f(String str, int i7, int i8) {
        int i9;
        int i10;
        if (i7 < 0 || i8 > str.length() || i7 > i8) {
            throw new NumberFormatException(str);
        }
        if (i7 < i8) {
            i10 = i7 + 1;
            int iDigit = Character.digit(str.charAt(i7), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i7, i8));
            }
            i9 = -iDigit;
        } else {
            i9 = 0;
            i10 = i7;
        }
        while (i10 < i8) {
            int i11 = i10 + 1;
            int iDigit2 = Character.digit(str.charAt(i10), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i7, i8));
            }
            i9 = (i9 * 10) - iDigit2;
            i10 = i11;
        }
        return -i9;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public Date read2(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        String strNextString = jsonReader.nextString();
        try {
            return e(strNextString, new ParsePosition(0));
        } catch (ParseException e8) {
            c5.a.d("ZendeskDateTypeAdapter", String.format(Locale.US, "Failed to parse Date from: %s", strNextString), e8, new Object[0]);
            return null;
        }
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Date date) throws IOException {
        if (date == null) {
            jsonWriter.nullValue();
        } else {
            jsonWriter.value(b(date));
        }
    }
}
