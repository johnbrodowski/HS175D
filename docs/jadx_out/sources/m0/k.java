package m0;

import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class k extends a {
    public k(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // m0.b
    public Class a() {
        return InputStream.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // m0.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void c(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // m0.a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public InputStream e(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }
}
