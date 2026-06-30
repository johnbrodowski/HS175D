package com.hy.syma.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.hy.hs_fly2.R;
import com.hy.syma.helper.SettingHelper;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ActionVideoActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String[] f3397a = {"https://youtu.be/EHEwWfvrR5Y", "https://youtu.be/srpvvwH9NhM"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f3398b = {"https://youtu.be/A1LOABRXKOw", "https://youtu.be/tluIua8iMqE"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String[] f3399c = {"https://www.youtube.com/embed/Lmxzn-gdNgo?si=ONx71972f4BAim5b?&rel=0", "https://www.youtube.com/embed/jOWuWQ2G4Wc?si=C4bshH_Fd4moyyny?&rel=0"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Locale f3400d;

    private void Z(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addFlags(268435456);
        startActivity(intent);
    }

    private void a0(String[] strArr) {
        Z((getResources().getConfiguration().locale.equals(Locale.GERMAN) || getResources().getConfiguration().locale.equals(Locale.GERMANY)) ? strArr[0] : strArr[1]);
    }

    private void b0(String[] strArr) {
        Z((this.f3400d.equals(Locale.JAPANESE) || this.f3400d.equals(Locale.JAPAN)) ? strArr[0] : strArr[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(View view) {
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(View view) {
        b0(this.f3397a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(View view) {
        b0(this.f3398b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(View view) {
        a0(this.f3399c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0(View view) {
        Z("https://www.youtube.com/embed/oYV29Qlbg6s?si=udqiGYeuOFgv-Se4?&rel=0");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_action_vido);
        this.f3400d = Locale.forLanguageTag(SettingHelper.O(this).Q());
        findViewById(R.id.back_img).setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5053a.c0(view);
            }
        });
        findViewById(R.id.hs175_tv).setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5069a.d0(view);
            }
        });
        findViewById(R.id.hs175d_tv).setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5085a.e0(view);
            }
        });
        findViewById(R.id.hs460_tv).setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5101a.f0(view);
            }
        });
        findViewById(R.id.hs175g_tv).setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5117a.g0(view);
            }
        });
    }
}
