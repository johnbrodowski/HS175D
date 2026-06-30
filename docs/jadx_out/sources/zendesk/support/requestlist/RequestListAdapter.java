package zendesk.support.requestlist;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.squareup.picasso.q;
import java.util.ArrayList;
import java.util.List;
import zendesk.support.requestlist.RequestListView;

/* JADX INFO: loaded from: classes2.dex */
class RequestListAdapter extends RecyclerView.Adapter<RequestListViewHolder> {
    private final RequestListView.OnItemClick itemClickListener;
    private final q picasso;
    private final List<RequestListItem> requestListItems = new ArrayList(0);

    RequestListAdapter(RequestListView.OnItemClick onItemClick, q qVar) {
        this.itemClickListener = onItemClick;
        this.picasso = qVar;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.requestListItems.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i7) {
        return this.requestListItems.get(i7).getItemId();
    }

    void swapRequests(List<RequestListItem> list) {
        this.requestListItems.clear();
        this.requestListItems.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RequestListViewHolder requestListViewHolder, int i7) {
        requestListViewHolder.bind(this.requestListItems.get(i7));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RequestListViewHolder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        return RequestListViewHolder.create(viewGroup.getContext(), viewGroup, this.itemClickListener, this.picasso);
    }
}
