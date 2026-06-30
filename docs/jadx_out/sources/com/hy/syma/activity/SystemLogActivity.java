package com.hy.syma.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hy.hs_fly2.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SystemLogActivity extends BaseActivity implements i4.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RecyclerView f4676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o3.k f4677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f4678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f4679d;

    private void W(View view) {
        this.f4676a = (RecyclerView) view.findViewById(R.id.recyclerView);
        View viewFindViewById = view.findViewById(R.id.back_img);
        this.f4679d = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ib
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5113a.Z(view2);
            }
        });
    }

    private void Y() {
        this.f4676a.setLayoutManager(new LinearLayoutManager(this));
        this.f4676a.setHasFixedSize(true);
        this.f4676a.setNestedScrollingEnabled(false);
        this.f4676a.setAdapter(this.f4677b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a0(File file, File file2) {
        return file.lastModified() - file2.lastModified() > 0 ? -1 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] */
    public void Z(View view) {
        if (view.getId() != R.id.back_img) {
            return;
        }
        onBackPressed();
    }

    public List X(String str) {
        File[] fileArrListFiles = new File(str).listFiles();
        ArrayList arrayList = new ArrayList();
        if (fileArrListFiles != null) {
            arrayList.addAll(Arrays.asList(fileArrListFiles));
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.hy.syma.activity.jb
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SystemLogActivity.a0((File) obj, (File) obj2);
            }
        });
        return arrayList;
    }

    @Override // i4.f
    public void a(View view, int i7) {
        if (((File) this.f4678c.get(i7)).length() >= 5242880) {
            t4.l.a(this, (File) this.f4678c.get(i7), "share");
            return;
        }
        Intent intent = new Intent(this, (Class<?>) ShowLogActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("file_path", ((File) this.f4678c.get(i7)).getAbsolutePath());
        intent.putExtras(bundle);
        startActivity(intent);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_file);
        W(getWindow().getDecorView());
        t4.f fVarP = t4.f.p(this);
        String stringExtra = getIntent().getStringExtra("file_path");
        if (stringExtra == null || stringExtra.isEmpty()) {
            this.f4678c = X(fVarP.m());
        } else {
            this.f4678c = X(stringExtra);
        }
        o3.k kVar = new o3.k(this.f4678c, this);
        this.f4677b = kVar;
        kVar.d(this);
        Y();
    }
}
