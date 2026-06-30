package q4;

import com.hy.syma.model.GalleryInfo;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class a implements Comparator {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(GalleryInfo galleryInfo, GalleryInfo galleryInfo2) {
        return galleryInfo.B() < galleryInfo2.B() ? 1 : -1;
    }
}
