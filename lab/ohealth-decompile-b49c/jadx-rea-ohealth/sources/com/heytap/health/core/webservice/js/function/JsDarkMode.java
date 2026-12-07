package com.heytap.health.core.webservice.js.function;

import android.webkit.JavascriptInterface;
import com.heytap.health.core.webservice.js.JsNameSpace;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ml0;

@JsNameSpace(namespace = "AppDarkMode")
/* loaded from: classes10.dex */
public class JsDarkMode {
    public final String TAG = getClass().getSimpleName();

    @JavascriptInterface
    public boolean isDarkMode() {
        boolean zO = ml0.o(jf8.a());
        f2b.c(this.TAG, "isDarkMode: " + zO);
        return zO;
    }
}
