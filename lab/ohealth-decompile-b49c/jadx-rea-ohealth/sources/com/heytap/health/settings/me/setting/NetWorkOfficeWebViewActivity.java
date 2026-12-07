package com.heytap.health.settings.me.setting;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.core.webservice.BaseBrowserActivity;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.core.webservice.js.function.JsLocale;
import com.oplus.aiunit.vision.f2b;

@Route(path = "/settings/NetWorkOfficeWebViewActivity")
/* loaded from: classes11.dex */
public class NetWorkOfficeWebViewActivity extends BaseBrowserActivity {
    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public Browser onCreateBrowser(BrowserView browserView) {
        String stringExtra = getIntent().getStringExtra(DBHealthReviewPlan.TITLE);
        return Browser.with(this).setView(browserView).theme(getIntent().getIntExtra("theme", 0)).title(stringExtra).adoptScreen(getIntent().hasExtra("adoptScreen") ? getIntent().getBooleanExtra("adoptScreen", true) : true).supportZoom(true).supportDarkMode(getIntent().hasExtra("supportDarkMode") ? getIntent().getBooleanExtra("supportDarkMode", false) : false).timeOut(10).whiteList(getIntent().getStringArrayExtra("whitelist")).addJavaScriptInterfaces(new JsLocale(getApplicationContext())).build();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public String url() {
        String stringExtra = getIntent().getStringExtra("website");
        f2b.c("NetWorkOfficeWebView", "titleurl " + stringExtra);
        return stringExtra;
    }
}
