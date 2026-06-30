package zendesk.support.request;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.zendesk.sdk.R$string;
import e5.f;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import zendesk.belvedere.MediaResult;
import zendesk.belvedere.a;
import zendesk.support.IdUtil;

/* JADX INFO: loaded from: classes2.dex */
class UtilsAttachment {
    private static final String ATTACHMENT_SEPARATOR = ", ";
    private static final String ATTACHMENT_TEXT_BODY = "[%s]";
    private static final String PATH_PLACEHOLDER = "%s%s%s";
    private static final AttachmentNameComparator REQUEST_ATTACHMENT_COMPARATOR;
    private static final String REQUEST_BELVEDERE_PATH;
    private static final String SUPPORT_BELVEDERE_BASE_PATH;

    private static class AttachmentNameComparator implements Comparator<StateRequestAttachment> {
        private AttachmentNameComparator() {
        }

        @Override // java.util.Comparator
        public int compare(StateRequestAttachment stateRequestAttachment, StateRequestAttachment stateRequestAttachment2) {
            return stateRequestAttachment.getName().compareTo(stateRequestAttachment2.getName());
        }
    }

    static {
        Locale locale = Locale.US;
        String str = File.separator;
        String str2 = String.format(locale, PATH_PLACEHOLDER, "zendesk", str, "support");
        SUPPORT_BELVEDERE_BASE_PATH = str2;
        REQUEST_BELVEDERE_PATH = String.format(locale, PATH_PLACEHOLDER, str2, str, "request");
        REQUEST_ATTACHMENT_COMPARATOR = new AttachmentNameComparator();
    }

    private UtilsAttachment() {
    }

    static Drawable getAppIcon(Context context, @Nullable ResolveInfo resolveInfo) {
        Drawable drawableLoadIcon = resolveInfo != null ? resolveInfo.loadIcon(context.getPackageManager()) : null;
        return drawableLoadIcon != null ? drawableLoadIcon : ContextCompat.getDrawable(context, R.drawable.sym_def_app_icon);
    }

    static ResolveInfo getAppInfoForFile(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        MediaResult mediaResultD = a.c(context).d("tmp", str);
        if (mediaResultD == null) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(mediaResultD.H());
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        if (e5.a.g(listQueryIntentActivities)) {
            return null;
        }
        return listQueryIntentActivities.get(0);
    }

    static CharSequence getAppName(Context context, @Nullable ResolveInfo resolveInfo) {
        String strLoadLabel = resolveInfo != null ? resolveInfo.loadLabel(context.getPackageManager()) : "";
        return !TextUtils.isEmpty(strLoadLabel) ? strLoadLabel : context.getString(R$string.request_attachment_generic_unknown_app);
    }

    static String getAttachmentSubDir(String str, long j7) {
        return String.format(Locale.US, PATH_PLACEHOLDER, str, File.separator, Long.valueOf(j7));
    }

    static String getCacheDirForRequestId(String str) {
        return String.format(Locale.US, PATH_PLACEHOLDER, REQUEST_BELVEDERE_PATH, File.separator, str);
    }

    static String getContentDescriptionForAttachmentButton(Context context, int i7) {
        StringBuilder sb = new StringBuilder();
        sb.append(context.getString(R$string.request_menu_button_label_add_attachments));
        sb.append(". ");
        if (i7 == 0) {
            sb.append(context.getString(R$string.zs_request_attachment_indicator_no_attachments_selected_accessibility));
        } else if (i7 == 1) {
            sb.append(context.getString(R$string.zs_request_attachment_indicator_one_attachments_selected_accessibility));
        } else {
            sb.append(context.getString(R$string.zs_request_attachment_indicator_n_attachments_selected_accessibility, Integer.valueOf(i7)));
        }
        return sb.toString();
    }

    static MediaResult getLocalFile(a aVar, String str, long j7, String str2) {
        return aVar.d(getAttachmentSubDir(getCacheDirForRequestId(str), j7), str2);
    }

    static String getMessageBodyForAttachments(List<StateRequestAttachment> list) {
        List listC = e5.a.c(list);
        Collections.sort(listC, REQUEST_ATTACHMENT_COMPARATOR);
        StringBuilder sb = new StringBuilder();
        int size = listC.size();
        for (int i7 = 0; i7 < size; i7++) {
            sb.append(((StateRequestAttachment) listC.get(i7)).getName());
            if (i7 < size - 1) {
                sb.append(ATTACHMENT_SEPARATOR);
            }
        }
        return String.format(Locale.US, ATTACHMENT_TEXT_BODY, sb.toString());
    }

    static String getTemporaryRequestCacheDir() {
        return String.format(Locale.US, PATH_PLACEHOLDER, REQUEST_BELVEDERE_PATH, File.separator, IdUtil.newStringId());
    }

    static boolean hasAttachmentBody(StateMessage stateMessage) {
        if (!e5.a.i(stateMessage.getAttachments())) {
            return false;
        }
        return stateMessage.getBody().equals(getMessageBodyForAttachments(stateMessage.getAttachments()));
    }

    static boolean isImageAttachment(StateRequestAttachment stateRequestAttachment) {
        String mimeType = stateRequestAttachment.getMimeType();
        return f.b(mimeType) && mimeType.toLowerCase(Locale.US).startsWith("image");
    }
}
