package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.platform.account.webview.constant.Constants;

/* loaded from: classes3.dex */
public final class tys {

    @Nullable
    public static rys a;

    public static synchronized ays a(qxs qxsVar) {
        try {
            if (a == null) {
                a = new rys(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (ays) a.b(qxsVar);
    }

    public static synchronized ays b(String str) {
        return a(qxs.d(Constants.JsbConstants.PRODUCT_COMMON).c());
    }
}
