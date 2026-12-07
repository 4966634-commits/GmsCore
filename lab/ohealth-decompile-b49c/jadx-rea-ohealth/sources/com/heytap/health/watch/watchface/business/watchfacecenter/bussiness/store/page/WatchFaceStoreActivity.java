package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.page;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.heytap.health.core.webservice.BaseBrowserActivity;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.ozo;
import com.oplus.aiunit.vision.pzo;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.z9i;

/* loaded from: classes2.dex */
public class WatchFaceStoreActivity extends BaseBrowserActivity {
    public String i;
    public String j;
    public String k;

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, android.app.Activity
    public void finish() {
        if (qa()) {
            getDelegate().setLocalNightMode(-100);
        }
        super.finish();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public void load(String str) {
        this.j = str;
        this.k = bm.a().f();
        super.load(str);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (qa()) {
            getDelegate().setLocalNightMode(2);
        }
        super.onCreate(bundle);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public Browser onCreateBrowser(BrowserView browserView) {
        return Browser.with(this).setView(browserView).supportDarkMode(qa()).presentation(new pzo(this, null)).adoptScreen(true).supportZoom(true).addJavaScriptInterfaces(new ozo()).timeOut(10).build();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public void onCreateContentView(Bundle bundle) {
        super.onCreateContentView(bundle);
        this.i = oea.h(getIntent(), "store_url");
        hnp.a("WatchFaceStoreActivity", "load website " + this.i);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        z9i.a.g();
        super.onPause();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        pa();
        z9i.a.h();
    }

    public final void pa() {
        if (TextUtils.isEmpty(this.j) || TextUtils.isEmpty(this.k)) {
            return;
        }
        String strF = bm.a().f();
        if (TextUtils.equals(strF, this.k)) {
            return;
        }
        hnp.d("WatchFaceStoreActivity", "[checkRegionChangedAndReload] region changed " + this.k + " -> " + strF + ", reload");
        load(this.j);
    }

    public final boolean qa() {
        return !xim.z();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public String url() {
        return this.i;
    }
}
