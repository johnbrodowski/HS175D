package zendesk.support.guide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.os.ConfigurationCompat;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.zendesk.guide.sdk.R$id;
import com.zendesk.guide.sdk.R$layout;
import com.zendesk.guide.sdk.R$string;
import com.zendesk.guide.sdk.R$style;
import d5.a;
import d5.e;
import d5.f;
import e5.c;
import e7.b;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.text.DateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import zendesk.core.ActionDescription;
import zendesk.core.ActionHandler;
import zendesk.core.ActionHandlerRegistry;
import zendesk.core.AnonymousIdentity;
import zendesk.core.ApplicationConfiguration;
import zendesk.core.Identity;
import zendesk.core.NetworkAware;
import zendesk.core.NetworkInfoProvider;
import zendesk.core.UrlHelper;
import zendesk.core.Zendesk;
import zendesk.messaging.Engine;
import zendesk.messaging.MessagingActivity;
import zendesk.support.Article;
import zendesk.support.ArticleVoteStorage;
import zendesk.support.AttachmentType;
import zendesk.support.HelpCenterAttachment;
import zendesk.support.HelpCenterProvider;
import zendesk.support.HelpCenterSettings;
import zendesk.support.HelpCenterSettingsProvider;
import zendesk.support.guide.ArticleConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public class ViewArticleActivity extends AppCompatActivity implements AdapterView.OnItemClickListener {
    private static final String ARTICLE_DETAIL_FORMAT_STRING = "%s %s <span dir=\"auto\">%s</span>";
    private static final String CSS_FILE = "file:///android_asset/help_center_article_style.css";
    private static final long FETCH_ATTACHMENTS_DELAY_MILLIS = 250;
    static final String LOG_TAG = "ViewArticleActivity";
    private static final Integer NETWORK_AWARE_ID = 57564;
    private static final String TYPE_TEXT_HTML = "text/html";
    private static final String UTF_8_ENCODING_TYPE = "UTF-8";
    ActionHandlerRegistry actionHandlerRegistry;
    private ArticleAttachmentAdapter adapter;
    ApplicationConfiguration applicationConfiguration;
    private ArticleViewModel article;
    private WebView articleContentWebView;
    private Long articleId;
    ArticleVoteStorage articleVoteStorage;
    private ArticleVotingView articleVotingView;
    private ListView attachmentListView;
    private e attachmentRequestCallback;
    private ArticleConfiguration config;
    b configurationHelper;
    private CoordinatorLayout coordinatorLayout;
    private List<Engine> engines;
    HelpCenterProvider helpCenterProvider;
    NetworkInfoProvider networkInfoProvider;
    OkHttpClient okHttpClient;
    private ProgressBar progressView;
    HelpCenterSettingsProvider settingsProvider;
    private Snackbar snackbar;
    private final AggregatedCallback<HelpCenterSettings> settingsAggregatedCallback = new AggregatedCallback<>();
    private final Handler handler = new Handler();
    private final NetworkAware networkConnectionCallbacks = new NetworkAware() { // from class: zendesk.support.guide.ViewArticleActivity.6
        boolean connected = true;

        @Override // zendesk.core.NetworkAware
        public void onNetworkAvailable() {
            if (NetworkUtils.isConnectedOrConnecting(ViewArticleActivity.this)) {
                ViewArticleActivity.this.dimissSnackBar();
                this.connected = true;
                if (ViewArticleActivity.this.articleId != null && ViewArticleActivity.this.article == null) {
                    ViewArticleActivity viewArticleActivity = ViewArticleActivity.this;
                    viewArticleActivity.fetchArticle(viewArticleActivity.articleId.longValue());
                } else if (ViewArticleActivity.this.article != null) {
                    ViewArticleActivity viewArticleActivity2 = ViewArticleActivity.this;
                    viewArticleActivity2.fetchAttachmentsForArticle(viewArticleActivity2.article.getId());
                }
            }
        }

        @Override // zendesk.core.NetworkAware
        @SuppressLint({"MissingPermission"})
        public void onNetworkUnavailable() {
            if (NetworkUtils.isConnectedOrConnecting(ViewArticleActivity.this) || !this.connected) {
                return;
            }
            this.connected = false;
            ViewArticleActivity.this.dimissSnackBar();
            ViewArticleActivity viewArticleActivity = ViewArticleActivity.this;
            viewArticleActivity.snackbar = Snackbar.a0(viewArticleActivity.coordinatorLayout, R$string.zg_general_no_connection_message, -2);
            ViewArticleActivity.this.snackbar.Q();
        }
    };

    /* JADX INFO: renamed from: zendesk.support.guide.ViewArticleActivity$8, reason: invalid class name */
    static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] $SwitchMap$zendesk$support$guide$ViewArticleActivity$LoadingState;

        static {
            int[] iArr = new int[LoadingState.values().length];
            $SwitchMap$zendesk$support$guide$ViewArticleActivity$LoadingState = iArr;
            try {
                iArr[LoadingState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$zendesk$support$guide$ViewArticleActivity$LoadingState[LoadingState.DISPLAYING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$zendesk$support$guide$ViewArticleActivity$LoadingState[LoadingState.ERRORED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$zendesk$support$guide$ViewArticleActivity$LoadingState[LoadingState.ERRORED_ATTACHMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static class ArticleAttachmentAdapter extends ArrayAdapter<HelpCenterAttachment> {
        ArticleAttachmentAdapter(Context context) {
            super(context, R$layout.zs_row_article_attachment);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        @NonNull
        public View getView(int i7, View view, @NonNull ViewGroup viewGroup) {
            ArticleAttachmentRow articleAttachmentRow = view instanceof ArticleAttachmentRow ? (ArticleAttachmentRow) view : new ArticleAttachmentRow(getContext());
            articleAttachmentRow.bind((HelpCenterAttachment) getItem(i7));
            return articleAttachmentRow;
        }
    }

    private static class ArticleAttachmentRow extends RelativeLayout {
        private final TextView fileName;
        private final TextView fileSize;

        public ArticleAttachmentRow(Context context) {
            super(context);
            View.inflate(context, R$layout.zs_row_article_attachment, this);
            this.fileName = (TextView) findViewById(R$id.article_attachment_row_filename_text);
            this.fileSize = (TextView) findViewById(R$id.article_attachment_row_filesize_text);
        }

        public void bind(HelpCenterAttachment helpCenterAttachment) {
            this.fileName.setText(helpCenterAttachment.getFileName());
            this.fileSize.setText(c.b(helpCenterAttachment.getSize()));
        }
    }

    class AttachmentRequestCallback extends f {
        AttachmentRequestCallback() {
        }

        @Override // d5.f
        public void onError(a aVar) {
            ViewArticleActivity.this.adapter.clear();
            ViewArticleActivity.this.setLoadingState(LoadingState.ERRORED_ATTACHMENT);
            c5.a.c(ViewArticleActivity.LOG_TAG, aVar);
        }

        @Override // d5.f
        public void onSuccess(List<HelpCenterAttachment> list) {
            ViewArticleActivity.this.adapter.clear();
            ViewArticleActivity.this.adapter.addAll(list);
            ViewArticleActivity.setListViewHeightBasedOnChildren(ViewArticleActivity.this.attachmentListView);
            ViewArticleActivity.this.setLoadingState(LoadingState.DISPLAYING);
        }
    }

    private enum LoadingState {
        LOADING,
        DISPLAYING,
        ERRORED,
        ERRORED_ATTACHMENT
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyVoteButtonSettings() {
        loadSettings(new f() { // from class: zendesk.support.guide.ViewArticleActivity.7
            @Override // d5.f
            public void onError(a aVar) {
                ViewArticleActivity.this.articleVotingView.setVisibility(8);
            }

            @Override // d5.f
            public void onSuccess(HelpCenterSettings helpCenterSettings) {
                if (helpCenterSettings.isArticleVotingEnabled()) {
                    ViewArticleActivity.this.articleVotingView.setVisibility(0);
                } else {
                    ViewArticleActivity.this.articleVotingView.setVisibility(8);
                }
            }
        });
    }

    public static ArticleConfiguration.Builder builder(@NonNull Article article) {
        return new ArticleConfiguration.Builder(article);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dimissSnackBar() {
        Snackbar snackbar = this.snackbar;
        if (snackbar != null) {
            snackbar.v();
            this.snackbar = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchArticle(long j7) {
        setLoadingState(LoadingState.LOADING);
        this.helpCenterProvider.getArticle(Long.valueOf(j7), new f() { // from class: zendesk.support.guide.ViewArticleActivity.3
            @Override // d5.f
            public void onError(a aVar) {
                ViewArticleActivity.this.setLoadingState(LoadingState.ERRORED);
            }

            @Override // d5.f
            public void onSuccess(Article article) {
                ViewArticleActivity.this.article = new ArticleViewModel(article);
                ViewArticleActivity.this.loadArticleBody();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchAttachmentsForArticle(long j7) {
        setLoadingState(LoadingState.LOADING);
        this.helpCenterProvider.getAttachments(Long.valueOf(j7), AttachmentType.BLOCK, this.attachmentRequestCallback);
    }

    private ActionBar initToolbar() {
        Toolbar toolbar = (Toolbar) findViewById(R$id.view_article_toolbar);
        findViewById(R$id.view_article_compat_shadow).setVisibility(8);
        setSupportActionBar(toolbar);
        return getSupportActionBar();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"RestrictedApi"})
    public void loadArticleBody() {
        setTitle(getString(R$string.zs_view_article_loaded_accessibility, this.article.getTitle()));
        setLoadingState(LoadingState.DISPLAYING);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setTitle(UiUtils.decodeHtmlEntities(this.article.getTitle()));
        }
        String authorName = this.article.getAuthorName();
        String str = this.article.getCreatedAt() != null ? DateFormat.getDateInstance(1, ConfigurationCompat.getLocales(getResources().getConfiguration()).get(0)).format(this.article.getCreatedAt()) : null;
        this.articleContentWebView.loadDataWithBaseURL(this.applicationConfiguration.getZendeskUrl(), getString(R$string.view_article_html_body, CSS_FILE, this.article.getTitle(), this.article.getBody(), (str == null || authorName == null) ? "" : String.format(Locale.US, ARTICLE_DETAIL_FORMAT_STRING, authorName, getString(R$string.view_article_seperator), str)), TYPE_TEXT_HTML, UTF_8_ENCODING_TYPE, null);
        this.handler.postDelayed(new Runnable() { // from class: zendesk.support.guide.ViewArticleActivity.4
            @Override // java.lang.Runnable
            public void run() {
                ViewArticleActivity viewArticleActivity = ViewArticleActivity.this;
                viewArticleActivity.fetchAttachmentsForArticle(viewArticleActivity.article.getId());
                ViewArticleActivity.this.applyVoteButtonSettings();
            }
        }, FETCH_ATTACHMENTS_DELAY_MILLIS);
    }

    private void loadSettings(f fVar) {
        if (this.settingsAggregatedCallback.add(fVar)) {
            this.settingsProvider.getSettings(this.settingsAggregatedCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setListViewHeightBasedOnChildren(ListView listView) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(listView.getWidth(), 0);
        View view = null;
        int measuredHeight = 0;
        for (int i7 = 0; i7 < adapter.getCount(); i7++) {
            view = adapter.getView(i7, view, listView);
            if (i7 == 0) {
                view.setLayoutParams(new ViewGroup.LayoutParams(iMakeMeasureSpec, -2));
            }
            view.measure(iMakeMeasureSpec, 0);
            measuredHeight += view.getMeasuredHeight();
        }
        ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
        layoutParams.height = measuredHeight + (listView.getDividerHeight() * (adapter.getCount() - 1));
        listView.setLayoutParams(layoutParams);
        listView.requestLayout();
    }

    private void setupRequestInterceptor() {
        WebView webView = this.articleContentWebView;
        if (webView == null) {
            c5.a.k(LOG_TAG, "The webview is null. Make sure you initialise it before trying to add the interceptor", new Object[0]);
        } else {
            webView.setWebViewClient(new WebViewClient() { // from class: zendesk.support.guide.ViewArticleActivity.2
                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView2, String str) {
                    InputStream inputStreamByteStream;
                    String str2;
                    String strName;
                    String zendeskUrl = ViewArticleActivity.this.applicationConfiguration.getZendeskUrl();
                    if (e5.f.d(zendeskUrl) || !str.startsWith(zendeskUrl)) {
                        c5.a.k(ViewArticleActivity.LOG_TAG, "Will not intercept request because the url is not hosted by Zendesk" + str, new Object[0]);
                        return super.shouldInterceptRequest(webView2, str);
                    }
                    Identity identity = Zendesk.INSTANCE.getIdentity();
                    if (UrlHelper.isGuideRequest(str) && (identity instanceof AnonymousIdentity)) {
                        c5.a.k(ViewArticleActivity.LOG_TAG, "Will not intercept request because it is anonymous guide request", new Object[0]);
                        return super.shouldInterceptRequest(webView2, str);
                    }
                    InputStream inputStream = null;
                    String str3 = null;
                    try {
                        Response responseExecute = ViewArticleActivity.this.okHttpClient.newCall(new Request.Builder().url(str).build()).execute();
                        if (responseExecute == null || !responseExecute.isSuccessful() || responseExecute.body() == null) {
                            strName = null;
                            str2 = null;
                        } else {
                            inputStreamByteStream = responseExecute.body().byteStream();
                            try {
                                MediaType mediaTypeContentType = responseExecute.body().contentType();
                                if (mediaTypeContentType != null) {
                                    str2 = (e5.f.b(mediaTypeContentType.type()) && e5.f.b(mediaTypeContentType.subtype())) ? String.format(Locale.US, "%s/%s", mediaTypeContentType.type(), mediaTypeContentType.subtype()) : null;
                                    try {
                                        Charset charset = mediaTypeContentType.charset();
                                        strName = charset != null ? charset.name() : null;
                                    } catch (Exception e8) {
                                        e = e8;
                                        c5.a.d(ViewArticleActivity.LOG_TAG, "Exception encountered when trying to intercept request", e, new Object[0]);
                                    }
                                } else {
                                    strName = null;
                                    str2 = null;
                                }
                                inputStream = inputStreamByteStream;
                            } catch (Exception e9) {
                                e = e9;
                                str2 = null;
                            }
                        }
                        inputStreamByteStream = inputStream;
                        str3 = strName;
                    } catch (Exception e10) {
                        e = e10;
                        inputStreamByteStream = null;
                        str2 = null;
                    }
                    return new WebResourceResponse(str2, str3, inputStreamByteStream);
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                    ActionHandler actionHandlerHandlerByAction = ViewArticleActivity.this.actionHandlerRegistry.handlerByAction(str);
                    if (actionHandlerHandlerByAction != null) {
                        HashMap map = new HashMap();
                        map.put("help_center_view_article", str);
                        ViewArticleActivity viewArticleActivity = ViewArticleActivity.this;
                        viewArticleActivity.configurationHelper.d(map, viewArticleActivity.config);
                        actionHandlerHandlerByAction.handle(map, ViewArticleActivity.this);
                        return true;
                    }
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    if (intent.resolveActivity(webView2.getContext().getPackageManager()) != null) {
                        webView2.getContext().startActivity(intent);
                        return true;
                    }
                    c5.a.b(ViewArticleActivity.LOG_TAG, "No browser available to open url: " + str, new Object[0]);
                    return false;
                }
            });
        }
    }

    private boolean shouldShowContactUsButton() {
        boolean z7 = this.actionHandlerRegistry.handlerByAction("action_contact_option") != null;
        boolean zI = e5.a.i(this.engines);
        if (this.config.isContactUsButtonVisible()) {
            return z7 || zI;
        }
        return false;
    }

    private void showCreateRequest(Map<String, Object> map) {
        ActionHandler actionHandlerHandlerByAction = this.actionHandlerRegistry.handlerByAction("action_contact_option");
        if (actionHandlerHandlerByAction != null) {
            ActionDescription actionDescription = actionHandlerHandlerByAction.getActionDescription();
            c5.a.b(LOG_TAG, "No Deflection ActionHandler Available, opening %s", actionDescription != null ? actionDescription.getLocalizedLabel() : actionHandlerHandlerByAction.getClass().getSimpleName());
            actionHandlerHandlerByAction.handle(map, this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"SetJavaScriptEnabled", "RestrictedApi"})
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getTheme().applyStyle(R$style.ZendeskActivityDefaultTheme, true);
        setContentView(R$layout.zs_activity_view_article);
        GuideSdkDependencyProvider guideSdkDependencyProvider = GuideSdkDependencyProvider.INSTANCE;
        if (!guideSdkDependencyProvider.isInitialized()) {
            c5.a.e(LOG_TAG, GuideSdkDependencyProvider.NOT_INITIALIZED_LOG, new Object[0]);
            finish();
            return;
        }
        guideSdkDependencyProvider.provideGuideSdkComponent().inject(this);
        ActionBar actionBarInitToolbar = initToolbar();
        ArticleConfiguration articleConfiguration = (ArticleConfiguration) this.configurationHelper.f(getIntent().getExtras(), ArticleConfiguration.class);
        this.config = articleConfiguration;
        if (articleConfiguration == null || articleConfiguration.getConfigurationState() == -1) {
            c5.a.e(LOG_TAG, "No configuration found. Please use ViewArticleActivity.builder()", new Object[0]);
            finish();
            return;
        }
        this.engines = this.config.getEngines();
        this.attachmentListView = (ListView) findViewById(R$id.view_article_attachment_list);
        ArticleAttachmentAdapter articleAttachmentAdapter = new ArticleAttachmentAdapter(this);
        this.adapter = articleAttachmentAdapter;
        this.attachmentListView.setAdapter((ListAdapter) articleAttachmentAdapter);
        this.attachmentListView.setOnItemClickListener(this);
        if (actionBarInitToolbar != null) {
            actionBarInitToolbar.setDisplayHomeAsUpEnabled(true);
        }
        WebView webView = (WebView) findViewById(R$id.view_article_content_webview);
        this.articleContentWebView = webView;
        webView.setWebChromeClient(new WebChromeClient());
        this.articleContentWebView.getSettings().setJavaScriptEnabled(true);
        setupRequestInterceptor();
        this.articleContentWebView.getSettings().setMixedContentMode(0);
        this.progressView = (ProgressBar) findViewById(R$id.view_article_progress);
        this.coordinatorLayout = (CoordinatorLayout) findViewById(R$id.view_article_attachment_coordinator);
        if (this.config.getConfigurationState() == 2) {
            ArticleViewModel article = this.config.getArticle();
            this.article = article;
            if (article != null) {
                this.articleId = Long.valueOf(article.getId());
            }
            loadArticleBody();
        } else {
            fetchArticle(this.config.getArticleId());
            this.articleId = Long.valueOf(this.config.getArticleId());
        }
        if (shouldShowContactUsButton()) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) findViewById(R$id.contact_us_button);
            floatingActionButton.setOnClickListener(new View.OnClickListener() { // from class: zendesk.support.guide.ViewArticleActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewArticleActivity.this.showContactZendesk();
                }
            });
            floatingActionButton.setVisibility(0);
        }
        ArticleVotingView articleVotingView = (ArticleVotingView) findViewById(R$id.article_voting_container);
        this.articleVotingView = articleVotingView;
        articleVotingView.bindTo(this.articleId, this.articleVoteStorage, this.helpCenterProvider);
        this.articleVotingView.setVisibility(8);
        applyVoteButtonSettings();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.settingsAggregatedCallback.cancel();
        WebView webView = this.articleContentWebView;
        if (webView != null) {
            webView.destroy();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i7, long j7) {
        Object itemAtPosition = adapterView.getItemAtPosition(i7);
        if (itemAtPosition instanceof HelpCenterAttachment) {
            HelpCenterAttachment helpCenterAttachment = (HelpCenterAttachment) itemAtPosition;
            if (helpCenterAttachment.getContentUrl() == null) {
                c5.a.k(LOG_TAG, "Unable to launch viewer, unable to parse URI for attachment", new Object[0]);
                return;
            }
            Uri uri = Uri.parse(helpCenterAttachment.getContentUrl());
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(uri);
            startActivity(intent);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        this.attachmentRequestCallback = e.a(new AttachmentRequestCallback());
        this.networkInfoProvider.addNetworkAwareListener(NETWORK_AWARE_ID, this.networkConnectionCallbacks);
        this.networkInfoProvider.register();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        e eVar = this.attachmentRequestCallback;
        if (eVar != null) {
            eVar.cancel();
            this.attachmentRequestCallback = null;
        }
        this.networkInfoProvider.removeNetworkAwareListener(NETWORK_AWARE_ID);
        this.networkInfoProvider.unregister();
    }

    protected void setLoadingState(LoadingState loadingState) {
        if (loadingState == null) {
            c5.a.k(LOG_TAG, "LoadingState was null, nothing to do", new Object[0]);
            return;
        }
        int i7 = AnonymousClass8.$SwitchMap$zendesk$support$guide$ViewArticleActivity$LoadingState[loadingState.ordinal()];
        if (i7 == 1) {
            UiUtils.setVisibility(this.progressView, 0);
            UiUtils.setVisibility(this.attachmentListView, 8);
        } else if (i7 == 2) {
            UiUtils.setVisibility(this.progressView, 8);
            UiUtils.setVisibility(this.attachmentListView, 0);
        } else if (i7 == 3) {
            showLoadingErrorState(R$string.zs_view_article_error);
        } else {
            if (i7 != 4) {
                return;
            }
            showLoadingErrorState(R$string.view_article_attachments_error);
        }
    }

    public void showContactZendesk() {
        HashMap map = new HashMap();
        this.configurationHelper.d(map, this.config);
        if (e5.a.i(this.engines)) {
            MessagingActivity.builder().withEngines(this.engines).show(this, this.config.getConfigurations());
        } else {
            showCreateRequest(map);
        }
    }

    public void showLoadingErrorState(@StringRes int i7) {
        UiUtils.setVisibility(this.progressView, 8);
        UiUtils.setVisibility(this.attachmentListView, 8);
        dimissSnackBar();
        Snackbar snackbarD0 = Snackbar.a0(this.coordinatorLayout, i7, -2).d0(R$string.zui_retry_button_label, new View.OnClickListener() { // from class: zendesk.support.guide.ViewArticleActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ViewArticleActivity.this.articleId != null && ViewArticleActivity.this.article == null) {
                    ViewArticleActivity viewArticleActivity = ViewArticleActivity.this;
                    viewArticleActivity.fetchArticle(viewArticleActivity.articleId.longValue());
                } else if (ViewArticleActivity.this.article != null) {
                    ViewArticleActivity viewArticleActivity2 = ViewArticleActivity.this;
                    viewArticleActivity2.fetchAttachmentsForArticle(viewArticleActivity2.article.getId());
                }
                ViewArticleActivity.this.dimissSnackBar();
            }
        });
        this.snackbar = snackbarD0;
        snackbarD0.Q();
    }

    public static ArticleConfiguration.Builder builder(long j7) {
        return new ArticleConfiguration.Builder(j7);
    }

    public static ArticleConfiguration.Builder builder() {
        return new ArticleConfiguration.Builder();
    }
}
