package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.page;

import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.page.WatchFaceStoreHomeActivity;
import com.oplus.aiunit.vision.b22;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.lyo;
import com.oplus.aiunit.vision.ozo;
import com.oplus.aiunit.vision.ryo;
import com.oplus.aiunit.vision.xim;

/* loaded from: classes2.dex */
public class WatchFaceStoreHomeActivity extends BaseWatchFaceSyncActivity<lyo, ryo> implements lyo, hgd {
    public Browser o;
    public BrowserView p;
    public ozo q;
    public String r;
    public String s;

    public static /* synthetic */ void Aa(WebView webView) {
        if (webView == null) {
            return;
        }
        webView.setAlpha(1.0f);
        webView.setVisibility(4);
        webView.setVisibility(0);
    }

    private void Ba() {
        if (TextUtils.isEmpty(this.r) || TextUtils.isEmpty(this.s)) {
            return;
        }
        String strF = bm.a().f();
        if (TextUtils.equals(strF, this.s)) {
            return;
        }
        hnp.d("WatchFaceStoreHomeActivity", "[checkRegionChangedAndReload] region changed " + this.s + " -> " + strF + ", reload");
        z4(this.r);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ca, reason: merged with bridge method [inline-methods] */
    public ryo sa() {
        return new ryo();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Browser browser = this.o;
        if (browser != null) {
            browser.notifyThemeChanged(configuration);
        }
        a.m(this).u(configuration);
    }

    public Browser onCreateBrowser(BrowserView browserView) {
        this.q = new ozo();
        return Browser.with(this).setView(browserView).supportDarkMode(!xim.z()).presentation(new b22(this, R$layout.watch_face_fragment_watch_face_store_browser, null)).addJavaScriptInterfaces(this.q).build();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((ryo) this.k).K();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        final WebView webView = this.o.getWebView();
        if (webView != null) {
            webView.onResume();
            webView.post(new Runnable() { // from class: com.oplus.aiunit.vision.oyo
                @Override // java.lang.Runnable
                public final void run() {
                    WatchFaceStoreHomeActivity.Aa(webView);
                }
            });
        }
        Ba();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ozo ozoVar = this.q;
        if (ozoVar != null) {
            ozoVar.E0();
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    public View wa() {
        return View.inflate(this, R$layout.watch_face_fragment_watch_face_store, null);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    public String xa() {
        return getString(R$string.watch_face_center_tab_store);
    }

    @Override // com.oplus.aiunit.vision.lyo
    public void z4(String str) {
        hnp.a("WatchFaceStoreHomeActivity", "[startLoadWebPage] url = " + str);
        this.r = str;
        this.s = bm.a().f();
        this.o.go(str);
    }

    @Override // com.oplus.aiunit.vision.gp9
    public void z6(Bundle bundle) {
        BrowserView browserView = (BrowserView) findViewById(R$id.browserView);
        this.p = browserView;
        this.o = onCreateBrowser(browserView);
    }
}
