package com.heytap.health.core.webservice.presentation;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserProgressBar;
import com.heytap.health.core.webservice.utils.WebViewSoftKeyboardHeightFixer;
import com.heytap.health.webservice.R$id;
import com.heytap.health.webservice.R$layout;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.wrc;

/* loaded from: classes10.dex */
public class NormalPresentation extends Presentation {
    private final String TAG;
    private WebChromeClient.CustomViewCallback callback;
    private View customView;
    private FrameLayout errorView;
    private BrowserProgressBar progressBar;
    private COUIToolbar toolbar;
    private View toolbarLayout;
    private FrameLayout videoView;
    private WebView webView;

    public NormalPresentation(Context context, String str) {
        super(context, R$layout.lib_core_browser_normal, str);
        this.TAG = "NormalPresentation";
        this.toolbarLayout = findViewById(R$id.toolbar);
        this.webView = (WebView) findViewById(R$id.ext_webview);
        this.toolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.errorView = (FrameLayout) findViewById(R$id.error_view);
        this.progressBar = (BrowserProgressBar) findViewById(R$id.progressbar);
        this.videoView = (FrameLayout) findViewById(R$id.video_view);
        initToolbar(this.toolbar, str, true);
    }

    private boolean canShowErrorView(String str) {
        if (this.errorView.getVisibility() == 0) {
            return false;
        }
        if (wrc.f(getContext())) {
            return URLUtil.isNetworkUrl(str) && (getWebView().getUrl() == null || Browser.isSameUrl(str, getWebView().getUrl()));
        }
        return true;
    }

    private void initToolbar(COUIToolbar cOUIToolbar, String str, boolean z) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.toolbarLayout.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        }
        layoutParams.topMargin += oth.g();
        this.toolbarLayout.setLayoutParams(layoutParams);
        if (TextUtils.isEmpty(str)) {
            str = " ";
        }
        cOUIToolbar.setTitle(str);
        applyMultiLineTitle(cOUIToolbar);
        cOUIToolbar.setPadding(cOUIToolbar.getPaddingLeft(), 10, cOUIToolbar.getPaddingRight(), cOUIToolbar.getPaddingBottom());
        ((AppCompatActivity) getContext()).setSupportActionBar(cOUIToolbar);
        ActionBar supportActionBar = ((AppCompatActivity) getContext()).getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(z);
        }
        cOUIToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.dwc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.lambda$initToolbar$0(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initToolbar$0(View view) {
        if (getWebView().canGoBack()) {
            getWebView().goBack();
        } else {
            ((AppCompatActivity) getContext()).finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPageFinished$1() {
        if (this.errorView.getVisibility() == 0) {
            return;
        }
        this.progressBar.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showErrorView$2() {
        this.progressBar.setVisibility(8);
    }

    private void setErrorViewInVisible() {
        this.errorView.removeAllViews();
        this.errorView.setVisibility(8);
    }

    private void showErrorView(Browser browser, String str, int i) {
        f2b.c("NormalPresentation", "showErrorView---failingUrl: " + str + ",errorCode: " + i);
        if (canShowErrorView(str)) {
            if (!wrc.f(getContext())) {
                i = -1;
            }
            View viewCreateErrorView = ErrorPresentationProvider.createErrorView(browser, i, str);
            if (viewCreateErrorView != null) {
                f2b.c("NormalPresentation", "setErrorViewVisible---failingUrl: " + str + ",errorCode: " + i);
                this.errorView.addView(viewCreateErrorView);
                this.errorView.setVisibility(0);
                this.webView.setVisibility(4);
                this.progressBar.stopLoading();
                this.progressBar.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.ewc
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.lambda$showErrorView$2();
                    }
                }, 300L);
            }
        }
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation
    public WebView getWebView() {
        WebViewSoftKeyboardHeightFixer.assist(this.webView);
        return this.webView;
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnCustomViewListener
    public void onHideCustomView() {
        ((AppCompatActivity) getContext()).setRequestedOrientation(1);
        ((AppCompatActivity) getContext()).getWindow().clearFlags(1024);
        WebChromeClient.CustomViewCallback customViewCallback = this.callback;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
            this.webView.setVisibility(0);
            this.toolbar.setVisibility(0);
            this.videoView.removeAllViews();
            this.videoView.setVisibility(8);
        }
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onLoadProgress(Browser browser, int i) {
        f2b.c("NormalPresentation", "onLoadProgress---newProgress: " + i);
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onPageFinished(Browser browser, String str) {
        f2b.c("NormalPresentation", "onPageFinished---url: " + str);
        if (this.errorView.getVisibility() != 0) {
            this.webView.setVisibility(0);
        }
        this.progressBar.stopLoading();
        this.progressBar.setProgress(100);
        this.progressBar.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.cwc
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$onPageFinished$1();
            }
        }, 300L);
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onPageStart(Browser browser, String str, Bitmap bitmap) {
        f2b.c("NormalPresentation", "onPageStart---url: " + str);
        if (wrc.f(getContext())) {
            this.progressBar.startLoading();
        }
        setErrorViewInVisible();
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onReceivedError(Browser browser, String str, int i, String str2) {
        f2b.c("NormalPresentation", "onReceivedError---getUrl: " + getWebView().getUrl() + ", failUrl: " + str + ",errorCode: " + i + ",description: " + str2);
        showErrorView(browser, str, i);
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onReceivedTitle(Browser browser, String str) {
        f2b.c("NormalPresentation", "onReceivedTitle---title: " + str);
        if (errorTitle(str)) {
            return;
        }
        this.toolbar.setTitle(str);
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onRefresh(Browser browser) {
        super.onRefresh(browser);
        setErrorViewInVisible();
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnCustomViewListener
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        ((AppCompatActivity) getContext()).setRequestedOrientation(0);
        ((AppCompatActivity) getContext()).getWindow().addFlags(1024);
        this.callback = customViewCallback;
        this.customView = view;
        if (view != null) {
            this.webView.setVisibility(8);
            this.toolbar.setVisibility(4);
            this.videoView.addView(this.customView);
            this.videoView.setVisibility(0);
        }
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation
    public void setTitle(String str) {
        this.toolbar.setTitle(str);
        applyMultiLineTitle(this.toolbar);
    }
}
