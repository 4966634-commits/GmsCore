package com.oplus.accountsdk.open.core.web;

import androidx.annotation.Keep;
import java.util.List;

@Keep
/* loaded from: classes11.dex */
public interface IOpenWebViewCallback {
    void onError(int i, String str, List<String> list);

    void onSuccess(String str);
}
