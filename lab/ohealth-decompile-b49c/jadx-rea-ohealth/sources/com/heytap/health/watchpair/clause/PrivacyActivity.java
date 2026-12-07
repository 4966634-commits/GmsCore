package com.heytap.health.watchpair.clause;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.heytap.health.core.webservice.BaseBrowserActivity;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.core.webservice.js.function.JsDarkMode;
import com.heytap.health.core.webservice.presentation.NormalPresentation;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watchpair.R$string;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pye;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.wjd;
import com.oplus.aiunit.vision.yb1;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class PrivacyActivity extends BaseBrowserActivity implements wjd {
    public int i;
    public int j;
    public String k;
    public UserDeviceInfo l;

    public class a extends NormalPresentation {
        public a(Context context, String str) {
            super(context, str);
        }

        @Override // com.heytap.health.core.webservice.presentation.NormalPresentation, com.heytap.health.core.webservice.presentation.Presentation, com.heytap.health.core.webservice.listener.OnPageLoadListener
        public void onRefresh(Browser browser) {
            super.onRefresh(browser);
            PrivacyActivity privacyActivity = PrivacyActivity.this;
            privacyActivity.ta(privacyActivity.l);
        }
    }

    public class b extends yb1<com.heytap.health.watchpair.clause.a> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            StringBuilder sb = new StringBuilder();
            sb.append("QueryMachine onFailure:");
            if (str == null) {
                str = "";
            }
            sb.append(str);
            f2b.g("PrivacyActivity", sb.toString());
            PrivacyActivity.this.sa();
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(com.heytap.health.watchpair.clause.a aVar) {
            String str;
            PrivacyActivity.this.E8();
            if (aVar == null || (str = aVar.f) == null) {
                return;
            }
            f2b.c("PrivacyActivity", str);
            PrivacyActivity.this.getBrowser().loadDataWithBaseURL(null, aVar.f, "text/html", "utf-8", null);
        }
    }

    public void E8() {
        if (getBrowser() == null || getBrowser().getPresentation() == null) {
            return;
        }
        getBrowser().getPresentation().onPageFinished(this.mBrowser, "");
    }

    public void Y() {
        if (getBrowser() == null || getBrowser().getPresentation() == null) {
            return;
        }
        getBrowser().getPresentation().onPageStart(this.mBrowser, "", null);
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
        this.i = getIntent().getIntExtra("ContentType", 0);
        this.j = getIntent().getIntExtra("WatchRegion", 0);
        super.onCreate(bundle);
        UserDeviceInfo userDeviceInfoF = lo4.managerApi.f(tq5.a.c);
        this.l = userDeviceInfoF;
        if (userDeviceInfoF == null) {
            f2b.g("PrivacyActivity", "currActiveDevice is null");
            finish();
            return;
        }
        this.k = userDeviceInfoF.getModel();
        f2b.o("PrivacyActivity", "mContentType:" + this.i + " mModel:" + this.k);
        ta(this.l);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public Browser onCreateBrowser(BrowserView browserView) {
        int i = this.i;
        String string = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : getResources().getString(R$string.settings_machine_open_source_statement) : getResources().getString(R$string.settings_open_source_statement) : getResources().getString(R$string.oobe_clause_experience_agreement) : getResources().getString(R$string.oobe_clause_privacy) : getResources().getString(R$string.oobe_clause_user_agreement);
        Browser.Builder builderSupportZoom = Browser.with(this).setView(browserView).title(string).presentation(new a(this, string)).adoptScreen(true).supportZoom(true);
        int i2 = this.i;
        if (i2 == 3 || i2 == 4) {
            builderSupportZoom.addJavaScriptInterfaces(new JsDarkMode()).adoptScreen(false).timeOut(10);
        }
        return builderSupportZoom.build();
    }

    public final String ra(int i) {
        String strU5 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : gjd.c(this.k).U5() : gjd.c(this.k).i3() : gjd.c(this.k).o4() : gjd.a(this.l).F0() : gjd.a(this.l).w0();
        f2b.o("PrivacyActivity", "model:" + this.k + " getLocalHtml | htmlPath=" + strU5);
        return strU5;
    }

    public void sa() {
        E8();
        if (getBrowser() == null || getBrowser().getPresentation() == null) {
            return;
        }
        getBrowser().getPresentation().onReceivedError(this.mBrowser, "", -1, null);
    }

    public final void ta(UserDeviceInfo userDeviceInfo) {
        int i = this.i;
        if ((i != 0 && i != 1 && i != 2) || !((Boolean) ur5.b(userDeviceInfo).a(new Function1() { // from class: com.oplus.aiunit.vision.zxe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).K8());
            }
        })).booleanValue()) {
            load(ra(this.i));
        } else {
            Y();
            pye.c(this, userDeviceInfo.getDeviceType(), userDeviceInfo.getModel(), userDeviceInfo.getDeviceOsVersion(), userDeviceInfo.getFirmwareVersion(), this.i, new b());
        }
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public String url() {
        return null;
    }
}
