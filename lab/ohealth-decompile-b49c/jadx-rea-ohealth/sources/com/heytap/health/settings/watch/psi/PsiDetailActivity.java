package com.heytap.health.settings.watch.psi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.core.webservice.BaseBrowserActivity;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fd9;
import com.platform.account.webview.constant.Constants;

/* loaded from: classes11.dex */
public class PsiDetailActivity extends BaseBrowserActivity {
    public String i;
    public String j;

    public static void pa(Activity activity, String str, String str2) {
        Intent intent = new Intent(activity, (Class<?>) PsiDetailActivity.class);
        intent.putExtra(Constants.KEY_WEB_URL, str);
        intent.putExtra(DBHealthReviewPlan.TITLE, str2);
        activity.startActivity(intent);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.i = getIntent().getStringExtra(Constants.KEY_WEB_URL);
        this.j = getIntent().getStringExtra(DBHealthReviewPlan.TITLE);
        super.onCreate(bundle);
        f2b.c("PsiDetailActivity", "oncreate | mUrl=" + fd9.a(this.i) + " title=" + this.j);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public Browser onCreateBrowser(BrowserView browserView) {
        return Browser.with(this).setView(browserView).theme(0).title(this.j).adoptScreen(true).supportZoom(true).timeOut(10).build();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public String url() {
        return this.i;
    }
}
