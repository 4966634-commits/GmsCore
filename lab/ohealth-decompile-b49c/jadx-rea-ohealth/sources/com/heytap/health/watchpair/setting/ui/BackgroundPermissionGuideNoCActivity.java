package com.heytap.health.watchpair.setting.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.gson.JsonObject;
import com.heytap.health.core.webservice.BaseBrowserActivity;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.core.webservice.js.IJsExecutor;
import com.heytap.health.core.webservice.js.JsResult;
import com.heytap.health.core.webservice.js.function.JsDarkMode;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.v9k;
import com.oplus.aiunit.vision.zs;
import oi.b;

/* loaded from: classes2.dex */
public class BackgroundPermissionGuideNoCActivity extends BaseBrowserActivity {
    public IJsExecutor i = new a();

    public class a extends IJsExecutor {
        public a() {
        }

        @Override // com.heytap.health.core.webservice.js.IJsExecutor
        public JsResult onMethodCall(Context context, String str, String str2) {
            if ("onFetchData".equals(str)) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("packageName", v9k.a().getPackageName());
                jsonObject.addProperty(zzfjs.zzad, bm.a().a());
                return JsResult.result(jsonObject.toString());
            }
            if ("onBackPressed".equals(str)) {
                BackgroundPermissionGuideNoCActivity.this.qa();
                return JsResult.NO_RESULT;
            }
            return JsResult.NOT_INVOKED;
        }
    }

    public static void ra(Context context) {
        f2b.c("ProtectActivity", TtmlNode.START);
        zs.a(context, new Intent(context, (Class<?>) BackgroundPermissionGuideNoCActivity.class));
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        qa();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public Browser onCreateBrowser(BrowserView browserView) {
        return Browser.with(this).setView(browserView).theme(1).adoptScreen(true).timeOut(10).supportZoom(true).supportDarkMode(false).addJavaScriptInterfaces(new JsDarkMode()).addJavaScriptInterfaces(this.i).build();
    }

    public final void qa() {
        u1.c().a("/app/MainActivity").withFlags(67108864).addFlags(268435456).withBoolean("from_oobe", true).navigation();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public String url() {
        return b.d() + "offline-h5/health_h5/html/OPPOAppProtectSetting.html";
    }
}
