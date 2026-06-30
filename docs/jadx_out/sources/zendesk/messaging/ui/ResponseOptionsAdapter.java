package zendesk.messaging.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import h.c;
import java.util.List;
import zendesk.messaging.MessagingItem;
import zendesk.messaging.R$layout;

/* JADX INFO: loaded from: classes2.dex */
class ResponseOptionsAdapter extends ListAdapter<MessagingItem.Option, RecyclerView.ViewHolder> {
    private boolean canSelectOption;
    private ResponseOptionHandler responseOptionHandler;

    private static class ResponseOptionsDiffCallback extends DiffUtil.ItemCallback<MessagingItem.Option> {
        private ResponseOptionsDiffCallback() {
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public /* bridge */ /* synthetic */ boolean areContentsTheSame(@NonNull MessagingItem.Option option, @NonNull MessagingItem.Option option2) {
            c.a(option);
            c.a(option2);
            return areContentsTheSame2((MessagingItem.Option) null, (MessagingItem.Option) null);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public /* bridge */ /* synthetic */ boolean areItemsTheSame(@NonNull MessagingItem.Option option, @NonNull MessagingItem.Option option2) {
            c.a(option);
            c.a(option2);
            return areItemsTheSame2((MessagingItem.Option) null, (MessagingItem.Option) null);
        }

        /* JADX INFO: renamed from: areContentsTheSame, reason: avoid collision after fix types in other method */
        public boolean areContentsTheSame2(@NonNull MessagingItem.Option option, @NonNull MessagingItem.Option option2) {
            throw null;
        }

        /* JADX INFO: renamed from: areItemsTheSame, reason: avoid collision after fix types in other method */
        public boolean areItemsTheSame2(@NonNull MessagingItem.Option option, @NonNull MessagingItem.Option option2) {
            throw null;
        }
    }

    ResponseOptionsAdapter() {
        super(new ResponseOptionsDiffCallback());
        this.canSelectOption = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i7) {
        c.a(getItem(i7));
        return R$layout.zui_response_options_selected_option;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i7) {
        c.a(getItem(i7));
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i7) {
        return new RecyclerView.ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(i7, viewGroup, false)) { // from class: zendesk.messaging.ui.ResponseOptionsAdapter.1
        };
    }

    void setResponseOptionHandler(ResponseOptionHandler responseOptionHandler) {
        this.responseOptionHandler = responseOptionHandler;
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    public void submitList(@Nullable List<MessagingItem.Option> list) {
        super.submitList(list);
        this.canSelectOption = true;
    }
}
