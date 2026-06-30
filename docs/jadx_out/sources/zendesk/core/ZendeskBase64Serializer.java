package zendesk.core;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c5.a;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
class ZendeskBase64Serializer implements Serializer {
    private static final String LOG_TAG = "ZendeskBase64Serializer";
    private Serializer jsonSerializer;

    ZendeskBase64Serializer(Serializer serializer) {
        this.jsonSerializer = serializer;
    }

    @Override // zendesk.core.Serializer
    @Nullable
    public <E> E deserialize(@Nullable Object obj, @NonNull Class<E> cls) {
        if (obj instanceof String) {
            return (E) this.jsonSerializer.deserialize(new String(Base64.decode((String) obj, 2)), cls);
        }
        a.k(LOG_TAG, "Data was not of type string. Cannot deserialize. Returning null.", new Object[0]);
        return null;
    }

    @Override // zendesk.core.Serializer
    @Nullable
    public String serialize(@Nullable Object obj) {
        String strSerialize = this.jsonSerializer.serialize(obj);
        if (strSerialize != null) {
            return Base64.encodeToString(strSerialize.getBytes(Charset.defaultCharset()), 2);
        }
        return null;
    }
}
