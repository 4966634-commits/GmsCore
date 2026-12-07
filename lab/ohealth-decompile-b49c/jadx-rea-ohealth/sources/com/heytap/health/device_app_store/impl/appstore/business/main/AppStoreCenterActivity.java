package com.heytap.health.device_app_store.impl.appstore.business.main;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.core.webservice.js.CommonExecutor;
import com.heytap.health.core.webservice.js.function.JsDarkMode;
import com.heytap.health.device_app_store.impl.R$layout;
import com.heytap.health.device_app_store.impl.R$string;
import com.heytap.health.device_app_store.impl.appstore.base.BaseWatchAppActivity;
import com.heytap.health.device_app_store.impl.appstore.business.store.js.AppStoreJsInterfaceImpl;
import com.heytap.health.device_app_store.impl.appstore.business.store.js.AppStoreOldJsInterfaceImpl;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$WatchDeviceInfo;
import com.oplus.aiunit.vision.aj0;
import com.oplus.aiunit.vision.cro;
import com.oplus.aiunit.vision.ej0;
import com.oplus.aiunit.vision.gk0;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.pj0;
import com.oplus.aiunit.vision.sj0;
import com.oplus.aiunit.vision.yk0;
import java.io.FileDescriptor;
import java.io.PrintWriter;

@Route(path = "/device_app_store/WatchAppCenterActivity")
/* loaded from: classes10.dex */
public class AppStoreCenterActivity extends BaseWatchAppActivity<pj0, sj0> implements pj0, hgd {
    public COUIToolbar l;
    public DevicePageLayout m;
    public Browser n;
    public BrowserView o;
    public AppStoreJsInterfaceImpl p;

    public final /* synthetic */ void Aa(View view) {
        finish();
    }

    public final /* synthetic */ void Ba(String str) {
        this.n.go(str);
    }

    public final /* synthetic */ void Ca() {
        Ga(true);
        this.m.setCurrentPageType(DevicePageType.NETWORK_ERROR);
        this.n.getPresentation().onReceivedError(this.n, "", -1, null);
    }

    public final /* synthetic */ void Da(DevicePageType devicePageType) {
        Ga(true);
        this.m.setCurrentPageType(devicePageType);
    }

    public final /* synthetic */ void Ea() {
        Ga(false);
        this.n.getPresentation().onPageStart(this.n, "", null);
    }

