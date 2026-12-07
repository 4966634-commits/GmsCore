package com.heytap.health.statement;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.core.webservice.BaseBrowserActivity;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.core.webservice.url.IUrlInterceptor;
import com.heytap.health.international.R;
import com.oplus.aiunit.vision.b6l;
import com.oplus.aiunit.vision.ev9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fd9;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.nrc;
import com.oplus.aiunit.vision.wjd;
import oi.b;

@Route(path = "/app/UserExperiencePlanActivity")
/* loaded from: classes11.dex */
public class UserExperiencePlanActivity extends BaseBrowserActivity implements ev9, wjd {
    public nrc i;

    @Override // com.oplus.aiunit.vision.ev9
    public String B2() {
        return nl0.a(getApplicationContext());
    }

    @Override // com.oplus.aiunit.vision.ev9
    public void V3() {
    }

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
        super.onCreate(bundle);
        this.i = new nrc(this);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public Browser onCreateBrowser(BrowserView browserView) {
        return Browser.with(this).setView(browserView).theme(0).title(R.string.app_user_experience_plan).adoptScreen(true).supportZoom(true).registerUrlInterceptor(new IUrlInterceptor() { // from class: com.oplus.aiunit.vision.f6o
            @Override // com.heytap.health.core.webservice.url.IUrlInterceptor
            public final boolean onIntercept(WebView webView, String str) {
                return this.a.qa(webView, str);
            }
        }).timeOut(10).build();
    }

    public final /* synthetic */ boolean qa(WebView webView, String str) {
        f2b.c("UserExperiencePlanActivity", "url=" + fd9.a(str));
        boolean zH = hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_HAVE_INTERNET, false);
        boolean zH2 = hnh.m(LaunchConstant.OOBE_NAME).h("isHaveInternetForDialog", false);
        if (zH || zH2) {
            b6l.b(this.mContext.getApplicationContext(), 1);
        } else {
            ra(1);
        }
        return true;
    }

    public void ra(int i) {
        this.i.i(this, i);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public String url() {
        return b.g();
    }

    @Override // com.oplus.aiunit.vision.ev9
    public void x9() {
    }
}
