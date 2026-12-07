package com.oplus.weatherservicesdk;

import androidx.annotation.Nullable;

/* loaded from: classes12.dex */
public interface BaseCallBack<JsonResult> {
    void onFail(@Nullable String str);

    void onSuccess(@Nullable JsonResult jsonresult);
}