    public final void Fa(final DevicePageType devicePageType) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.nj0
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Da(devicePageType);
            }
        });
    }

    public final void Ga(boolean z) {
        this.l.setVisibility(z ? 0 : 8);
        this.m.setVisibility(z ? 0 : 8);
        this.o.setVisibility(z ? 8 : 0);
    }

    @Override // com.oplus.aiunit.vision.pj0
    public void M3() {
        Fa(DevicePageType.DEVICE_CONNECT_ERROR);
    }

    @Override // com.oplus.aiunit.vision.pj0
    public void S0() {
        Fa(DevicePageType.DEVICE_SYNC_TIMEOUT);
    }

    @Override // com.oplus.aiunit.vision.pj0
    public void W8(final String str) {
        cro.a("AppStoreCenterActivity", "[startLoadWebPage] url = " + str);
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.lj0
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ba(str);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pj0
    public void c() {
        Fa(ej0.a(lo4.managerApi.getCurrentConnectId()).a());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void dump(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        WatchAppProto$WatchDeviceInfo watchAppProto$WatchDeviceInfoF;
        if (ml0.s() || (watchAppProto$WatchDeviceInfoF = gk0.d().f()) == null) {
            return;
        }
        printWriter.println("FirmwareId:" + watchAppProto$WatchDeviceInfoF.getFirmwareId());
        printWriter.println("Channel:" + watchAppProto$WatchDeviceInfoF.getChannel());
        printWriter.println("ColorOsVersion:" + watchAppProto$WatchDeviceInfoF.getColorOsVersion());
        printWriter.println("Locale:" + watchAppProto$WatchDeviceInfoF.getLocale());
        printWriter.println("StoreVersion:" + watchAppProto$WatchDeviceInfoF.getStoreVersion());
        printWriter.println("UA:" + watchAppProto$WatchDeviceInfoF.getUa());
        printWriter.println("UniqueId:" + watchAppProto$WatchDeviceInfoF.getUniqueId());
    }

    @Override // com.oplus.aiunit.vision.pj0
    public void e0() {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.mj0
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ca();
            }
        });
    }

    @Override // com.oplus.aiunit.vision.hgd
    public boolean e3(DevicePageLayout devicePageLayout) {
        ((sj0) this.k).f(null);
        return false;
    }

    @Override // com.oplus.aiunit.vision.ep9
    public void h() {
        Ga(false);
    }

    @Override // com.heytap.health.device_app_store.impl.appstore.base.BaseWatchAppActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ep9
    public void l() {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.jj0
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ea();
            }
        });
    }

    @Override // com.heytap.health.device_app_store.impl.appstore.base.BaseWatchAppActivity
    public int oa() {
        return R$layout.watch_app_main_page_store;
    }

    @Override // com.heytap.health.device_app_store.impl.appstore.base.BaseWatchAppActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public Browser onCreateBrowser(BrowserView browserView) {
        this.p = new AppStoreJsInterfaceImpl(this);
        return Browser.with(this).setView(browserView).supportDarkMode(false).presentation(new yk0(this, getString(R$string.watch_app_store_title))).addJavaScriptExecutor(new CommonExecutor()).addJavaScriptExecutor(this.p).addJavaScriptExecutor(new AppStoreOldJsInterfaceImpl()).addJavaScriptInterfaces(new JsDarkMode()).build();
    }

    @Override // com.heytap.health.device_app_store.impl.appstore.base.BaseWatchAppActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        AppStoreJsInterfaceImpl appStoreJsInterfaceImpl = this.p;
        if (appStoreJsInterfaceImpl != null) {
            appStoreJsInterfaceImpl.release();
            this.p = null;
        }
        super.onDestroy();
        ((sj0) this.k).s();
        aj0.n().F(this);
    }

    @Override // com.heytap.health.device_app_store.impl.appstore.base.BaseWatchAppActivity
    public void sa(Bundle bundle) {
        this.l = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.m = (DevicePageLayout) findViewById(com.heytap.health.device_app_store.impl.R$id.dpl_layout);
        za(this.l, getString(R$string.watch_app_store_title));
        this.m.setOnRetryListener(this);
        this.m.setCurrentPageType(DevicePageType.NORMAL);
        BrowserView browserView = (BrowserView) findViewById(com.heytap.health.device_app_store.impl.R$id.browserView);
        this.o = browserView;
        this.n = onCreateBrowser(browserView);
        if (ml0.s()) {
            return;
        }
        this.n.getWebView().getSettings().setMixedContentMode(2);
    }

    @Override // com.oplus.aiunit.vision.pj0
    public void u7(int i) {
        cro.a("AppStoreCenterActivity", "[setWebJsScreenType] screenType = " + i);
        AppStoreJsInterfaceImpl appStoreJsInterfaceImpl = this.p;
        if (appStoreJsInterfaceImpl != null) {
            appStoreJsInterfaceImpl.setScreenType(i);
        }
    }

    @Override // com.heytap.health.device_app_store.impl.appstore.base.BaseWatchAppActivity
    /* renamed from: ya, reason: merged with bridge method [inline-methods] */
    public sj0 ra() {
        return new sj0();
    }

    public final void za(COUIToolbar cOUIToolbar, String str) {
        if (TextUtils.isEmpty(str)) {
            str = " ";
        }
        cOUIToolbar.setTitle(str);
        setSupportActionBar(cOUIToolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        cOUIToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kj0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Aa(view);
            }
        });
    }
}
