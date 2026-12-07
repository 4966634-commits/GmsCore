package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.presentation.ErrorPresentationProvider;
import com.heytap.health.core.webservice.presentation.Presentation;

/* loaded from: classes2.dex */
public class b22 extends Presentation {
    public WebView a;
    public FrameLayout b;

    public b22(Context context, int i, String str) {
        super(context, i, str);
        this.a = (WebView) findViewById(com.heytap.health.watch.watchface.R$id.ext_webview);
        this.b = (FrameLayout) findViewById(com.heytap.health.watch.watchface.R$id.error_view);
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation
    public WebView getWebView() {
        return this.a;
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onPageFinished(Browser browser, String str) {
        super.onPageFinished(browser, str);
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onPageStart(Browser browser, String str, Bitmap bitmap) {
        super.onPageStart(browser, str, bitmap);
        setErrorViewInVisible();
        this.a.setVisibility(0);
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onReceivedError(Browser browser, String str, int i, String str2) {
        View viewCreateErrorView;
        super.onReceivedError(browser, str, i, str2);
        if (URLUtil.isNetworkUrl(str) && (viewCreateErrorView = ErrorPresentationProvider.createErrorView(browser, i, str)) != null) {
            this.b.removeAllViews();
            this.b.addView(viewCreateErrorView);
            this.b.setVisibility(0);
            this.a.setVisibility(4);
        }
    }

    public final void setErrorViewInVisible() {
        this.b.removeAllViews();
        this.b.setVisibility(8);
    }

    @Override // com.heytap.health.core.webservice.presentation.Presentation
    public void setTitle(String str) {
    }
}
