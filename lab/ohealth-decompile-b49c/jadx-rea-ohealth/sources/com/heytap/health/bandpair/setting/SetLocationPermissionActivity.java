package com.heytap.health.bandpair.setting;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.setting.BaseOobeWatchActivity;
import com.heytap.health.watchpair.setting.ui.SetNotificationPermissionActivity;
import com.heytap.health.watchpair.view.WatchView;
import com.heytap.health.watchpair.watchconnect.pair.common.datacommon.HandSettingActivity;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.zde;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes8.dex */
public class SetLocationPermissionActivity extends BaseOobeWatchActivity {

    public class a implements zde.f {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            SetLocationPermissionActivity.this.Fb();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeWatchActivity
    public void Bb(@NonNull WatchView watchView) {
        watchView.getFaceView().setImageResource(R$drawable.ic_oobe_band_location_weather);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeWatchActivity
    public boolean Cb() {
        return true;
    }

    public final void Eb() {
        Intent intent = new Intent(this, (Class<?>) HandSettingActivity.class);
        intent.setFlags(335544320);
        startActivity(intent);
    }

    public final void Fb() {
        if (NotificationListenerUtil.e(this)) {
            gp4.d("SetLocationPermissionActivity", "NotificationListenerEnabled");
            Eb();
        } else {
            gp4.d("SetLocationPermissionActivity", "NotificationListener not Enabled,  show SetNotificationPermisionActivity");
            Intent intent = new Intent(this, (Class<?>) SetNotificationPermissionActivity.class);
            intent.setFlags(335544320);
            startActivity(intent);
        }
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeWatchActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle bundle) {
        super.Ta(bundle);
        this.btn.setText(R$string.oobe_permission_allow);
        this.tvTitle.setText(R$string.oobe_permission_band_location_accept);
        this.tvTitleTip.setText(R$string.oobe_permission_band_location_desc);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
        new zde.d(this, 13).o(new String[]{"android.permission.ACCESS_FINE_LOCATION"}).n(new a()).t();
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Xa() {
        Fb();
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeWatchActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }
}
