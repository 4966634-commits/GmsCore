package com.heytap.health.settings.me.settings2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.heytap.health.core.webservice.BaseBrowserActivity;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.core.webservice.js.function.JsDarkMode;
import com.heytap.health.watchpair.R$string;

/* loaded from: classes11.dex */
public class BlackDuckOpenSourceStatementActivity extends BaseBrowserActivity {
    public static void pa(Context context) {
        context.startActivity(new Intent(context, (Class<?>) BlackDuckOpenSourceStatementActivity.class));
    }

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
        return Browser.with(this).setView(browserView).title(R$string.settings_open_source_statement).addJavaScriptInterfaces(new JsDarkMode()).adoptScreen(false).supportZoom(true).timeOut(10).build();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public String url() {
        return "file:///android_asset/license.txt";
    }
}
