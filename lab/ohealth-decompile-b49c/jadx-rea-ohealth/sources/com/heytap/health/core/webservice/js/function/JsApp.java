package com.heytap.health.core.webservice.js.function;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.js.JsNameSpace;
import com.heytap.health.core.webservice.listener.BrowserAttachCallBack;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

@JsNameSpace(namespace = "App")
@Keep
@Deprecated
/* loaded from: classes10.dex */
public abstract class JsApp implements BrowserAttachCallBack {
    private static final String JsMethod = "javascript:onAppCallBack('%s','%s')";
    private WeakReference<WebView> webViewRef;
    private final int SUCCESS = 200;
    private final int FAILED = 201;
    private final String TAG = getClass().getName();

    private void evaluateJavascript(String str) {
        WebView webView = getWebView();
        if (webView != null) {
            webView.evaluateJavascript(str, null);
        }
    }

    @JavascriptInterface
    public String call(String str, String str2) {
        f2b.c(this.TAG, "JsApp---call: " + str + ", param: " + str2);
        try {
            return onMethodCall(str, str2);
        } catch (Exception e) {
            f2b.v(this.TAG, "call error " + e.getMessage());
            return null;
        }
    }

    @Deprecated
    public void callJsMethod(String str, String str2) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("data", str2);
        String str3 = String.format(JsMethod, str, jsonObject.toString());
        f2b.c(this.TAG, "JsApp---callJsMethod: " + str3);
        evaluateJavascript(str3);
    }

    @Nullable
    public WebView getWebView() {
        WeakReference<WebView> weakReference = this.webViewRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void onAppCallBack(boolean z, JsonElement jsonElement, String str, String str2) {
        HashMap map = new HashMap();
        map.put("code", Integer.valueOf(z ? 200 : 201));
        map.put("data", jsonElement);
        map.put("type", str);
        map.put("message", str2);
        onAppCallBack(map);
    }

    @Override // com.heytap.health.core.webservice.listener.BrowserAttachCallBack
    public void onAttach(Browser browser) {
        this.webViewRef = new WeakReference<>(browser.getWebView());
    }

    public abstract String onMethodCall(String str, String str2);

    @Deprecated
    public void callJsMethod(String str, JsonElement jsonElement) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("data", jsonElement);
        String str2 = String.format(JsMethod, str, jsonObject.toString());
        f2b.c(this.TAG, "JsApp---callJsMethod: " + str2);
        evaluateJavascript(str2);
    }

    public void onAppCallBack(Map<String, Object> map) {
        onAppCallBack(new Gson().toJsonTree(map).getAsJsonObject());
    }

    public void onAppCallBack(JsonObject jsonObject) {
        String str = String.format("javascript:onAppCallBack('%s')", jsonObject == null ? "" : jsonObject.toString());
        f2b.c(this.TAG, "JsApp---onAppCallBack: " + str);
        evaluateJavascript(str);
    }

    @Deprecated
    public void callJsMethod(String str, String... strArr) {
        StringBuilder sb = new StringBuilder("javascript:if(window." + str + "){window." + str + "(");
        if (strArr != null && strArr.length != 0) {
            for (int i = 0; i < strArr.length; i++) {
                if (i == strArr.length - 1) {
                    sb.append(String.format("'%s'", strArr[i]) + ");}");
                } else {
                    sb.append(String.format("'%s'", strArr[i]) + Consistents.SPLIT_DOS);
                }
            }
        } else {
            sb.append(");}");
        }
        f2b.c(this.TAG, "JsApp---callJsMethod: " + sb.toString());
        WebView webView = getWebView();
        if (webView != null) {
            webView.evaluateJavascript(sb.toString(), null);
        }
    }
}
