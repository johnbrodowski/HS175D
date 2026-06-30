package zendesk.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e5.f;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ZendeskLocaleConverter {
    private static final Map<String, String> forwardLookupMap;

    static {
        HashMap map = new HashMap();
        forwardLookupMap = map;
        map.put("iw", "he");
        map.put("nb", "no");
        map.put("in", "id");
        map.put("ji", "yi");
    }

    @NonNull
    public String toHelpCenterLocaleString(@Nullable Locale locale) {
        if (locale == null || !f.b(locale.getLanguage())) {
            locale = Locale.getDefault();
        }
        String language = forwardLookupMap.get(locale.getLanguage());
        if (!f.b(language)) {
            language = locale.getLanguage();
        }
        StringBuilder sb = new StringBuilder(language);
        if (f.b(locale.getCountry())) {
            sb.append("-");
            sb.append(locale.getCountry());
        }
        return sb.toString().toLowerCase();
    }
}
