package zendesk.support.request;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.google.android.material.R$id;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.a;
import com.zendesk.sdk.R$layout;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class RetryDialog extends a {
    private BottomSheetBehavior<FrameLayout> bottomSheetBehavior;
    private Listener listener;
    private final List<StateMessage> message;

    interface Listener {
        void onDeleteMessage(List<StateMessage> list);

        void onRetryMessage(List<StateMessage> list);
    }

    RetryDialog(@NonNull Context context, List<StateMessage> list) {
        super(context);
        this.message = list;
        init();
    }

    private void init() {
        setContentView(R$layout.zs_request_dialog_retry);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        this.bottomSheetBehavior = initBottomSheet();
        initListener();
    }

    private BottomSheetBehavior<FrameLayout> initBottomSheet() {
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.design_bottom_sheet);
        if (frameLayout == null) {
            return null;
        }
        try {
            return BottomSheetBehavior.y(frameLayout);
        } catch (Exception unused) {
            return null;
        }
    }

    private void initListener() {
        View viewFindViewById = findViewById(com.zendesk.sdk.R$id.request_dialog_retry_delete);
        View viewFindViewById2 = findViewById(com.zendesk.sdk.R$id.request_dialog_retry_retry);
        if (viewFindViewById2 == null || viewFindViewById == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: zendesk.support.request.RetryDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (RetryDialog.this.listener != null) {
                    RetryDialog.this.listener.onDeleteMessage(RetryDialog.this.message);
                }
                RetryDialog.this.dismiss();
            }
        });
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: zendesk.support.request.RetryDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (RetryDialog.this.listener != null) {
                    RetryDialog.this.listener.onRetryMessage(RetryDialog.this.message);
                }
                RetryDialog.this.dismiss();
            }
        });
    }

    @Override // com.google.android.material.bottomsheet.a, android.app.Dialog
    protected void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.U(3);
        }
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }
}
