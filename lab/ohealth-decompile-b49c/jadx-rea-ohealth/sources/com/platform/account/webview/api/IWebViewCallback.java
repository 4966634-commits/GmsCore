package com.platform.account.webview.api;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes12.dex */
public interface IWebViewCallback {
    void onError(int i, String str);

    void onSuccess(String str);
}
