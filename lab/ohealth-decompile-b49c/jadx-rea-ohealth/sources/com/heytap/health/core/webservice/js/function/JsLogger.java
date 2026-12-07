package com.heytap.health.core.webservice.js.function;

import android.webkit.JavascriptInterface;
import com.heytap.health.core.webservice.js.JsNameSpace;
import com.oplus.aiunit.vision.f2b;

@JsNameSpace(namespace = "AppLog")
/* loaded from: classes10.dex */
public class JsLogger {
    @JavascriptInterface
    public void printJsLog(int i, String str, String str2) {
        if (i == 2) {
            f2b.u("Js", str + ": " + str2);
            return;
        }
        if (i == 3) {
            f2b.c("Js", str + ": " + str2);
            return;
        }
        if (i == 4) {
            f2b.o("Js", str + ": " + str2);
            return;
        }
        if (i == 5) {
            f2b.v("Js", str + ": " + str2);
            return;
        }
        if (i == 6) {
            f2b.g("Js", str + ": " + str2);
        }
    }
}
