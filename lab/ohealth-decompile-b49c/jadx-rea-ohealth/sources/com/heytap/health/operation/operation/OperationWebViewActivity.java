package com.heytap.health.operation.operation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.health.core.webservice.BaseBrowserActivity;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.core.webservice.url.IUrlInterceptor;
import com.heytap.health.operation.operation.OperationWebViewActivity;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.dja;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wdd;
import oi.b;

@Route(path = "/operation/report/OperationWebViewActivity")
/* loaded from: classes10.dex */
public class OperationWebViewActivity extends BaseBrowserActivity {

    @Autowired(name = "actCode")
    public String k;

    @Autowired(name = "parentActCode")
    public String l;

    @Autowired(name = "jumpUrl")
    public String m;
    public String o;
    public final String i = "jumpUrl";
    public final String j = "actType";

    @Autowired(name = "actType")
    public String n = "1";

    public static /* synthetic */ void ra(Object obj) {
    }

    @Override // com.heytap.health.base.base.BaseActivity
    public boolean canBeHorizontal() {
        return !TextUtils.isEmpty(this.m) && this.m.startsWith("ecg/index.html");
    }

    @Override // com.heytap.health.base.base.BaseActivity
    public void changeStatusBarStyle(int i) {
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.oplus.aiunit.vision.y31
    public boolean enableCardTransition() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity
    public void fitStatusBar(boolean z, boolean z2) {
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    @SuppressLint({"AutoDispose"})
    public void load(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        DataSyncOption dataSyncOption = new DataSyncOption();
        dataSyncOption.setSyncDataType(1000);
        dataSyncOption.setSyncAction(0);
        ((wdd) SportHealthDataAPI.getInstance().synCloud(dataSyncOption).D0(mqh.d()).P0(kfh.a(this))).b(new a04() { // from class: com.oplus.aiunit.vision.and
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                OperationWebViewActivity.ra(obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.bnd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                f2b.c("OperationWebViewActivity", "synCloud---throwable: " + ((Throwable) obj).getMessage());
            }
        });
        getBrowser().go(str);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public Browser onCreateBrowser(BrowserView browserView) {
        OperationJsExecutor operationJsExecutor = new OperationJsExecutor(this.n, this.k, this.l);
        getLifecycle().addObserver(operationJsExecutor);
        return Browser.with(this).setView(browserView).theme(1).adoptScreen(true).enableJavaScript(true).supportZoom(false).timeOut(10).enableHttpProxy(true).openJavaScriptLog().supportDarkMode(false).whiteList(new String[]{b.d()}).registerUrlInterceptor(new IUrlInterceptor() { // from class: com.oplus.aiunit.vision.zmd
            @Override // com.heytap.health.core.webservice.url.IUrlInterceptor
            public final boolean onIntercept(WebView webView, String str) {
                return this.a.ta(webView, str);
            }
        }).addJavaScriptExecutor(operationJsExecutor).build();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public void onCreateContentView(Bundle bundle) {
        super.onCreateContentView(bundle);
        u1.c().e(this);
        String strD = b.d();
        String str = strD + this.m;
        if (dja.e(this.m) && dja.d(str, strD)) {
            this.o = str;
        } else {
            f2b.g("OperationWebViewActivity", "Invalid operation jumpUrl");
            finish();
        }
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public void onRequestWindowFeature() {
        super.onRequestWindowFeature();
        requestFullScreenLayout();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ua();
    }

    public void sa(String str, String... strArr) {
        StringBuilder sb = new StringBuilder("javascript:");
        sb.append(str + "(");
        if (strArr == null || strArr.length == 0) {
            sb.append(")");
        } else {
            for (int i = 0; i < strArr.length; i++) {
                if (i == strArr.length - 1) {
                    sb.append(String.format("'%s'", strArr[i]) + ")");
                } else {
                    sb.append(String.format("'%s'", strArr[i]) + Consistents.SPLIT_DOS);
                }
            }
        }
        f2b.c("OperationWebViewActivity", "JsApp---callJsMethod: " + sb.toString());
        WebView webView = getWebView();
        if (webView != null) {
            webView.evaluateJavascript(sb.toString(), null);
        }
    }

    public final /* synthetic */ boolean ta(WebView webView, String str) {
        f2b.c("OperationWebViewActivity", "UrlInterceptor url:" + str);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.startsWith("https://www.oneplus.com/fr/parental-control-compliance/") && !str.startsWith("https://www.oppo.com/fr/parental-control-compliance/") && !str.startsWith("https://jeprotegemonenfant.gouv.fr/")) {
            return false;
        }
        va(this, str);
        return true;
    }

    public final void ua() {
        if (getWebView().getProgress() == 100) {
            sa("onAppForceUpdate", new String[0]);
        }
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public String url() {
        return TextUtils.isEmpty(this.o) ? "" : this.o;
    }

    public final void va(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addFlags(268435456);
        context.startActivity(intent);
    }
}
