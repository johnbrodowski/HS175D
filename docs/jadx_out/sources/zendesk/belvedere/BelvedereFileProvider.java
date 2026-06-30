package zendesk.belvedere;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.core.content.FileProvider;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class BelvedereFileProvider extends FileProvider {
    private String[] a(String[] strArr) {
        for (String str : strArr) {
            if ("_data".equals(str)) {
                return strArr;
            }
        }
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length + 1);
        strArr2[strArr.length] = "_data";
        return strArr2;
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Cursor cursorQuery = super.query(uri, strArr, str, strArr2, str2);
        if (cursorQuery == null) {
            Log.w("Belvedere", "Not able to apply workaround, super.query(...) returned null");
            return null;
        }
        String[] columnNames = cursorQuery.getColumnNames();
        MatrixCursor matrixCursor = new MatrixCursor(a(columnNames), cursorQuery.getCount());
        cursorQuery.moveToPosition(-1);
        while (cursorQuery.moveToNext()) {
            MatrixCursor.RowBuilder rowBuilderNewRow = matrixCursor.newRow();
            for (int i7 = 0; i7 < columnNames.length; i7++) {
                rowBuilderNewRow.add(cursorQuery.getString(i7));
            }
        }
        cursorQuery.close();
        return matrixCursor;
    }
}
