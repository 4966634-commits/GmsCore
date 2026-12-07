package com.heytap.health.core.webservice.js;

import androidx.annotation.NonNull;

/* loaded from: classes10.dex */
public final class JsResult {
    public boolean hasInvoked;
    public String result;
    public static JsResult NOT_INVOKED = new JsResult(false, null);
    public static JsResult NO_RESULT = new JsResult(true, null);
    public static JsResult NOT_SUPPORT = new JsResult(false, "{\"code\":202}");

    public static final class Code {
        public static final int FAILED = 201;
        public static final int NOT_SUPPORT = 202;
        public static final int SUCCESS = 200;
    }

    private JsResult(boolean z, String str) {
        this.hasInvoked = z;
        this.result = str;
    }

    public static final JsResult result(boolean z, String str) {
        return new JsResult(z, str);
    }

    public String getResult() {
        return this.result;
    }

    public boolean isHasInvoked() {
        return this.hasInvoked;
    }

    @NonNull
    public String toString() {
        return "JsResult hasInvoked" + this.hasInvoked + ",result:" + this.result;
    }

    public static final JsResult result(String str) {
        return new JsResult(true, str);
    }
}
