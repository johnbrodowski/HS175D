package zendesk.belvedere;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
abstract class v {

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.bottomsheet.a f13510a;

        a(com.google.android.material.bottomsheet.a aVar) {
            this.f13510a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13510a.cancel();
        }
    }

    static class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View.OnClickListener f13511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f13512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.bottomsheet.a f13513c;

        b(View.OnClickListener onClickListener, View view, com.google.android.material.bottomsheet.a aVar) {
            this.f13511a = onClickListener;
            this.f13512b = view;
            this.f13513c = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f13511a.onClick(this.f13512b);
            this.f13513c.cancel();
        }
    }

    static class c implements DialogInterface.OnCancelListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Handler f13514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f13515b;

        c(Handler handler, Runnable runnable) {
            this.f13514a = handler;
            this.f13515b = runnable;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            this.f13514a.removeCallbacks(this.f13515b);
        }
    }

    static class d implements DialogInterface.OnDismissListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Handler f13516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f13517b;

        d(Handler handler, Runnable runnable) {
            this.f13516a = handler;
            this.f13517b = runnable;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            this.f13516a.removeCallbacks(this.f13517b);
        }
    }

    private static class e implements a5.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f13518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f13519b;

        e(int i7, int i8) {
            this.f13518a = i7;
            this.f13519b = i8;
        }

        @Override // a5.e
        public String key() {
            return String.format(Locale.US, "rounded-%s-%s", Integer.valueOf(this.f13518a), Integer.valueOf(this.f13519b));
        }

        @Override // a5.e
        public Bitmap transform(Bitmap bitmap) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            int i7 = this.f13519b;
            RectF rectF = new RectF(i7, i7, bitmap.getWidth() - this.f13519b, bitmap.getHeight() - this.f13519b);
            int i8 = this.f13518a;
            canvas.drawRoundRect(rectF, i8, i8, paint);
            if (bitmap != bitmapCreateBitmap) {
                bitmap.recycle();
            }
            return bitmapCreateBitmap;
        }
    }

    static int a(Context context, int i7) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i7, typedValue, true)) {
            return ViewCompat.MEASURED_STATE_MASK;
        }
        int i8 = typedValue.resourceId;
        return i8 == 0 ? typedValue.data : ContextCompat.getColor(context, i8);
    }

    static void b(ImageView imageView, int i7) {
        if (imageView == null || imageView.getDrawable() == null) {
            return;
        }
        DrawableCompat.setTint(DrawableCompat.wrap(imageView.getDrawable()).mutate(), i7);
        imageView.invalidate();
    }

    static boolean c(String str, Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(str, 128).enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    static void d(WeakReference weakReference) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", ((Activity) weakReference.get()).getPackageName(), null));
        ((Activity) weakReference.get()).startActivity(intent);
    }

    static a5.e e(Context context, int i7) {
        return new e(context.getResources().getDimensionPixelOffset(i7), 0);
    }

    static void f(View view, String str, long j7, CharSequence charSequence, View.OnClickListener onClickListener) {
        com.google.android.material.bottomsheet.a aVar = new com.google.android.material.bottomsheet.a(view.getContext());
        Handler handler = new Handler();
        a aVar2 = new a(aVar);
        aVar.setContentView(zendesk.belvedere.ui.R$layout.belvedere_bottom_sheet);
        TextView textView = (TextView) aVar.findViewById(zendesk.belvedere.ui.R$id.belvedere_bottom_sheet_message_text);
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = (TextView) aVar.findViewById(zendesk.belvedere.ui.R$id.belvedere_bottom_sheet_actions_text);
        if (textView2 != null) {
            textView2.setText(charSequence);
            textView2.setOnClickListener(new b(onClickListener, view, aVar));
        }
        aVar.setCancelable(true);
        aVar.setOnCancelListener(new c(handler, aVar2));
        aVar.setOnDismissListener(new d(handler, aVar2));
        aVar.show();
        handler.postDelayed(aVar2, j7);
    }

    static void g(View view, boolean z7) {
        view.findViewById(zendesk.belvedere.ui.R$id.image_stream_toolbar).setVisibility(z7 ? 0 : 8);
        View viewFindViewById = view.findViewById(zendesk.belvedere.ui.R$id.image_stream_toolbar_container);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(z7 ? 0 : 8);
        }
    }
}
