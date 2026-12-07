package com.platform.account.webview.executor.base;

import android.webkit.WebView;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.aiunit.vision.bt9;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ks9;
import com.oplus.aiunit.vision.lm;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.ug0;
import com.platform.account.webview.api.IJsApiInterceptor;
import org.json.JSONObject;

@Keep
/* loaded from: classes12.dex */
public class BaseJsApiExecutor implements ks9 {
    private static final String TAG = "BaseJsApiExecutor";

    @NonNull
    private static String getNonNullMsg(String str) {
        return str == null ? "fail" : str;
    }

    @Override // com.oplus.aiunit.vision.ks9
    public void execute(ls9 ls9Var, a aVar, js9 js9Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (interceptJsApi(ls9Var.getWebView(WebView.class).getUrl(), ls9Var, aVar, js9Var)) {
                lm.c(TAG, "jsapi intercepted");
                throw new Exception("jsapi intercepted");
            }
            if (((mia) getClass().getAnnotation(mia.class)) == null) {
                throw new IllegalArgumentException("this class is not a class for js api!");
            }
            handleJsApi(ls9Var, aVar, js9Var);
        } catch (Exception e) {
            invokeFailed(js9Var, e);
        } finally {
            lm.c(TAG, "JsApiExecutor deltaTime=" + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    public void handleJsApi(ls9 ls9Var, a aVar, js9 js9Var) {
        invokeFailed(js9Var, 5000, "has no suitable interceptor to handle this js api!");
    }

    public boolean interceptJsApi(String str, ls9 ls9Var, a aVar, js9 js9Var) {
        if (!(ls9Var instanceof bt9)) {
            lm.c(TAG, "fragment is not instance of IModule, do not intercept");
            return false;
        }
        String businessModule = ((bt9) ls9Var).getBusinessModule();
        if (ug0.a(businessModule) == null) {
            lm.c(TAG, "appConfig is null, do not intercept");
            return false;
        }
        IJsApiInterceptor jsApiInterceptor = ug0.a(businessModule).getJsApiInterceptor();
        if (jsApiInterceptor != null) {
            return jsApiInterceptor.intercept(str, ls9Var, aVar, js9Var);
        }
        lm.c(TAG, "jsApiInterceptor is null, do not intercept");
        return false;
    }

    public void invokeFailed(js9 js9Var) {
        js9Var.a(3, "fail");
    }

    public void invokeSuccess(js9 js9Var) {
        js9Var.b(new JSONObject());
    }

    public void onFailed(js9 js9Var) {
        js9Var.a(5999, "failed");
    }

    public void onSuccess(js9 js9Var) {
        js9Var.b(new JSONObject());
    }

    public void invokeFailed(js9 js9Var, String str) {
        js9Var.a(3, getNonNullMsg(str));
    }

    public void invokeSuccess(js9 js9Var, @NonNull JSONObject jSONObject) {
        js9Var.b(jSONObject);
    }

    public void onFailed(js9 js9Var, Throwable th) {
        js9Var.a(3, getNonNullMsg(th.getMessage()));
    }

    public void onSuccess(js9 js9Var, @NonNull JSONObject jSONObject) {
        js9Var.b(jSONObject);
    }

    public void invokeFailed(js9 js9Var, int i, String str) {
        js9Var.a(Integer.valueOf(i), getNonNullMsg(str));
    }

    public void onFailed(js9 js9Var, String str) {
        js9Var.a(5999, getNonNullMsg(str));
    }

    public void invokeFailed(js9 js9Var, Throwable th) {
        js9Var.a(3, getNonNullMsg(th.getMessage()));
    }

    public void onFailed(js9 js9Var, int i, String str) {
        js9Var.a(Integer.valueOf(i), getNonNullMsg(str));
    }
}
