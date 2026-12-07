package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.config.AcOpenCoreConfig;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.accountsdk.open.core.web.AcOpenWebActivity;
import com.platform.account.webview.api.IJsApiInterceptor;
import com.platform.account.webview.api.IWebViewCallback;
import com.platform.account.webview.api.WebViewManager;
import com.platform.account.webview.api.config.InitConfig;
import com.platform.account.webview.api.config.WebViewConfig;
import com.platform.usercenter.account.ams.ipc.AcAuthResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class di {
    public static final String d = "di";
    public static volatile di e;
    public Context a;
    public final ConcurrentHashMap<String, o9<AcSdkNetResponse<AcAuthResponse, Object>>> b = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, List<String>> c = new ConcurrentHashMap<>();

    public di(Context context) {
        h(context);
    }

    public static /* synthetic */ boolean a(String str, ls9 ls9Var, com.heytap.webview.extension.jsapi.a aVar, js9 js9Var) {
        return !ei.c(str);
    }

    public static di f(Context context) {
        if (e == null) {
            synchronized (di.class) {
                try {
                    if (e == null) {
                        e = new di(context);
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public static void k(String str, String str2) {
        InitConfig initConfigA = ug0.a(TtmlNode.TEXT_EMPHASIS_MARK_OPEN);
        if (initConfigA == null) {
            return;
        }
        initConfigA.setRegionCode(str2);
        initConfigA.setBrand(str);
        ug0.b(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, initConfigA);
    }

    public void c(String str, String str2) {
        List<String> arrayList = this.c.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(str2);
        this.c.put(str, arrayList);
    }

    public void d(String str, o9<AcSdkNetResponse<AcAuthResponse, Object>> o9Var) {
        this.b.putIfAbsent(str, o9Var);
    }

    public boolean e(AcOpenCoreSourceInfo acOpenCoreSourceInfo) {
        try {
            if (this.c.isEmpty()) {
                AcLogUtil.i(d, "dispatchNativeLoginSuccessCallbacks no pending loginPageMap, traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
                return true;
            }
            Iterator it = new ArrayList(this.c.entrySet()).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                List<String> list = (List) entry.getValue();
                if (list != null && this.c.containsKey(str)) {
                    AcLogUtil.i(d, "dispatchNativeLoginSuccessCallbacks bizId=" + str + " traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
                    j(str, list, AcSdkNetResponse.createSuccess(null), acOpenCoreSourceInfo);
                }
            }
            return true;
        } catch (Exception e2) {
            AcLogUtil.e(d, "dispatchNativeLoginSuccessCallbacks exception traceId=" + acOpenCoreSourceInfo.getAppTraceId() + " " + e2.getMessage(), true);
            return false;
        }
    }

    public Intent g(String str, String str2, WebViewConfig webViewConfig, Handler handler, IWebViewCallback iWebViewCallback) {
        Intent webContainerIntent = WebViewManager.getInstance(TtmlNode.TEXT_EMPHASIS_MARK_OPEN).getWebContainerIntent(this.a, AcOpenWebActivity.class, webViewConfig, handler, iWebViewCallback);
        if (webViewConfig != null && !TextUtils.isEmpty(webViewConfig.getUrl())) {
            webViewConfig.setUrl(webViewConfig.getUrl() + String.format("?%s=%s&%s=%s", "appId", str, "traceId", str2));
        }
        webContainerIntent.putExtra("appId", str);
        return webContainerIntent;
    }

    public final void h(Context context) {
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        if (applicationContext == null) {
            return;
        }
        AcLogUtil.i(d, "init...", true);
        final AcOpenCoreConfig acOpenCoreConfigA = bd.c().a();
        if (acOpenCoreConfigA != null) {
            WebViewManager.getInstance(TtmlNode.TEXT_EMPHASIS_MARK_OPEN).init(new InitConfig.Builder(context).setIsOpenSdk(true).setBrand(acOpenCoreConfigA.getBrand()).setRegionCode(acOpenCoreConfigA.getCountry()).setIsDebug(false).setJsApiInterceptor(new IJsApiInterceptor() { // from class: com.oplus.aiunit.vision.bi
                @Override // com.platform.account.webview.api.IJsApiInterceptor
                public final boolean intercept(String str, ls9 ls9Var, com.heytap.webview.extension.jsapi.a aVar, js9 js9Var) {
                    return di.a(str, ls9Var, aVar, js9Var);
                }
            }).addExtUserAgent(nd.c + u9.A()).addExtUserAgent("AcLegacyLanguageTag/" + Locale.getDefault().toLanguageTag()).addExtUserAgent("AcLanguageTag/" + Locale.getDefault().getLanguage()).addExtUserAgent("deviceType/ANDROID").build());
            sc8.a();
            zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.ci
                @Override // java.lang.Runnable
                public final void run() {
                    ei.d(this.i.a, acOpenCoreConfigA.getAppI());
                }
            });
        }
        String strD = qc.d(this.a);
        if (TextUtils.isEmpty(strD) || strD.equals(this.a.getPackageName())) {
            return;
        }
        WebView.setDataDirectorySuffix(strD);
    }

    public void i(String str, String str2, AcSdkNetResponse<AcAuthResponse, Object> acSdkNetResponse) {
        o9<AcSdkNetResponse<AcAuthResponse, Object>> o9VarRemove = this.b.remove(str2);
        if (o9VarRemove == null) {
            AcLogUtil.e(d, "invoke callback but callback is null");
            return;
        }
        o9VarRemove.call(acSdkNetResponse);
        List<String> list = this.c.get(str);
        if (list == null) {
            AcLogUtil.e(d, "remove traceList but traceList = null");
            return;
        }
        list.remove(str2);
        if (list.isEmpty()) {
            this.c.remove(str);
        }
    }

    public final void j(String str, List<String> list, AcSdkNetResponse<AcAuthResponse, Object> acSdkNetResponse, AcOpenCoreSourceInfo acOpenCoreSourceInfo) {
        for (String str2 : list) {
            AcLogUtil.i(d, "callback invoke for bizid = " + str + acOpenCoreSourceInfo.getAppTraceId(), true);
            o9<AcSdkNetResponse<AcAuthResponse, Object>> o9VarRemove = this.b.remove(str2);
            if (o9VarRemove != null) {
                o9VarRemove.call(acSdkNetResponse);
            }
        }
        this.c.remove(str);
    }
}
