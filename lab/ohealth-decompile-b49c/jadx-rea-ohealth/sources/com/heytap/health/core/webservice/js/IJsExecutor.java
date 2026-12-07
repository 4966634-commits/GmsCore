package com.heytap.health.core.webservice.js;

import android.content.Context;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.heytap.health.core.webservice.Browser;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import java.util.HashMap;
import java.util.Map;
import oi.b;

/* loaded from: classes10.dex */
public abstract class IJsExecutor {
    public static final String TAG = "IJsExecutor";
    private Browser browser;
    private boolean needCheckDomain;
    private String safeDomain;
    private WebView webView;

    public IJsExecutor() {
        this.needCheckDomain = true;
        this.safeDomain = b.d();
    }

    public void callJsMethod(String str, String... strArr) {
        StringBuilder sb = new StringBuilder("javascript:if(window." + str + "){window." + str + "(");
        if (strArr == null || strArr.length == 0) {
            sb.append(");}");
        } else {
            for (int i = 0; i < strArr.length; i++) {
                if (i == strArr.length - 1) {
                    sb.append(String.format("'%s'", strArr[i]) + ");}");
                } else {
                    sb.append(String.format("'%s'", strArr[i]) + Consistents.SPLIT_DOS);
                }
            }
        }
        f2b.c(TAG, "JsApp---callJsMethod: " + sb.toString());
        WebView webView = getBrowser().getWebView();
        if (webView != null) {
            webView.evaluateJavascript(sb.toString(), null);
        }
    }

    public Browser getBrowser() {
        return this.browser;
    }

    public String getSafeDomain() {
        return this.safeDomain;
    }

    public WebView getWebView() {
        return this.webView;
    }

    public boolean needCheckDomain() {
        return this.needCheckDomain;
    }

    public void onAppCallBack(boolean z, JsonElement jsonElement, String str, String str2) {
        HashMap map = new HashMap();
        map.put("code", Integer.valueOf(z ? 200 : 201));
        map.put("data", jsonElement);
        map.put("type", str);
        map.put("message", str2);
        onAppCallBack(map);
    }

    public abstract JsResult onMethodCall(Context context, String str, String str2);

    public void setBrowser(Browser browser) {
        this.browser = browser;
        this.webView = browser.getWebView();
    }

    @NonNull
    public String toString() {
        return getClass().getSimpleName();
    }

    public IJsExecutor(boolean z) {
        this.needCheckDomain = z;
    }

    public IJsExecutor(String str) {
        this.needCheckDomain = true;
        this.safeDomain = str;
    }

    public void onAppCallBack(Map<String, Object> map) {
        JsonObject asJsonObject = new Gson().toJsonTree(map).getAsJsonObject();
        String str = String.format("javascript:onAppCallBack('%s')", asJsonObject == null ? "" : asJsonObject.toString());
        f2b.c(TAG, "JsApp---onAppCallBack: " + str);
        WebView webView = getBrowser().getWebView();
        if (webView != null) {
            webView.evaluateJavascript(str, null);
        }
    }
}
