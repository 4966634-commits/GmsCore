package com.heytap.health.core.webservice.js;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import com.heytap.health.core.webservice.Browser;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oi.b;

@JsNameSpace(namespace = "App")
/* loaded from: classes10.dex */
public class JsScheduler {
    private Browser browser;
    private Context context;
    private List<IJsExecutor> jsExecutorList;
    private final String TAG = "JsScheduler";
    private List<IJsExecutor> defaultExecutorList = new ArrayList();
    private String defaultSafeDomain = b.d();

    public JsScheduler(Browser browser, String str, List<Class<? extends IJsExecutor>> list, List<IJsExecutor> list2) {
        this.browser = browser;
        this.context = browser.getWebView().getContext();
        this.jsExecutorList = list2;
        initDefaultExecutorList(list);
    }

    private void initDefaultExecutorList(List<Class<? extends IJsExecutor>> list) {
        if (list != null) {
            Iterator<Class<? extends IJsExecutor>> it = list.iterator();
            while (it.hasNext()) {
                try {
                    this.defaultExecutorList.add(it.next().getConstructor(null).newInstance(null));
                } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                }
            }
        }
    }

    private String logExecutor(List<IJsExecutor> list) {
        if (list == null) {
            return "executor is null";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            sb.append(Consistents.CONTACT_DOS);
        }
        return sb.toString();
    }

    public void addJsExecutor(IJsExecutor iJsExecutor) {
        if (this.jsExecutorList == null) {
            this.jsExecutorList = new ArrayList();
        }
        if (this.jsExecutorList.contains(iJsExecutor)) {
            return;
        }
        this.jsExecutorList.add(iJsExecutor);
    }

    @JavascriptInterface
    public String call(String str, String str2) {
        List<IJsExecutor> list;
        f2b.c("JsScheduler", "JsApp---call: " + str + ", param: " + str2);
        f2b.o("JsScheduler", "now userJsExecutor:" + logExecutor(this.jsExecutorList) + ",default:" + logExecutor(this.defaultExecutorList));
        try {
            String currentUrl = this.browser.getCurrentUrl();
            List<IJsExecutor> list2 = this.jsExecutorList;
            if (list2 != null) {
                for (IJsExecutor iJsExecutor : list2) {
                    iJsExecutor.setBrowser(this.browser);
                    String safeDomain = TextUtils.isEmpty(iJsExecutor.getSafeDomain()) ? this.defaultSafeDomain : iJsExecutor.getSafeDomain();
                    if (!iJsExecutor.needCheckDomain() || Browser.isUrlSameDomain(safeDomain, currentUrl) || URLUtil.isAssetUrl(currentUrl)) {
                        JsResult jsResultOnMethodCall = iJsExecutor.onMethodCall(this.context, str, str2);
                        f2b.c("JsScheduler", "executor:" + iJsExecutor + ",method:" + str + ",result:" + jsResultOnMethodCall);
                        if (jsResultOnMethodCall != null && jsResultOnMethodCall.hasInvoked) {
                            return jsResultOnMethodCall.result;
                        }
                    }
                }
            }
            f2b.o("JsScheduler", "call defaultJsExecutor");
            if ((Browser.isUrlSameDomain(this.defaultSafeDomain, currentUrl) || URLUtil.isAssetUrl(currentUrl)) && (list = this.defaultExecutorList) != null) {
                for (IJsExecutor iJsExecutor2 : list) {
                    iJsExecutor2.setBrowser(this.browser);
                    JsResult jsResultOnMethodCall2 = iJsExecutor2.onMethodCall(this.context, str, str2);
                    f2b.c("JsScheduler", "defaultJs method:" + str + ",jsResult:" + jsResultOnMethodCall2);
                    if (jsResultOnMethodCall2 != null && jsResultOnMethodCall2.hasInvoked) {
                        return jsResultOnMethodCall2.result;
                    }
                }
            }
        } catch (Exception e) {
            f2b.c("JsScheduler", "Exception: " + e.getMessage());
        }
        return JsResult.NOT_SUPPORT.getResult();
    }

    public void setDefaultSafeDomain(String str) {
        this.defaultSafeDomain = str;
    }
}
