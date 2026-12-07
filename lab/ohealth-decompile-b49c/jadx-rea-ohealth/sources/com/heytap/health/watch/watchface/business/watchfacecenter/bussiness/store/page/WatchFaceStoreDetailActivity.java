package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.page;

import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.lyo;
import com.oplus.aiunit.vision.nyo;
import com.oplus.aiunit.vision.ozo;
import com.oplus.aiunit.vision.pzo;
import com.oplus.aiunit.vision.xim;

@Route(path = "/watch_face/main/WatchFaceStoreDetailActivity")
/* loaded from: classes2.dex */
public class WatchFaceStoreDetailActivity extends BaseWatchFaceSyncActivity<lyo, nyo> implements lyo, hgd {
    public Browser o;
    public BrowserView p;
    public boolean q;
    public String r;
    public String s;
    public final Runnable t = new Runnable() { // from class: com.oplus.aiunit.vision.myo
        @Override // java.lang.Runnable
        public final void run() {
            this.i.Ca();
        }
    };

    private void Ba() {
        if (TextUtils.isEmpty(this.r) || TextUtils.isEmpty(this.s)) {
            return;
        }
        String strF = bm.a().f();
        if (TextUtils.equals(strF, this.s)) {
            return;
        }
        hnp.d("WatchFaceStoreDetailActivity", "[checkRegionChangedAndReload] region changed " + this.s + " -> " + strF + ", reload");
        z4(this.r);
    }

    public final void Ca() {
        Browser browser;
        WebView webView;
        if (isFinishing() || isDestroyed() || (browser = this.o) == null || (webView = browser.getWebView()) == null || webView.getParent() == null || !webView.isAttachedToWindow()) {
            return;
        }
        hnp.a("WatchFaceStoreDetailActivity", "[doForceWebViewRedraw]");
        webView.onPause();
        webView.onResume();
        webView.evaluateJavascript("(function(){var e=document.documentElement;e.style.opacity='0.99';requestAnimationFrame(function(){e.style.opacity='';});})();", null);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Da, reason: merged with bridge method [inline-methods] */
    public nyo sa() {
        return new nyo();
    }

    public final void Ea() {
        Browser browser = this.o;
        WebView webView = browser != null ? browser.getWebView() : null;
        if (webView == null) {
            return;
        }
        webView.removeCallbacks(this.t);
        webView.post(this.t);
        webView.postDelayed(this.t, 120L);
    }

    @Override // com.oplus.aiunit.vision.gp9
    public boolean d3() {
        return true;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Browser browser = this.o;
        if (browser != null) {
            browser.notifyThemeChanged(configuration);
        }
    }

    public Browser onCreateBrowser(BrowserView browserView) {
        return Browser.with(this).setView(browserView).supportDarkMode(!xim.z()).presentation(new pzo(this, null)).adoptScreen(true).supportZoom(true).addJavaScriptInterfaces(new ozo()).timeOut(10).build();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Browser browser = this.o;
        WebView webView = browser != null ? browser.getWebView() : null;
        if (webView != null) {
            webView.removeCallbacks(this.t);
        }
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Ba();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        hnp.a("WatchFaceStoreDetailActivity", "[onWindowFocusChanged] hasFocus = " + z);
        super.onWindowFocusChanged(z);
        if (!z) {
            this.q = true;
        } else if (this.q) {
            Ea();
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    public View wa() {
        return View.inflate(this, R$layout.watch_face_fragment_watch_face_store, null);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    public boolean ya() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.lyo
    public void z4(String str) {
        hnp.a("WatchFaceStoreDetailActivity", "[startLoadWebPage] url = " + str);
        this.r = str;
        this.s = bm.a().f();
        Browser browser = this.o;
        if (browser != null) {
            browser.go(str);
        }
    }

    @Override // com.oplus.aiunit.vision.gp9
    public void z6(Bundle bundle) {
        BrowserView browserView = (BrowserView) findViewById(R$id.browserView);
        this.p = browserView;
        this.o = onCreateBrowser(browserView);
    }
}
