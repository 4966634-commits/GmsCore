package com.heytap.health.core.webservice.presentation;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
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
public class ScreenPresentation extends Presentation {
    private final String TAG;
    private WebChromeClient.CustomViewCallback callback;
    private View customView;
    private FrameLayout errorView;
    private RelativeLayout layoutRoot;
    private BrowserProgressBar progressBar;
    private COUIToolbar toolbar;
    private WebView webView;

    public ScreenPresentation(Context context, String str) {
        super(context, R$layout.lib_core_browser_screen, str);
        this.TAG = "UltimatePresentation";
        WebView webView = (WebView) findViewById(R$id.ext_webview);
        this.webView = webView;
        webView.setAlpha(0.0f);
        this.toolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.errorView = (FrameLayout) findViewById(R$id.error_view);
        BrowserProgressBar browserProgressBar = (BrowserProgressBar) findViewById(R$id.progressbar);
        this.progressBar = browserProgressBar;
        browserProgressBar.setVisibility(4);
        this.layoutRoot = (RelativeLayout) findViewById(R$id.layout_root);
        initToolbar(this.toolbar, str, true);
        ((ViewGroup) ((AppCompatActivity) getContext()).getWindow().getDecorView().findViewById(R.id.content)).setPadding(0, oth.g(), 0, 0);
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
        if (TextUtils.isEmpty(str)) {
            str = " ";
        }
        cOUIToolbar.setTitle(str);
        applyMultiLineTitle(cOUIToolbar);
        ((AppCompatActivity) getContext()).setSupportActionBar(cOUIToolbar);
        ActionBar supportActionBar = ((AppCompatActivity) getContext()).getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(z);
        }
        cOUIToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ith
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
        this.toolbar.setVisibility(8);
        this.webView.setAlpha(1.0f);
    }

    private void setErrorViewInVisible() {
        this.errorView.removeAllViews();
        this.errorView.setVisibility(8);
    }

    private void showErrorView(Browser browser, String str, int i) {
        f2b.c("UltimatePresentation", "showErrorView---failingUrl: " + str + ",errorCode: " + i);
        if (canShowErrorView(str)) {
            if (!wrc.f(getContext())) {
                i = -1;
            }
            View viewCreateErrorView = ErrorPresentationProvider.createErrorView(browser, i, str);
            if (viewCreateErrorView != null) {
                f2b.c("UltimatePresentation", "setErrorViewVisible---failingUrl: " + str + ",errorCode: " + i);
                this.errorView.addView(viewCreateErrorView);
                this.errorView.setVisibility(0);
                this.webView.setAlpha(0.0f);
                this.webView.setVisibility(4);
                this.toolbar.setVisibility(0);
                this.progressBar.setVisibility(4);
            }
        }
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation
    public WebView getWebView() {
        WebViewSoftKeyboardHeightFixer.assist(this.webView, oth.g());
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
            this.layoutRoot.removeView(this.customView);
        }
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onLoadProgress(Browser browser, int i) {
        f2b.c("UltimatePresentation", "onLoadProgress---newProgress: " + i);
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onPageFinished(Browser browser, String str) {
        f2b.c("UltimatePresentation", "onPageFinished---url: " + str);
        if (this.errorView.getVisibility() == 0) {
            return;
        }
        this.progressBar.stopLoading();
        this.progressBar.setProgress(100);
        this.webView.setVisibility(0);
        this.progressBar.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.hth
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$onPageFinished$1();
            }
        }, 300L);
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onPageStart(Browser browser, String str, Bitmap bitmap) {
        f2b.c("UltimatePresentation", "onPageStart---url: " + str);
        if (wrc.f(getContext()) && this.progressBar.getVisibility() != 8) {
            this.progressBar.startLoading();
        }
        if (this.toolbar.getVisibility() != 8) {
            this.toolbar.setVisibility(0);
        }
        setErrorViewInVisible();
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onReceivedError(Browser browser, String str, int i, String str2) {
        f2b.c("UltimatePresentation", "onReceivedError---getUrl: " + getWebView().getUrl() + ", failUrl: " + str + ",errorCode: " + i + ",description: " + str2);
        showErrorView(browser, str, i);
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onReceivedTitle(Browser browser, String str) {
        f2b.c("UltimatePresentation", "onReceivedTitle---title: " + str);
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
            this.layoutRoot.addView(this.customView);
        }
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation
    public void setTitle(String str) {
        this.toolbar.setTitle(str);
        applyMultiLineTitle(this.toolbar);
    }
}
