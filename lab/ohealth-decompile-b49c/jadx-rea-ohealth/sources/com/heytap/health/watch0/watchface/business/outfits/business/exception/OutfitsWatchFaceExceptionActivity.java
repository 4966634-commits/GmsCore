package com.heytap.health.watch0.watchface.business.outfits.business.exception;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity;
import com.oplus.aiunit.vision.avd;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.yud;
import com.oplus.aiunit.vision.zud;

/* loaded from: classes2.dex */
public class OutfitsWatchFaceExceptionActivity extends BaseWatchFaceActivity<zud, yud> implements zud, hgd {
    public DevicePageLayout k;

    private void ua() {
        u1.c().a("/app/MainActivity").navigation(this);
        finish();
    }

    @Override // com.oplus.aiunit.vision.zud
    public void E() {
        this.k.setCurrentPageType(DevicePageType.DEVICE_SYNC_TIMEOUT);
    }

    @Override // com.oplus.aiunit.vision.zud
    public void H() {
        this.k.setCurrentPageType(DevicePageType.NETWORK_ERROR);
    }

    @Override // com.oplus.aiunit.vision.hgd
    public boolean e3(DevicePageLayout devicePageLayout) {
        ((yud) this.j).p();
        return false;
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.zud
    public void m0() {
        this.k.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_op_activity_outfits_exceptions, null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        ua();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        ua();
        return true;
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void sa(Bundle bundle) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle("");
        initToolbar(this.mToolbar, true);
        DevicePageLayout devicePageLayout = (DevicePageLayout) findViewById(R$id.dpl_layout);
        this.k = devicePageLayout;
        devicePageLayout.setOnRetryListener(this);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    /* renamed from: ta, reason: merged with bridge method [inline-methods] */
    public yud ra() {
        return new avd();
    }
}
