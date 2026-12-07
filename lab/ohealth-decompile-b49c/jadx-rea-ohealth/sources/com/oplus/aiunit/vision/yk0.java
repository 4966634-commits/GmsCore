package com.oplus.aiunit.vision;

import android.app.Activity;
import android.webkit.URLUtil;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.presentation.FullScreenPresentation;

/* loaded from: classes10.dex */
public class yk0 extends FullScreenPresentation {
    public final String a;

    public yk0(Activity activity, String str) {
        super(activity, str);
        this.a = "BrowserFragmentPresentation";
    }

    public boolean canShowErrorView(String str) {
        if (URLUtil.isNetworkUrl(str)) {
            return getWebView().getUrl() == null || Browser.isSameUrl(str, getWebView().getUrl());
        }
        return false;
    }

    @Override // com.heytap.health.core.webservice.presentation.FullScreenPresentation, com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnPageLoadListener
    public void onReceivedError(Browser browser, String str, int i, String str2) {
        String str3 = "onReceivedError---getUrl: " + getWebView().getUrl() + ", failUrl: " + str + ",errorCode: " + i + ",description: " + str2;
        cro.a("BrowserFragmentPresentation", str3);
        cro.e("BrowserFragmentPresentation", str3);
        if (canShowErrorView(str)) {
            showErrorView(browser, str, i);
        }
    }
}
