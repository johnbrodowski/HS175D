package v4;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import com.hy.syma.helper.SettingHelper;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class a extends ContextWrapper {
    public a(Context context) {
        super(context);
    }

    private static Locale a(Context context) {
        return context.getResources().getConfiguration().getLocales().get(0);
    }

    public static boolean b(Context context) {
        return a(context).getLanguage().equals(Locale.CHINA.getLanguage());
    }

    public static ContextWrapper c(Context context) {
        String strQ = SettingHelper.O(context).Q();
        Locale localeA = a(context);
        Configuration configuration = context.getResources().getConfiguration();
        configuration.fontScale = 1.0f;
        if (localeA.getLanguage().equals(strQ)) {
            context.getResources().updateConfiguration(configuration, context.getResources().getDisplayMetrics());
        } else {
            configuration.setLocale(new Locale(strQ));
            context.getResources().updateConfiguration(configuration, context.getResources().getDisplayMetrics());
        }
        return new a(context);
    }
}
