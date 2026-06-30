package zendesk.support.requestlist;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.transition.Fade;
import androidx.transition.Scene;
import androidx.transition.TransitionManager;
import c5.a;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.squareup.picasso.q;
import com.zendesk.sdk.R$attr;
import com.zendesk.sdk.R$color;
import com.zendesk.sdk.R$id;
import com.zendesk.sdk.R$layout;
import com.zendesk.sdk.R$string;
import e5.f;
import java.util.List;
import zendesk.support.UiUtils;
import zendesk.support.request.RequestConfiguration;
import zendesk.support.request.ViewAlmostRealProgressBar;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class RequestListView extends FrameLayout {
    private static final String IS_SHOWING_SNACKBAR_KEY = "is_showing_snackbar";
    private static final String REQUEST_LIST_VIEW_SUPERSTATE_KEY = "request_list_view_superstate";
    private final AppCompatActivity activity;
    private final RequestListAdapter adapter;
    private final RequestListConfiguration config;
    private final FloatingActionButton createTicketFab;
    private final Scene emptyScene;
    private final Fade fade;
    private boolean isLoading;
    private boolean isStopped;
    private OnItemClick itemClickListener;
    private final Scene listScene;
    private final View listSceneView;
    private final View logoImage;
    private final View logoImageEmpty;
    private final ViewAlmostRealProgressBar progressBar;
    private final RecyclerView recyclerView;
    private View.OnClickListener retryClickListener;
    private final ViewGroup rootLayout;
    private final ViewGroup sceneRoot;
    private SceneState sceneState;

    @Nullable
    @VisibleForTesting
    Snackbar snackbar;
    private final View startConversationButton;
    private final SwipeRefreshLayout swipeRefreshLayout;
    private final SwipeRefreshLayout swipeRefreshLayoutEmpty;
    private final Toolbar toolbar;

    interface OnItemClick {
        void onClick(RequestListItem requestListItem);
    }

    private enum SceneState {
        LIST,
        EMPTY,
        NONE
    }

    public RequestListView(@NonNull AppCompatActivity appCompatActivity, @NonNull RequestListConfiguration requestListConfiguration, @NonNull q qVar) {
        super(appCompatActivity);
        this.sceneState = SceneState.NONE;
        this.itemClickListener = null;
        this.retryClickListener = null;
        this.isLoading = false;
        this.isStopped = true;
        this.fade = new Fade();
        this.activity = appCompatActivity;
        this.config = requestListConfiguration;
        setId(R$id.request_list_view);
        View.inflate(appCompatActivity, R$layout.zs_activity_request_list, this);
        ViewGroup viewGroup = (ViewGroup) findViewById(R$id.request_list_scene_root);
        this.sceneRoot = viewGroup;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(appCompatActivity);
        View viewInflate = layoutInflaterFrom.inflate(R$layout.zs_activity_request_list_scene_data, viewGroup, false);
        this.listSceneView = viewInflate;
        View viewInflate2 = layoutInflaterFrom.inflate(R$layout.zs_activity_request_list_scene_empty, viewGroup, false);
        this.listScene = new Scene(viewGroup, viewInflate);
        this.emptyScene = new Scene(viewGroup, viewInflate2);
        this.progressBar = (ViewAlmostRealProgressBar) findViewById(R$id.request_list_progressBar);
        this.toolbar = (Toolbar) findViewById(R$id.request_list_toolbar);
        this.rootLayout = (ViewGroup) findViewById(R$id.request_list_coordinator_layout);
        FloatingActionButton floatingActionButton = (FloatingActionButton) findViewById(R$id.request_list_create_new_ticket_fab);
        this.createTicketFab = floatingActionButton;
        this.logoImage = viewInflate.findViewById(R$id.request_list_zendesk_logo);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.request_list_recycler);
        this.recyclerView = recyclerView;
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) viewInflate.findViewById(R$id.request_list_swipe_refresh_layout);
        this.swipeRefreshLayout = swipeRefreshLayout;
        this.startConversationButton = viewInflate2.findViewById(R$id.request_list_empty_start_conversation);
        SwipeRefreshLayout swipeRefreshLayout2 = (SwipeRefreshLayout) viewInflate2.findViewById(R$id.request_list_swipe_refresh_layout_empty);
        this.swipeRefreshLayoutEmpty = swipeRefreshLayout2;
        this.logoImageEmpty = viewInflate2.findViewById(R$id.request_list_zendesk_logo_empty);
        RequestListAdapter requestListAdapter = new RequestListAdapter(new OnItemClick() { // from class: zendesk.support.requestlist.RequestListView.1
            @Override // zendesk.support.requestlist.RequestListView.OnItemClick
            public void onClick(RequestListItem requestListItem) {
                if (RequestListView.this.itemClickListener != null) {
                    RequestListView.this.itemClickListener.onClick(requestListItem);
                }
            }
        }, qVar);
        this.adapter = requestListAdapter;
        recyclerView.setAdapter(requestListAdapter);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(appCompatActivity, 1, false));
        recyclerView.addItemDecoration(new DividerItemDecoration(appCompatActivity, 1));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        floatingActionButton.l();
        View viewFindViewById = findViewById(R$id.request_list_compat_shadow);
        ((ViewGroup) viewFindViewById.getParent()).removeView(viewFindViewById);
        int iThemeAttributeToColor = UiUtils.themeAttributeToColor(R$attr.colorAccent, getContext(), R$color.zs_color_black);
        swipeRefreshLayout.setColorSchemeColors(iThemeAttributeToColor);
        swipeRefreshLayout2.setColorSchemeColors(iThemeAttributeToColor);
    }

    private void dismissSnackbar() {
        Snackbar snackbar = this.snackbar;
        if (snackbar != null) {
            snackbar.v();
        }
        this.snackbar = null;
    }

    private boolean isShowingSnackBar() {
        Snackbar snackbar = this.snackbar;
        return snackbar != null && snackbar.I();
    }

    public void announceAccessibility(@StringRes int i7) {
        announceForAccessibility(getResources().getString(i7));
    }

    public void finish(@Nullable String str) {
        if (f.b(str)) {
            a.b("RequestListActivity", str, new Object[0]);
        }
        finish();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            boolean z7 = bundle.getBoolean(IS_SHOWING_SNACKBAR_KEY);
            parcelable = bundle.getParcelable(REQUEST_LIST_VIEW_SUPERSTATE_KEY);
            if (z7) {
                showErrorMessage();
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(REQUEST_LIST_VIEW_SUPERSTATE_KEY, super.onSaveInstanceState());
        bundle.putBoolean(IS_SHOWING_SNACKBAR_KEY, isShowingSnackBar());
        return bundle;
    }

    public void onStart() {
        this.isStopped = false;
    }

    public void onStop() {
        this.isStopped = true;
        dismissSnackbar();
    }

    public void setBackClickListener(View.OnClickListener onClickListener) {
        this.toolbar.setNavigationOnClickListener(onClickListener);
    }

    public void setCreateRequestListener(View.OnClickListener onClickListener) {
        this.createTicketFab.setOnClickListener(onClickListener);
        this.startConversationButton.setOnClickListener(onClickListener);
    }

    public void setItemClickListener(OnItemClick onItemClick) {
        this.itemClickListener = onItemClick;
    }

    public void setLoading(boolean z7) {
        dismissSnackbar();
        if (this.isLoading != z7) {
            if (z7) {
                if (!this.swipeRefreshLayout.isRefreshing() && !this.swipeRefreshLayoutEmpty.isRefreshing()) {
                    announceAccessibility(R$string.zs_request_list_content_loading_accessibility);
                    this.progressBar.start(ViewAlmostRealProgressBar.DONT_STOP_MOVING);
                }
            } else if (this.swipeRefreshLayout.isRefreshing() || this.swipeRefreshLayoutEmpty.isRefreshing()) {
                this.swipeRefreshLayout.setRefreshing(false);
                this.swipeRefreshLayoutEmpty.setRefreshing(false);
            } else {
                this.progressBar.stop(300L);
            }
        }
        this.isLoading = z7;
    }

    public void setLogoClickListener(boolean z7, View.OnClickListener onClickListener) {
        int i7;
        if (z7) {
            i7 = 0;
        } else {
            i7 = 4;
            onClickListener = null;
        }
        this.logoImage.setVisibility(i7);
        this.logoImageEmpty.setVisibility(i7);
        this.logoImage.setOnClickListener(onClickListener);
        this.logoImageEmpty.setOnClickListener(onClickListener);
    }

    public void setRetryClickListener(View.OnClickListener onClickListener) {
        this.retryClickListener = onClickListener;
    }

    public void setSwipeRefreshListener(SwipeRefreshLayout.OnRefreshListener onRefreshListener) {
        this.swipeRefreshLayout.setOnRefreshListener(onRefreshListener);
        this.swipeRefreshLayoutEmpty.setOnRefreshListener(onRefreshListener);
    }

    public void showErrorMessage() {
        if (this.isStopped || isShowingSnackBar()) {
            return;
        }
        announceAccessibility(R$string.zs_request_list_content_load_failed_accessibility);
        Snackbar snackbarD0 = Snackbar.a0(this.rootLayout, R$string.request_list_error_message, -2).d0(R$string.zendesk_retry_button_label, this.retryClickListener);
        this.snackbar = snackbarD0;
        snackbarD0.Q();
    }

    public void showRequestList(List<RequestListItem> list) {
        dismissSnackbar();
        this.progressBar.stop(300L);
        if (e5.a.g(list)) {
            SceneState sceneState = this.sceneState;
            SceneState sceneState2 = SceneState.EMPTY;
            if (sceneState != sceneState2) {
                this.createTicketFab.l();
                TransitionManager.go(this.emptyScene, this.fade);
                announceAccessibility(R$string.zs_request_list_content_loaded_empty_accessibility);
                this.sceneState = sceneState2;
                return;
            }
            return;
        }
        this.adapter.swapRequests(list);
        this.progressBar.stop(300L);
        SceneState sceneState3 = this.sceneState;
        SceneState sceneState4 = SceneState.LIST;
        if (sceneState3 != sceneState4) {
            if (this.config.isContactUsButtonVisible()) {
                this.createTicketFab.t();
            } else {
                this.createTicketFab.l();
            }
            if (this.listSceneView.getParent() == null) {
                TransitionManager.go(this.listScene, this.fade);
            }
            announceAccessibility(R$string.zs_request_list_content_loaded_accessibility);
            this.sceneState = sceneState4;
        }
    }

    public void startReferrerPage(String str) {
        this.activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    public void startRequestActivity(RequestConfiguration.Builder builder) {
        builder.show(this.activity, this.config.getConfigurations());
    }

    public void finish() {
        if (this.activity.isFinishing()) {
            return;
        }
        this.activity.finish();
    }
}
