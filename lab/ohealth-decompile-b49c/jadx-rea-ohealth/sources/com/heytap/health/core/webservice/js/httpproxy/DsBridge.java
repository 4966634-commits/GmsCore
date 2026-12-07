package com.heytap.health.core.webservice.js.httpproxy;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.heytap.health.core.webservice.js.JsNameSpace;
import com.oplus.aiunit.vision.f2b;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@JsNameSpace(namespace = "_dsbridge")
/* loaded from: classes10.dex */
public class DsBridge {
    private final String TAG = DsBridge.class.getSimpleName();
    private Map<String, Object> mDSBridgeObjectMap = new HashMap();
    private WebView webView;

    public DsBridge(WebView webView) {
        this.webView = webView;
    }

    private String[] parseNamespace(String str) {
        String strSubstring;
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            strSubstring = str.substring(0, iLastIndexOf);
            str = str.substring(iLastIndexOf + 1);
        } else {
            strSubstring = "";
        }
        return new String[]{strSubstring, str};
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c6  */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String call(String str, String str2) throws JSONException, IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        f2b.c(this.TAG, "call---methodName: " + str + ",argStr: " + str2);
        String[] namespace = parseNamespace(str.trim());
        String str3 = namespace[1];
        Object obj = this.mDSBridgeObjectMap.get(namespace[0]);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", -1);
        } catch (JSONException e) {
            f2b.g(this.TAG, e.getMessage());
        }
        if (obj == null) {
            f2b.c(this.TAG, "Js bridge  called, but can't find a corresponded JavascriptInterface object , please check your code!");
            return jSONObject.toString();
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str2);
            Method method = null;
            final String string = jSONObject2.has("_dscbstub") ? jSONObject2.getString("_dscbstub") : null;
            Object obj2 = jSONObject2.has("data") ? jSONObject2.get("data") : null;
            Class<?> cls = obj.getClass();
            try {
                try {
                    method = cls.getMethod(str3, JSONObject.class, CompletionHandler.class);
                    z = true;
                } catch (Exception unused) {
                    method = cls.getMethod(str3, Object.class);
                    z = false;
                    if (method == null) {
                    }
                }
            } catch (Exception e2) {
                f2b.g(this.TAG, e2.getMessage());
                z = false;
                if (method == null) {
                }
            }
            if (method == null) {
                f2b.c(this.TAG, "Not find method \"" + str3 + "\" implementation! please check if the  signature or namespace of the method is right ");
                return jSONObject.toString();
            }
            method.setAccessible(true);
            try {
                if (z) {
                    method.invoke(obj, obj2, new CompletionHandler<JSONObject>() { // from class: com.heytap.health.core.webservice.js.httpproxy.DsBridge.1
                        private void complete(JSONObject jSONObject3, boolean z2) {
                            try {
                                if (string != null) {
                                    DsBridge.this.webView.evaluateJavascript(String.format("javascript:%s('%s')", string, jSONObject3 == null ? "" : jSONObject3.toString()), null);
                                }
                            } catch (Exception e3) {
                                f2b.g(DsBridge.this.TAG, e3.getMessage());
                            }
                        }

                        @Override // com.heytap.health.core.webservice.js.httpproxy.CompletionHandler
                        public void onProgress(int i) {
                        }

                        @Override // com.heytap.health.core.webservice.js.httpproxy.CompletionHandler
                        public void onCompleted(JSONObject jSONObject3) {
                            complete(jSONObject3, true);
                        }

                        @Override // com.heytap.health.core.webservice.js.httpproxy.CompletionHandler
                        public void onFailed(JSONObject jSONObject3) {
                            complete(jSONObject3, false);
                        }
                    });
                    return jSONObject.toString();
                }
                Object objInvoke = method.invoke(obj, obj2);
                jSONObject.put("code", 0);
                jSONObject.put("data", objInvoke);
                return jSONObject.toString();
            } catch (Exception e3) {
                f2b.g(this.TAG, e3.getMessage());
                f2b.c(this.TAG, String.format("Call failed：The parameter of \"%s\" in Java is invalid.", str3));
                return jSONObject.toString();
            }
        } catch (JSONException e4) {
            f2b.c(this.TAG, String.format("The argument of \"%s\" must be a JSON object string!", str3));
            f2b.g(this.TAG, e4.getMessage());
            return jSONObject.toString();
        }
    }

    public Map<String, Object> getDSBridgeObjectMap() {
        return this.mDSBridgeObjectMap;
    }
}
