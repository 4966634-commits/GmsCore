package com.heytap.health.settings.me.sportpermission;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.gson.JsonObject;
import com.heytap.health.core.webservice.BaseBrowserActivity;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.core.webservice.js.IJsExecutor;
import com.heytap.health.core.webservice.js.JsResult;
import com.heytap.health.core.webservice.js.function.JsDarkMode;
import com.heytap.health.settings.R$string;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.v9k;
import oi.b;

@Route(path = "/settings/SportPermissionActivity")
/* loaded from: classes11.dex */
public class SportPermissionActivity extends BaseBrowserActivity {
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
                SportPermissionActivity.this.onBackPressed();
                return JsResult.NO_RESULT;
            }
            return JsResult.NOT_INVOKED;
        }
    }

    public static void pa(Context context) {
        f2b.c("SportPermissionActivity", TtmlNode.START);
        context.startActivity(new Intent(context, (Class<?>) SportPermissionActivity.class));
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public Browser onCreateBrowser(BrowserView browserView) {
        return Browser.with(this).setView(browserView).adoptScreen(true).timeOut(10).title(R$string.settings_app_guard_setting).theme(1).supportZoom(true).supportDarkMode(false).addJavaScriptInterfaces(new JsDarkMode()).addJavaScriptExecutor(this.i).build();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public String url() {
        return b.d() + "OPPOAppProtectSetting/index.html";
    }
}
