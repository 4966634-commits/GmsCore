package com.heytap.health.core.webservice;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.transition.platform.MaterialContainerTransform;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.webservice.R$id;
import com.heytap.health.webservice.R$layout;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.z61;

/* loaded from: classes10.dex */
public abstract class BaseBrowserActivity extends BaseActivity implements z61 {
    private static boolean isWebviewSupport = true;
    protected Browser mBrowser;
    protected BrowserView mBrowserView;
    private WebView webView;

    static {
        if (WebView.getCurrentWebViewPackage() == null) {
            f2b.g("BaseBrowserActivity", "No WebView installed ");
            isWebviewSupport = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBackPressed$0() {
        if (this.mBrowser.canGoBack()) {
            this.mBrowser.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ MaterialContainerTransform buildTransition(View view, Boolean bool, int i) {
        return super.buildTransition(view, bool, i);
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void changeStatusBarStyle(BaseActivity baseActivity, int i) {
        super.changeStatusBarStyle(baseActivity, i);
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ void configActivityTransition(Activity activity) {
        super.configActivityTransition(activity);
    }

    @Override // com.oplus.aiunit.vision.r31
    public /* bridge */ /* synthetic */ void configDensity(BaseActivity baseActivity) {
        super.configDensity(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.u31
    public /* bridge */ /* synthetic */ void configOrientationByScreen(BaseActivity baseActivity) {
        super.configOrientationByScreen(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void configStatusBar(BaseActivity baseActivity) {
        super.configStatusBar(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ boolean enableCardTransition() {
        return super.enableCardTransition();
    }

    @Override // android.app.Activity
    public void finish() {
        finishToMoveBack(this);
        super.finish();
    }

    @Override // com.oplus.aiunit.vision.z61
    public /* bridge */ /* synthetic */ void finishToMoveBack(Activity activity) {
        super.finishToMoveBack(activity);
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void fitStatusBar(BaseActivity baseActivity) {
        super.fitStatusBar(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void fitStatusBarColor(BaseActivity baseActivity, boolean z) {
        super.fitStatusBarColor(baseActivity, z);
    }

    public Browser getBrowser() {
        return this.mBrowser;
    }

    public BrowserView getBrowserView() {
        return this.mBrowserView;
    }

    @Override // com.oplus.aiunit.vision.r31
    public /* bridge */ /* synthetic */ Resources getCustomResources(Resources resources, BaseActivity baseActivity) {
        return super.getCustomResources(resources, baseActivity);
    }

    public WebView getWebView() {
        return this.webView;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.w31
    public /* bridge */ /* synthetic */ void initToolbar(BaseActivity baseActivity, COUIToolbar cOUIToolbar, boolean z) {
        super.initToolbar(baseActivity, cOUIToolbar, z);
    }

    @Override // com.oplus.aiunit.vision.r31
    public /* bridge */ /* synthetic */ boolean isDisableDisplayDpiChange() {
        return super.isDisableDisplayDpiChange();
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ boolean isFullScreen() {
        return super.isFullScreen();
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ boolean isFullScreenWithNavigationBar() {
        return super.isFullScreenWithNavigationBar();
    }

    @Override // com.oplus.aiunit.vision.u31
    public /* bridge */ /* synthetic */ boolean isNeedSetLandscape() {
        return super.isNeedSetLandscape();
    }

    @Override // com.oplus.aiunit.vision.u31
    public /* bridge */ /* synthetic */ boolean isNeedSetPortrait() {
        return super.isNeedSetPortrait();
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ boolean isStatusBarLight(BaseActivity baseActivity) {
        return super.isStatusBarLight(baseActivity);
    }

    @LayoutRes
    public int layoutId() {
        return R$layout.lib_core_browser_layout;
    }

    public void load(String str) {
        this.mBrowser.go(str);
    }

    @Override // com.oplus.aiunit.vision.u31
    /* renamed from: observeConfigOrientation */
    public /* bridge */ /* synthetic */ void K4(BaseActivity baseActivity) {
        super.K4(baseActivity);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        getBrowser().onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        f2b.c("BaseBrowserActivity", "onBackPressed");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.q41
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$onBackPressed$0();
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getBrowser().notifyThemeChanged(configuration);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!isWebviewSupport) {
            f2b.g("BaseBrowserActivity", "No WebView installed ");
            finish();
            return;
        }
        try {
            WebView.enableSlowWholeDocumentDraw();
        } catch (Exception e) {
            f2b.h("BaseBrowserActivity", "onCreate " + e.getMessage(), e);
        }
        onRequestWindowFeature();
        setContentView(layoutId());
        onCreateContentView(bundle);
        Browser browserOnCreateBrowser = onCreateBrowser(this.mBrowserView);
        this.mBrowser = browserOnCreateBrowser;
        this.webView = browserOnCreateBrowser.getWebView();
        load(url());
    }

    public abstract Browser onCreateBrowser(BrowserView browserView);

    public void onCreateContentView(Bundle bundle) {
        this.mBrowserView = (BrowserView) findViewById(R$id.browserView);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WebView webView = this.webView;
        if (webView != null) {
            webView.destroy();
            this.webView = null;
        }
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ void onEnterActivityTransitionEnd() {
        super.onEnterActivityTransitionEnd();
    }

    public void onRequestWindowFeature() {
    }

    @Override // com.oplus.aiunit.vision.x31
    public /* bridge */ /* synthetic */ void reportAppStartDeep() {
        super.reportAppStartDeep();
    }

    public void requestFullScreenLayout() {
        getWindow().getDecorView().setSystemUiVisibility(ml0.o(this) ? 1280 : 9216);
        getWindow().setStatusBarColor(0);
    }

    @Override // com.oplus.aiunit.vision.u31
    /* renamed from: setOrientationByScreen */
    public /* bridge */ /* synthetic */ void P3(BaseActivity baseActivity, NearUIConfig.Status status) {
        super.P3(baseActivity, status);
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ void setTransitionTargetView(@NonNull Activity activity, View view) {
        super.setTransitionTargetView(activity, view);
    }

    public abstract String url();

    @Override // com.oplus.aiunit.vision.v31
    public void fitStatusBar(BaseActivity baseActivity, boolean z, boolean z2) {
        Window window = getWindow();
        window.getDecorView().setSystemUiVisibility(z ? 9472 : 1280);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        if (isNavigationBarColorTransparent()) {
            window.setNavigationBarColor(0);
        }
    }
}
