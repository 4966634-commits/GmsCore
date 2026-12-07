package com.heytap.health.core.webservice.js.function;

import android.content.res.Configuration;
import android.provider.Settings;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.heytap.health.core.webservice.js.JsNameSpace;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ml0;
import org.json.JSONException;
import org.json.JSONObject;

@JsNameSpace(namespace = "HeytapTheme")
/* loaded from: classes10.dex */
public class HeyTapTheme {
    private boolean isNightMode;
    private WebView webView;

    public HeyTapTheme(WebView webView) {
        this.webView = webView;
        this.isNightMode = ml0.o(webView.getContext());
    }

    @JavascriptInterface
    public final String getDarkConfiguration() throws JSONException {
        float f = Settings.Global.getFloat(jf8.a().getContentResolver(), "DarkMode_DialogBgMaxL", -1.0f);
        float f2 = Settings.Global.getFloat(jf8.a().getContentResolver(), "DarkMode_BackgroundMaxL", -1.0f);
        float f3 = Settings.Global.getFloat(jf8.a().getContentResolver(), "DarkMode_ForegroundMinL", -1.0f);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("darkModeBackground", f2);
            jSONObject.put("darkModeForeground", f3);
            jSONObject.put("dialogBackground", f);
            return jSONObject.toString();
        } catch (JSONException e) {
            f2b.c("HeyTapTheme", e.getMessage());
            return null;
        }
    }

    @JavascriptInterface
    public final boolean isNight() {
        return ml0.o(jf8.a());
    }

    public void notifyThemeChanged(@NonNull Configuration configuration) {
        boolean z = 32 == (configuration.uiMode & 48);
        if (z == this.isNightMode) {
            this.webView.evaluateJavascript("javascript:if(window.refreshNightMode){window.refreshNightMode();}", null);
            return;
        }
        if (z) {
            this.webView.evaluateJavascript("javascript:if(window.applyNightMode){window.applyNightMode();}", null);
        } else {
            this.webView.evaluateJavascript("javascript:if(window.removeNightMode){window.removeNightMode();}", null);
        }
        this.isNightMode = z;
    }
}
