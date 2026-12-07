package com.heytap.health.watch.watchface.base;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.gp9;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.wg1;

/* loaded from: classes2.dex */
public abstract class BaseWatchFaceSyncActivity<V extends gp9, P extends wg1<V>> extends BaseDeviceInfoActivity<V, P> implements gp9, hgd {
    public final String m = getClass().getSimpleName();
    public DevicePageLayout n;

    @Override // com.oplus.aiunit.vision.gp9
    public void S5() {
        za(DevicePageType.NORMAL);
    }

    @Override // com.oplus.aiunit.vision.gp9
    public void X0() {
        za(DevicePageType.DEVICE_CONNECT_ERROR);
    }

    @Override // com.oplus.aiunit.vision.gp9
    public void b3() {
        za(DevicePageType.NETWORK_ERROR);
    }

    @Override // com.oplus.aiunit.vision.gp9
    public void c() {
        za(tkp.a(((wg1) this.k).getDeviceMac()).a());
    }

    @Override // com.oplus.aiunit.vision.hgd
    public boolean e3(DevicePageLayout devicePageLayout) {
        ((wg1) this.k).O(getIntent().getExtras());
        return false;
    }

    @Override // com.oplus.aiunit.vision.gp9
    public void f1() {
        za(DevicePageType.SERVER_INTERNAL_ERROR);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void h() {
        this.n.setCurrentPageType(DevicePageType.NORMAL);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void l() {
        this.n.setLoadingTips(getString(R$string.watch_face_loading));
        this.n.setCurrentPageType(DevicePageType.LOADING);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_base_device_sync, null);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((wg1) this.k).K();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i, @Nullable Bundle bundle) {
        hnp.a(this.m, "startActivityForResult intent " + intent);
        String deviceMac = ((wg1) this.k).getDeviceMac();
        if (deviceMac != null && !TextUtils.equals(intent.getStringExtra("currentMac"), deviceMac)) {
            intent.putExtra("currentMac", deviceMac);
        }
        Proto.DeviceInfo deviceInfoS = ((wg1) this.k).s();
        if (deviceInfoS != null) {
            intent.putExtra("bundle_device_info", deviceInfoS.toByteArray());
        }
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.v_page_select);
        if (!ua() && d3()) {
            linearLayout.setBackgroundColor(getColor(R$color.watch_face_base_black));
        }
        this.mToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        boolean zYa = ya();
        COUIToolbar cOUIToolbar = this.mToolbar;
        if (cOUIToolbar != null && zYa) {
            cOUIToolbar.setTitle(xa());
            initToolbar(this.mToolbar, true);
        } else if (cOUIToolbar != null && !zYa) {
            cOUIToolbar.setVisibility(8);
        }
        DevicePageLayout devicePageLayout = (DevicePageLayout) findViewById(R$id.device_page_layout);
        this.n = devicePageLayout;
        devicePageLayout.setOnRetryListener(this);
        this.n.setCurrentPageType(DevicePageType.NORMAL);
        View viewWa = wa();
        if (viewWa != null) {
            this.n.addView(viewWa);
        }
    }

    @Override // com.oplus.aiunit.vision.gp9
    public void w2() {
        za(DevicePageType.SERVER_INTERNAL_ERROR);
    }

    public abstract View wa();

    public String xa() {
        return "";
    }

    public boolean ya() {
        return true;
    }

    public final void za(DevicePageType devicePageType) {
        DevicePageLayout devicePageLayout = this.n;
        if (devicePageLayout == null || devicePageLayout.getCurrentPageType() == devicePageType) {
            return;
        }
        this.n.setCurrentPageType(devicePageType);
    }
}
