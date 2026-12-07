package com.heytap.health.device.ota.setting;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.device.ota.R$layout;
import com.heytap.health.device.ota.R$string;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.mrd;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.qqc;

/* loaded from: classes10.dex */
public class UnLinkOTASettingActivity extends BaseActivity {
    public boolean i;
    public String j;

    private void initView() {
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        COUISwitch cOUISwitch = (COUISwitch) findViewById(com.heytap.health.device.ota.R$id.cswitch);
        TextView textView = (TextView) findViewById(com.heytap.health.device.ota.R$id.tv_title);
        TextView textView2 = (TextView) findViewById(com.heytap.health.device.ota.R$id.tv_description);
        this.mToolbar.setTitle(R$string.device_ota_update_setting);
        this.mToolbar.setIsTitleCenterStyle(false);
        initToolbar(this.mToolbar, true);
        if (mrd.a(this.j).a5()) {
            textView.setText(R$string.device_ota_auto_update);
            textView2.setText(mrd.a(this.j).A5());
        } else {
            textView.setText(R$string.device_ota_auto_download_title);
            textView2.setText(R$string.device_ota_auto_download_description);
        }
        cOUISwitch.setChecked(this.i);
        cOUISwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.vyn
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.i.qa(compoundButton, z);
            }
        });
    }

    private boolean pa() {
        Intent intent = getIntent();
        if (intent == null) {
            f2b.v("OTASettingActivity", "intent is null, return");
            return false;
        }
        this.i = oea.b(intent, "key_auto_download", false);
        String strH = oea.h(intent, "settingsDeviceMac");
        this.j = strH;
        if (!TextUtils.isEmpty(strH)) {
            return true;
        }
        f2b.v("OTASettingActivity", "mDeviceMac is empty, return");
        return false;
    }

    public static void ra(Activity activity, int i, boolean z, String str) {
        Intent intent = new Intent(activity, (Class<?>) UnLinkOTASettingActivity.class);
        intent.putExtra("key_auto_download", z);
        intent.putExtra("settingsDeviceMac", str);
        activity.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public void finish() {
        Intent intent = new Intent();
        intent.putExtra("key_auto_download", this.i);
        setResult(-1, intent);
        super.finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.device_ota_unlink_setting_activity);
        if (!pa()) {
            finish();
        } else {
            initView();
            qqc.h().c("moduleid", -1);
        }
    }

    public final /* synthetic */ void qa(CompoundButton compoundButton, boolean z) {
        this.i = z;
        qqc.f().a("moduleid", 1).a("element", Integer.valueOf(z ? 1 : 0)).b();
    }
}
