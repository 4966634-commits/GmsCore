package com.platform.account.webview.api;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.lm;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mln;
import com.oplus.aiunit.vision.tc8;
import com.oplus.aiunit.vision.ufp;
import com.oplus.aiunit.vision.ug0;
import com.oplus.aiunit.vision.wfp;
import com.platform.account.webview.activity.BaseWebViewActivity;
import com.platform.account.webview.api.config.InitConfig;
import com.platform.account.webview.api.config.WebViewConfig;
import com.platform.account.webview.constant.Constants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Keep
/* loaded from: classes12.dex */
public class WebViewManager {
    private static final String TAG = "WebViewManager";
    private static Map<String, WebViewManager> sInstanceCache = new ConcurrentHashMap();
    private String mBusinessModule;
    private boolean mIsInit = false;

    private WebViewManager(String str) {
        this.mBusinessModule = str;
    }

    public static WebViewManager getInstance(String str) {
        WebViewManager webViewManager;
        WebViewManager webViewManager2 = sInstanceCache.get(str);
        if (webViewManager2 != null) {
            return webViewManager2;
        }
        synchronized (WebViewManager.class) {
            try {
                webViewManager = sInstanceCache.get(str);
                if (webViewManager == null) {
                    webViewManager = new WebViewManager(str);
                    sInstanceCache.put(str, webViewManager);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return webViewManager;
    }

    public String getTraceId(ls9 ls9Var) {
        return getTraceId(ls9Var == null ? null : ls9Var.getActivity());
    }

    public Intent getWebContainerIntent(Context context, Class<? extends BaseWebViewActivity> cls, WebViewConfig webViewConfig, Handler handler, IWebViewCallback iWebViewCallback) {
        if (!this.mIsInit) {
            lm.c(TAG, "getWebContainerIntent, must call init() first");
            return null;
        }
        if (context == null) {
            lm.c(TAG, "getWebContainerIntent, context is null");
            return null;
        }
        if (cls == null) {
            lm.c(TAG, "getWebContainerIntent, clazz is null");
            return null;
        }
        if (webViewConfig == null) {
            lm.c(TAG, "getWebContainerIntent, webview config is null");
            return null;
        }
        Intent intent = new Intent(context, cls);
        WebViewResultReceiver webViewResultReceiver = new WebViewResultReceiver(iWebViewCallback, handler);
        if (webViewConfig.getExtras() != null) {
            intent.putExtras(webViewConfig.getExtras());
        }
        intent.putExtra(Constants.KEY_RESULT_RECEIVER, webViewResultReceiver);
        intent.putExtra(Constants.KEY_WEB_URL, webViewConfig.getUrl());
        intent.putExtra(Constants.KEY_IS_PANEL, webViewConfig.isPanel());
        intent.putExtra(Constants.KEY_TRACE_ID, webViewConfig.getTraceId());
        intent.putExtra(Constants.KEY_BUSINESS_MODULE, this.mBusinessModule);
        return intent;
    }

    public void init(InitConfig initConfig) {
        if (initConfig == null) {
            lm.c(TAG, "init, appConfig is null");
            return;
        }
        ug0.b(this.mBusinessModule, initConfig);
        wfp.g();
        ufp.a.b(initConfig.isDebug());
        tc8.a();
        lm.g(initConfig.getContext());
        this.mIsInit = true;
    }

    public void openWebView(Context context, Class<? extends BaseWebViewActivity> cls, WebViewConfig webViewConfig, Handler handler, IWebViewCallback iWebViewCallback) {
        Intent webContainerIntent = getWebContainerIntent(context, cls, webViewConfig, handler, iWebViewCallback);
        if (webContainerIntent == null) {
            lm.c(TAG, "openWebView, intent from getWebContainerIntent is null");
            return;
        }
        Intent intent = new Intent(webContainerIntent);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        if ((context instanceof Activity) && webViewConfig.isPanel()) {
            ((Activity) context).overridePendingTransition(0, 0);
        }
    }

    public void setBrand(String str) {
        InitConfig initConfigA;
        if (!this.mIsInit) {
            lm.c(TAG, "setBrand, must call init() first");
        } else {
            if (TextUtils.isEmpty(str) || (initConfigA = ug0.a(this.mBusinessModule)) == null) {
                return;
            }
            initConfigA.setBrand(str);
        }
    }

    public void setRegionCode(String str) {
        InitConfig initConfigA;
        if (!this.mIsInit) {
            lm.c(TAG, "setRegionCode, must call init() first");
        } else {
            if (TextUtils.isEmpty(str) || (initConfigA = ug0.a(this.mBusinessModule)) == null) {
                return;
            }
            initConfigA.setRegionCode(str);
        }
    }

    public String getTraceId(Activity activity) {
        return mln.b(activity);
    }
}
