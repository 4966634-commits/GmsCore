package com.heytap.health.device_app_store.impl.appstore.business.detail;

import android.os.Bundle;
import android.view.View;
import com.heytap.health.core.webservice.BaseBrowserActivity;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.device_app_store.impl.appstore.business.store.js.AppStoreJsInterfaceImpl;
import com.oplus.aiunit.vision.aj0;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.yk0;

/* loaded from: classes10.dex */
public class AppStoreDetailActivity extends BaseBrowserActivity {
    public String i;
    public AppStoreJsInterfaceImpl j;

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public Browser onCreateBrowser(BrowserView browserView) {
        this.j = new AppStoreJsInterfaceImpl(this);
        Browser browserBuild = Browser.with(this).setView(browserView).supportDarkMode(false).presentation(new yk0(this, null)).adoptScreen(true).supportZoom(true).addJavaScriptExecutor(this.j).timeOut(10).build();
        if (!ml0.s()) {
            browserBuild.getWebView().getSettings().setMixedContentMode(2);
        }
        return browserBuild;
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public void onCreateContentView(Bundle bundle) {
        super.onCreateContentView(bundle);
        this.i = oea.h(getIntent(), "bundle_url");
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        AppStoreJsInterfaceImpl appStoreJsInterfaceImpl = this.j;
        if (appStoreJsInterfaceImpl != null) {
            appStoreJsInterfaceImpl.release();
            this.j = null;
        }
        super.onDestroy();
        aj0.n().F(this);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public String url() {
        return this.i;
    }
}
