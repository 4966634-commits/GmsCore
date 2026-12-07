package com.heytap.health.core.webservice.presentation;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.core.util.Preconditions;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.listener.OnCustomViewListener;
import com.heytap.health.core.webservice.listener.OnPageLoadListener;

/* loaded from: classes10.dex */
public abstract class Presentation implements OnPageLoadListener, OnCustomViewListener {
    private static final int TITLE_MAX_LINES = 2;
    private Context context;
    protected boolean isFixedTitle;
    private View view;

    public Presentation(Context context, @LayoutRes int i, String str) {
        Preconditions.checkNotNull(Integer.valueOf(i));
        Preconditions.checkNotNull(context);
        this.context = context;
        this.view = View.inflate(context, i, null);
        this.isFixedTitle = !TextUtils.isEmpty(str);
    }

    public void applyMultiLineTitle(COUIToolbar cOUIToolbar) {
        TextView cOUITitleTextView;
        if (cOUIToolbar == null || (cOUITitleTextView = cOUIToolbar.getCOUITitleTextView()) == null) {
            return;
        }
        cOUITitleTextView.setSingleLine(false);
        cOUITitleTextView.setMaxLines(2);
        cOUITitleTextView.setEllipsize(TextUtils.TruncateAt.END);
    }

    public boolean errorTitle(String str) {
        return this.isFixedTitle || URLUtil.isNetworkUrl(str) || (!TextUtils.isEmpty(str) && (str.contains(".") || str.contains("/")));
    }

    public View findViewById(int i) {
        return this.view.findViewById(i);
    }

    public Context getContext() {
        return this.context;
    }

    public View getView() {
        return this.view;
    }

    public abstract WebView getWebView();

    public void onHideCustomView() {
    }

    @Override // com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onLoadProgress(Browser browser, int i) {
    }

    @Override // com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onPageFinished(Browser browser, String str) {
    }

    @Override // com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onPageStart(Browser browser, String str, Bitmap bitmap) {
    }

    @Override // com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onReceivedError(Browser browser, String str, int i, String str2) {
    }

    @Override // com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onReceivedTitle(Browser browser, String str) {
    }

    @Override // com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onRefresh(Browser browser) {
    }

    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
    }

    public abstract void setTitle(String str);

    public Presentation(Context context, View view, String str) {
        Preconditions.checkNotNull(view);
        Preconditions.checkNotNull(context);
        this.context = context;
        this.view = view;
    }
}
