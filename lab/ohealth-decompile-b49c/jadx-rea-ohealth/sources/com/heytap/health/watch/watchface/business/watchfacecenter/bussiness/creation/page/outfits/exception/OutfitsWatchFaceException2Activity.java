package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.exception;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vud;
import com.oplus.aiunit.vision.wud;
import com.oplus.aiunit.vision.xud;

/* loaded from: classes2.dex */
public class OutfitsWatchFaceException2Activity extends BaseWatchFaceActivity<wud, vud> implements wud, hgd {
    public DevicePageLayout l;

    @Override // com.oplus.aiunit.vision.wud
    public void E() {
        this.l.setCurrentPageType(DevicePageType.DEVICE_SYNC_TIMEOUT);
    }

    @Override // com.oplus.aiunit.vision.wud
    public void H() {
        this.l.setCurrentPageType(DevicePageType.NETWORK_ERROR);
    }

    @Override // com.oplus.aiunit.vision.hgd
    public boolean e3(DevicePageLayout devicePageLayout) {
        ((vud) this.k).q();
        return false;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.wud
    public void m0() {
        this.l.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_outfits_exceptions, null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        xa();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        xa();
        return true;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle("");
        initToolbar(this.mToolbar, true);
        DevicePageLayout devicePageLayout = (DevicePageLayout) findViewById(R$id.dpl_layout);
        this.l = devicePageLayout;
        devicePageLayout.setOnRetryListener(this);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: wa, reason: merged with bridge method [inline-methods] */
    public vud sa() {
        return new xud();
    }

    public final void xa() {
        u1.c().a("/app/MainActivity").navigation(this);
        finish();
    }
}
