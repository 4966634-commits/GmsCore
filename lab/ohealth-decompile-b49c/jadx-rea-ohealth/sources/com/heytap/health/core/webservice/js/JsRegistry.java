package com.heytap.health.core.webservice.js;

import android.annotation.SuppressLint;
import android.webkit.WebView;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.js.function.HeyTapTheme;
import com.heytap.health.core.webservice.js.function.JsDarkMode;
import com.heytap.health.core.webservice.js.function.JsLocale;
import com.heytap.health.core.webservice.js.function.JsLogger;
import com.heytap.health.core.webservice.js.function.JsStatistics;
import com.heytap.health.core.webservice.js.httpproxy.AjaxRouter;
import com.heytap.health.core.webservice.js.httpproxy.DsBridge;
import com.heytap.health.core.webservice.listener.BrowserAttachCallBack;
import com.oplus.aiunit.vision.f2b;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes10.dex */
public class JsRegistry {
    private Browser browser;
    private HeyTapTheme heyTapTheme;
    private WeakReference<WebView> webViewWeakRef;
    private final String TAG = getClass().getName();
    private List<Object> injectJsInterfaceList = new CopyOnWriteArrayList();
    private List<Object> rejectJsInterfaceList = new CopyOnWriteArrayList();
    private JsLogger jsLogger = new JsLogger();

    public JsRegistry(Browser browser) {
        this.browser = browser;
        this.heyTapTheme = new HeyTapTheme(this.browser.getWebView());
        this.webViewWeakRef = new WeakReference<>(this.browser.getWebView());
        enableJsInterface(new JsStatistics(), true);
        enableJsInterface(new JsDarkMode(), true);
        enableJsInterface(new JsLocale(this.browser.getWebView().getContext()), true);
        enableJsInterface(this.heyTapTheme, true);
    }

    private DsBridge buildDsBridge() {
        JsNameSpace jsNameSpace = (JsNameSpace) AjaxRouter.class.getAnnotation(JsNameSpace.class);
        DsBridge dsBridge = new DsBridge(this.webViewWeakRef.get());
        dsBridge.getDSBridgeObjectMap().put(jsNameSpace.namespace(), new AjaxRouter());
        enableJsInterface(dsBridge, true);
        return dsBridge;
    }

    @SuppressLint({"JavascriptInterface"})
    private void enableJsInterface(Object obj, boolean z) {
        JsNameSpace jsNameSpace = (JsNameSpace) obj.getClass().getAnnotation(JsNameSpace.class);
        f2b.c(this.TAG, "JsNameSpace is " + jsNameSpace);
        if (jsNameSpace != null) {
            enableJsInterface(obj, jsNameSpace.namespace(), z);
        }
    }

    public void enableHttpProxy(boolean z) {
        if (z) {
            buildDsBridge();
        }
    }

    public void enableJsLog(boolean z) {
        enableJsInterface(this.jsLogger, z);
    }

    public HeyTapTheme getHeyTapTheme() {
        return this.heyTapTheme;
    }

    public void registerJsInterface(Object obj) {
        enableJsInterface(obj, true);
    }

    public void registerJsInterfaces(List<Object> list) {
        for (Object obj : list) {
            f2b.c(this.TAG, "obj is " + obj.getClass());
            enableJsInterface(obj, true);
        }
    }

    public void unRegisterJsInterface(Object obj) {
        enableJsInterface(obj, false);
    }

    @SuppressLint({"JavascriptInterface"})
    private void enableJsInterface(Object obj, String str, boolean z) {
        WebView webView = this.webViewWeakRef.get();
        if (webView == null) {
            return;
        }
        if (z) {
            if (obj instanceof BrowserAttachCallBack) {
                ((BrowserAttachCallBack) obj).onAttach(this.browser);
            }
            webView.addJavascriptInterface(obj, str);
            if (!this.injectJsInterfaceList.contains(obj)) {
                this.injectJsInterfaceList.add(obj);
            }
            if (this.rejectJsInterfaceList.contains(obj)) {
                this.rejectJsInterfaceList.remove(obj);
                return;
            }
            return;
        }
        webView.removeJavascriptInterface(str);
        if (this.injectJsInterfaceList.contains(obj)) {
            this.injectJsInterfaceList.remove(obj);
        }
        if (this.rejectJsInterfaceList.contains(obj)) {
            return;
        }
        this.rejectJsInterfaceList.add(obj);
    }
}
