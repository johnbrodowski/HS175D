package s3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.hy.hs_fly2.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f10534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f10535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f10536c;

    public e(List list, List list2, Context context) {
        this.f10534a = list;
        this.f10535b = list2;
        this.f10536c = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f10534a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i7) {
        return Integer.valueOf(i7);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    public View getView(int i7, View view, ViewGroup viewGroup) {
        f fVar = (f) this.f10534a.get(i7);
        if (fVar == null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(this.f10536c).inflate(R.layout.item_bluetooth_list, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.b_name);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.b_mac);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.b_info);
        textView.setText(fVar.b());
        textView2.setText(fVar.a());
        textView3.setText(fVar.c());
        return viewInflate;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }
}
