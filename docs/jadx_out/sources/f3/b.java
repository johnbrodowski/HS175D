package f3;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class b extends RecyclerView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private GridLayoutManager f8137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RecyclerView f8138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8139c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8140d = 0;

    public b(RecyclerView recyclerView, GridLayoutManager gridLayoutManager) {
        this.f8138b = recyclerView;
        this.f8137a = gridLayoutManager;
    }

    public void a(int i7) {
        if (i7 < 0) {
            return;
        }
        int iFindFirstVisibleItemPosition = this.f8137a.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.f8137a.findLastVisibleItemPosition();
        if (i7 <= iFindFirstVisibleItemPosition) {
            this.f8138b.scrollToPosition(i7);
        } else if (i7 <= iFindLastVisibleItemPosition) {
            this.f8138b.scrollBy(0, this.f8138b.getChildAt(i7 - iFindFirstVisibleItemPosition).getTop());
        } else {
            this.f8138b.scrollToPosition(i7);
            this.f8139c = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i7) {
        super.onScrollStateChanged(recyclerView, i7);
        if (this.f8139c && i7 == 0) {
            this.f8139c = false;
            int iFindFirstVisibleItemPosition = this.f8140d - this.f8137a.findFirstVisibleItemPosition();
            if (iFindFirstVisibleItemPosition < 0 || iFindFirstVisibleItemPosition >= recyclerView.getChildCount()) {
                return;
            }
            recyclerView.smoothScrollBy(0, recyclerView.getChildAt(iFindFirstVisibleItemPosition).getTop());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i7, int i8) {
        super.onScrolled(recyclerView, i7, i8);
        if (this.f8139c) {
            this.f8139c = false;
            int iFindFirstVisibleItemPosition = this.f8140d - this.f8137a.findFirstVisibleItemPosition();
            if (iFindFirstVisibleItemPosition < 0 || iFindFirstVisibleItemPosition >= recyclerView.getChildCount()) {
                return;
            }
            recyclerView.scrollBy(0, recyclerView.getChildAt(iFindFirstVisibleItemPosition).getTop());
        }
    }
}
