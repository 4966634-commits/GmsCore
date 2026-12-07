package com.heytap.health.device_app_store.impl.appstore.business.store.js;

import android.content.Context;
import android.webkit.WebView;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.core.webservice.js.IJsExecutor;
import com.heytap.health.core.webservice.js.JsResult;
import com.heytap.health.device_app_store.impl.appstore.bean.WaBaseCallBackBean;
import com.oplus.aiunit.vision.cro;
import com.oplus.aiunit.vision.ij0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes10.dex */
public abstract class AbsJsInterface extends IJsExecutor {
    public static final String TAG = "AbsJsInterface";

    public AbsJsInterface(String str) {
        super(str);
    }

    public <T> void callbackToJs(String str, int i, T t) {
        callbackToJs(str, i, t, false);
    }

    public void finishActivity() {
        WebView webView = getWebView();
        if (webView != null) {
            Context context = webView.getContext();
            if (context instanceof BaseActivity) {
                ((BaseActivity) context).finish();
            }
        }
    }

    public String getCallBackName(JsonObject jsonObject) {
        return jsonObject.get("callback").getAsString();
    }

    public abstract Object getChildInstance();

    @NotNull
    public Map<String, Object> jsonToMap(JsonObject jsonObject) {
        HashMap map = new HashMap();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            if (value != null) {
                map.put(key, value.getAsString());
            }
        }
        return map;
    }

    @Override // com.heytap.health.core.webservice.js.IJsExecutor
    public JsResult onMethodCall(Context context, String str, String str2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        cro.a(TAG, "[onMethodCall] methodName: " + str + ",param: " + str2);
        try {
            JsonObject jsonObject = (JsonObject) new Gson().fromJson(str2, JsonObject.class);
            Object childInstance = getChildInstance();
            Method declaredMethod = childInstance.getClass().getDeclaredMethod(str, JsonObject.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(childInstance, jsonObject);
            return JsResult.NO_RESULT;
        } catch (NoSuchMethodException unused) {
            cro.b(TAG, "[onMethodCall] No have implement method: " + str + "(JsonObject jo).");
            return JsResult.NOT_INVOKED;
        } catch (Exception e) {
            cro.b(TAG, "[onMethodCall] Exception " + e);
            return JsResult.NOT_INVOKED;
        }
    }

    public <T> void callbackToJs(String str, int i, T t, boolean z) {
        WaBaseCallBackBean waBaseCallBackBean = new WaBaseCallBackBean();
        waBaseCallBackBean.setCode(i);
        waBaseCallBackBean.setData(t);
        ij0.c(this, str, new Gson().toJson(waBaseCallBackBean), z);
    }
}
