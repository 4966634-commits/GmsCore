package com.oplus.aiunit.vision;

import android.content.Context;
import android.webkit.URLUtil;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.presentation.FullScreenPresentation;

/* loaded from: classes2.dex */
public class pzo extends FullScreenPresentation {
    public final String a;

    public pzo(Context context, String str) {
        super(context, str);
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
        hnp.a("BrowserFragmentPresentation", "onReceivedError---getUrl: " + getWebView().getUrl() + ", failUrl: " + str + ",errorCode: " + i + ",description: " + str2);
        Context context = getContext();
        if (context != null && !wrc.f(context)) {
            iin.e(context.getString(com.heytap.health.watch.watchface.R$string.watch_face_store_no_network_tips));
        }
        if (canShowErrorView(str)) {
            showErrorView(browser, str, i);
        }
    }
}
