package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.heytap.health.base.base.ToolbarActivity;
import com.heytap.health.device.entity.DeviceParam;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.ui.widget.listselector.BaseSelectPicker;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.wrc;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class SHSettingBaseActivity extends ToolbarActivity {
    public DeviceParam k;
    public SHSettingViewModel l;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xa(SportHealthSetting sportHealthSetting) {
        f2b.o("SHSettingBaseActivity", "DataSetChanged");
        za(sportHealthSetting);
    }

    public void Aa(int i, BaseSelectPicker baseSelectPicker, COUIBottomSheetDialog cOUIBottomSheetDialog) {
    }

    public void Ba(int i) {
        f2b.o("SHSettingBaseActivity", "showSetFailToast code =" + i);
        if (i == 0) {
            return;
        }
        iin.e(getString(ua().t(i)));
    }

    @Override // com.heytap.health.base.base.ToolbarActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ta();
        ua();
        this.l.y().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.egh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.xa((SportHealthSetting) obj);
            }
        });
    }

    public DeviceParam ta() {
        if (this.k == null) {
            try {
                DeviceParam deviceParam = (DeviceParam) getIntent().getParcelableExtra("setting_device_params");
                this.k = deviceParam;
                if (deviceParam == null) {
                    String stringExtra = getIntent().getStringExtra("currentMac");
                    String stringExtra2 = getIntent().getStringExtra("model");
                    String stringExtra3 = getIntent().getStringExtra("softVersion");
                    if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(stringExtra2) || TextUtils.isEmpty(stringExtra3)) {
                        throw new IllegalArgumentException("Setting page need device params, mac=" + d7b.a(stringExtra) + " model=" + stringExtra2 + "  version=" + stringExtra3);
                    }
                    DeviceParam deviceParam2 = new DeviceParam();
                    this.k = deviceParam2;
                    deviceParam2.deviceMac = stringExtra;
                    deviceParam2.deviceModel = stringExtra2;
                    deviceParam2.deviceVersion = stringExtra3;
                }
            } catch (IllegalArgumentException e) {
                f2b.f(e.getMessage());
            }
        }
        f2b.c("SHSettingBaseActivity", "Device params=" + this.k);
        return this.k;
    }

    public SHSettingViewModel ua() {
        if (this.l == null) {
            SHSettingViewModel sHSettingViewModel = (SHSettingViewModel) ViewModelProviders.of(this).get(SHSettingViewModel.class);
            this.l = sHSettingViewModel;
            sHSettingViewModel.z(ta());
            this.l.E();
        }
        return this.l;
    }

    public boolean va() {
        return ((Boolean) ur5.d(this.k.deviceMac).a(new Function1() { // from class: com.oplus.aiunit.vision.ggh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).F7());
            }
        })).booleanValue();
    }

    public boolean wa() {
        return ((Boolean) ur5.d(this.k.deviceMac).a(new Function1() { // from class: com.oplus.aiunit.vision.fgh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).R7());
            }
        })).booleanValue();
    }

    public boolean ya() {
        return (nl0.f() || wrc.f(this)) ? false : true;
    }

    public void za(SportHealthSetting sportHealthSetting) {
    }
}
