package com.heytap.health.settings.watch.psi;

import android.content.Context;
import android.view.View;
import com.heytap.health.core.webservice.BaseBrowserActivity;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.core.webservice.js.IJsExecutor;
import com.heytap.health.core.webservice.js.JsResult;
import com.heytap.health.core.webservice.js.function.JsDarkMode;
import com.heytap.health.settings.R$string;
import com.oplus.aiunit.vision.f2b;
import oi.b;

/* loaded from: classes11.dex */
public class UserManaulActivity extends BaseBrowserActivity {

    public class a extends IJsExecutor {
        public a() {
        }

        @Override // com.heytap.health.core.webservice.js.IJsExecutor
        public JsResult onMethodCall(Context context, String str, String str2) {
            f2b.o("UserManaulActivity", "onMethodCall | method=" + str);
            if (!"onBackPressed".equals(str)) {
                return JsResult.NOT_INVOKED;
            }
            UserManaulActivity.this.onBackPressed();
            return JsResult.NO_RESULT;
        }
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public Browser onCreateBrowser(BrowserView browserView) {
        return Browser.with(this).setView(browserView).theme(1).title(R$string.settings_user_manual).addJavaScriptInterfaces(new JsDarkMode()).addJavaScriptExecutor(new a()).adoptScreen(true).supportZoom(true).timeOut(10).build();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public String url() {
        return b.d() + "offline-h5/watchusermanual/html/index.html";
    }
}
