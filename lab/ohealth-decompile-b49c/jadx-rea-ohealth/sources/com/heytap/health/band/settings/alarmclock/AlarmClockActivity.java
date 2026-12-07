package com.heytap.health.band.settings.alarmclock;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.band.settings.alarmclock.AlarmClockAdapter;
import com.heytap.health.band.settings.alarmclock.clockdetail.EditAlarmClockActivity;
import com.heytap.health.base.base.BaseActivity;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.gro;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.pz;
import com.oplus.aiunit.vision.uzl;
import java.util.List;

@Route(path = "/band/settings/AlarmClockActivity")
/* loaded from: classes8.dex */
public class AlarmClockActivity extends BaseActivity implements uzl, AlarmClockAdapter.d {
    public AlertDialog i;
    public RecyclerView j;
    public AlarmClockAdapter k;
    public COUILinearLayoutManager l;
    public COUIButton m;
    public View n;

    private void initView() {
        this.n = findViewById(R$id.layout_clock_empty);
        this.j = (RecyclerView) findViewById(R$id.rv_clock);
        AlarmClockAdapter alarmClockAdapter = new AlarmClockAdapter(this);
        this.k = alarmClockAdapter;
        alarmClockAdapter.setOnItemClickListener(this);
        COUILinearLayoutManager cOUILinearLayoutManager = new COUILinearLayoutManager(this.mContext, 1, false);
        this.l = cOUILinearLayoutManager;
        this.j.setLayoutManager(cOUILinearLayoutManager);
        this.j.setAdapter(this.k);
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.band_clock_add);
        this.m = cOUIButton;
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.nz
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.lambda$initView$0(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        startActivityForResult(new Intent(this.mContext, (Class<?>) EditAlarmClockActivity.class), 1001);
    }

    @Override // com.oplus.aiunit.vision.uzl
    public void O2() {
        this.i.dismiss();
        iin.e(this.mContext.getString(R$string.band_settings_toast_disconnected_with_watch));
        i3(pz.i().g());
    }

    @Override // com.heytap.health.band.settings.alarmclock.AlarmClockAdapter.d
    public void a(int i) {
        startActivityForResult(new Intent(this.mContext, (Class<?>) EditAlarmClockActivity.class).putExtra("extra_data", i), 1001);
    }

    @Override // com.oplus.aiunit.vision.uzl
    public void c8(List<AlarmClockBean> list) {
        this.i.dismiss();
        i3(list);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public void i3(List<AlarmClockBean> list) {
        if (this.k == null || list == null || list.isEmpty()) {
            this.j.setVisibility(8);
            this.n.setVisibility(0);
            this.m.setEnabled(true);
        } else {
            this.j.setVisibility(0);
            this.k.w(list);
            this.m.setEnabled(list.size() < 5);
            this.n.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1001 && i2 == -1) {
            i3(pz.i().g());
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.band_alarm_clock);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(com.heytap.health.device_settings.impl.R$string.device_settings_band_settings_clock_title));
        initToolbar(this.mToolbar, true);
        AlertDialog alertDialogA = gro.a(this);
        this.i = alertDialogA;
        ed0.a(alertDialogA);
        initView();
        i3(null);
        pz.i().l();
        pz.i().e(this);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.k.v();
        pz.i().m(this);
    }

    @Override // com.heytap.health.band.settings.alarmclock.AlarmClockAdapter.d
    public void w0(int i, boolean z) {
        if (z) {
            dxg.f("1000801");
        } else {
            dxg.f("1000802");
        }
        pz.i().p(i, z);
    }
}
