package com.heytap.health.watchpair.watchconnect.pair.pair;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.ur5;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class DeviceNotFindActivity extends BaseActivity {
    public TextView i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public String o;

    private void init() {
        if (((Boolean) ur5.e(this.o).a(new Function1() { // from class: com.oplus.aiunit.vision.r06
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).F7());
            }
        })).booleanValue()) {
            dxg.f("1000118");
        } else {
            dxg.f("610130");
        }
    }

    private void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle(R$string.lib_base_close);
            initToolbar(this.mToolbar, true);
        }
        this.j = (TextView) findViewById(R$id.textview_reason_title);
        this.k = (TextView) findViewById(R$id.textview_reason_1);
        this.i = (TextView) findViewById(R$id.textview_reason_2);
        this.l = (TextView) findViewById(R$id.textview_reason_3);
        this.m = (TextView) findViewById(R$id.textview_reason_4);
        this.n = (TextView) findViewById(R$id.textview_reason_5);
        if (!((Boolean) ur5.e(this.o).a(new Function1() { // from class: com.oplus.aiunit.vision.s06
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).B4());
            }
        })).booleanValue()) {
            this.m.setText(com.heytap.health.watchpair.R$string.oobe_add_device_paired_new);
        }
        ta();
    }

    private void sa() {
    }

    private void ta() {
        if (((Boolean) ur5.e(this.o).a(new Function1() { // from class: com.oplus.aiunit.vision.t06
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).F7());
            }
        })).booleanValue()) {
            return;
        }
        this.j.setText(com.heytap.health.watchpair.R$string.oobe_manual_pair_not_find_reason);
        this.k.setText(com.heytap.health.watchpair.R$string.oobe_manual_pair_not_find_case1);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            this.o = intent.getStringExtra("device_model");
        }
        if (((Boolean) ur5.e(this.o).a(new Function1() { // from class: com.oplus.aiunit.vision.q06
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).F7());
            }
        })).booleanValue()) {
            setContentView(R$layout.activity_band_not_find);
        } else {
            setContentView(R$layout.activity_device_not_find);
        }
        init();
        initView();
        sa();
    }
}
