package com.heytap.health.wallet.web;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.core.webservice.BaseBrowserActivity;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.core.webservice.js.IJsExecutor;
import com.heytap.health.core.webservice.js.JsResult;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.y1b;
import oi.b;

@Route(path = "/main/FullScreenWeb")
/* loaded from: classes10.dex */
public class FullScreenWebActivity extends BaseBrowserActivity {

    @Autowired
    public String i;

    public class a extends IJsExecutor {
        public a() {
        }

        @Override // com.heytap.health.core.webservice.js.IJsExecutor
        public JsResult onMethodCall(Context context, String str, String str2) {
            try {
                if ("onBackPressed".equals(str)) {
                    FullScreenWebActivity.this.onBackPressed();
                    return JsResult.NO_RESULT;
                }
            } catch (Exception e) {
                y1b.c("/main/FullScreenWeb", "catch exception = " + e.getMessage());
            }
            return JsResult.NOT_INVOKED;
        }
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public Browser onCreateBrowser(BrowserView browserView) {
        u1.c().e(this);
        try {
            Intent intent = getIntent();
            if (intent != null) {
                this.i = intent.getStringExtra("webUrl");
            }
        } catch (Exception e) {
            y1b.c("FullScreenWebActivity", Thread.currentThread().getStackTrace()[1].getMethodName() + e.getMessage());
        }
        return Browser.with(this).setView(browserView).theme(1).adoptScreen(true).timeOut(10).whiteList(new String[]{b.d()}).supportZoom(true).supportDarkMode(false).addJavaScriptExecutor(new a()).build();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public void onRequestWindowFeature() {
        super.onRequestWindowFeature();
        requestFullScreenLayout();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public String url() {
        y1b.a("FullScreenWebActivity url = " + this.i);
        return this.i;
    }
}
