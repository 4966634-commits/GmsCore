package com.heytap.health.core.webservice.listener;

import android.graphics.Bitmap;
import com.heytap.health.core.webservice.Browser;

/* loaded from: classes10.dex */
public interface OnPageLoadListener {
    void onLoadProgress(Browser browser, int i);

    void onPageFinished(Browser browser, String str);

    void onPageStart(Browser browser, String str, Bitmap bitmap);

    void onReceivedError(Browser browser, String str, int i, String str2);

    void onReceivedTitle(Browser browser, String str);

    void onRefresh(Browser browser);
}
