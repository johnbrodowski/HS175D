package zendesk.support.suas;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class Filters {
    public static final Filter DEFAULT;
    public static final Filter EQUALS;

    private static class DefaultFilter implements Filter {
        private DefaultFilter() {
        }

        @Override // zendesk.support.suas.Filter
        public boolean filter(@NonNull Object obj, @NonNull Object obj2) {
            return true;
        }
    }

    private static class EqualsFilter implements Filter {
        private EqualsFilter() {
        }

        @Override // zendesk.support.suas.Filter
        public boolean filter(@NonNull Object obj, @NonNull Object obj2) {
            return !obj.equals(obj2);
        }
    }

    static {
        DEFAULT = new DefaultFilter();
        EQUALS = new EqualsFilter();
    }

    private Filters() {
    }
}
