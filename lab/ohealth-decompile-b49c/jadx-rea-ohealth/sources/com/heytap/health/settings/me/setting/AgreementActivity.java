package com.heytap.health.settings.me.setting;

import android.content.Context;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.gson.JsonObject;
import com.heytap.health.core.webservice.BaseBrowserActivity;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.core.webservice.js.IJsExecutor;
import com.heytap.health.core.webservice.js.JsResult;
import com.heytap.health.core.webservice.js.function.JsLocale;
import com.heytap.health.settings.R$string;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.v9k;
import com.oplus.aiunit.vision.wjd;
import oi.b;

@Route(path = "/settings/AgreementActivity")
/* loaded from: classes11.dex */
public class AgreementActivity extends BaseBrowserActivity implements wjd {

    public class a extends IJsExecutor {
        public a() {
        }

        @Override // com.heytap.health.core.webservice.js.IJsExecutor
        public JsResult onMethodCall(Context context, String str, String str2) {
            if (!"onFetchData".equals(str)) {
                return JsResult.NOT_INVOKED;
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("packageName", v9k.a().getPackageName());
            jsonObject.addProperty(zzfjs.zzad, bm.a().a());
            return JsResult.result(jsonObject.toString());
        }
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public Browser onCreateBrowser(BrowserView browserView) {
        return Browser.with(this).setView(browserView).theme(0).title(R$string.settings_user_agreement).adoptScreen(true).supportZoom(true).timeOut(10).whiteList(new String[]{oi.b.d()}).addJavaScriptInterfaces(new JsLocale(getApplicationContext())).addJavaScriptExecutor(new a()).build();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public String url() {
        return b.C0645b.c();
    }
}
