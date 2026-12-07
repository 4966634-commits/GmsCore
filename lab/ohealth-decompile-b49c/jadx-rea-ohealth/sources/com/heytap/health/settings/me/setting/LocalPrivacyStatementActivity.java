package com.heytap.health.settings.me.setting;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.core.webservice.BaseBrowserActivity;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.settings.R$string;
import com.oplus.aiunit.vision.f2b;

@Route(path = "/settings/LocalPrivacyStatementActivity")
/* loaded from: classes11.dex */
public class LocalPrivacyStatementActivity extends BaseBrowserActivity {

    @Autowired(name = "statement_type_extra")
    public int i;

    @Autowired(name = "country_code_extra")
    public String j;

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Intent intent = getIntent();
        if (intent != null) {
            if (intent.hasExtra("statement_type_extra")) {
                this.i = intent.getIntExtra("statement_type_extra", 0);
            }
            if (intent.hasExtra("country_code_extra")) {
                this.j = intent.getStringExtra("country_code_extra");
            }
        }
        super.onCreate(bundle);
        f2b.o("LocalPrivacyStat", "LocalPrivacyStatementActivity onCreate mType = " + this.i);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public Browser onCreateBrowser(BrowserView browserView) {
        return Browser.with(this).setView(browserView).adoptScreen(false).title(this.i == 0 ? R$string.settings_user_agreement : R$string.settings_privacy_statement).build();
    }

    public final int pa(RegionUtils.AccountRegion accountRegion) {
        return R$string.settings_local_privacy_policy;
    }

    public final int qa(RegionUtils.AccountRegion accountRegion) {
        return R$string.settings_local_user_agreement;
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public String url() {
        String str;
        String str2 = this.j;
        RegionUtils.AccountRegion accountRegionA = RegionUtils.a(str2);
        f2b.c("LocalPrivacyStat", "LocalPrivacyStatementActivity url country = " + str2);
        if (this.i == 0) {
            str = "file:///android_asset/local_statement/user_agreement/" + getString(qa(accountRegionA));
        } else {
            str = "file:///android_asset/local_statement/privacy_policy/" + getString(pa(accountRegionA));
        }
        f2b.c("LocalPrivacyStat", "LocalPrivacyStatementActivity url url = " + str);
        return str;
    }
}
