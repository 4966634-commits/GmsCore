package com.heytap.health.band.settings.update;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.band.R$drawable;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.band.bean.DeviceVersionBean;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.base.view.processbuttonview.ProgressView;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.agi;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.ed7;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g3o;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.j66;
import com.oplus.aiunit.vision.lx5;
import com.oplus.aiunit.vision.m2o;
import com.oplus.aiunit.vision.v11;
import com.oplus.aiunit.vision.w06;
import heytap.health.device.protocol.ota.OTAProto$Ota;

@Route(path = "/band/DeviceUpdateActivity")
/* loaded from: classes8.dex */
public class DeviceUpdateActivity extends BaseActivity implements w06 {
    public View A;
    public ImageView i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public ProgressView o;
    public DeviceVersionBean p;
    public View q;
    public ImageView r;
    public COUISwitch s;
    public Bundle t;
    public String u;
    public g3o x;
    public boolean y;
    public boolean z;
    public float v = 25.0f;
    public float w = 75.0f;
    public j66 B = new a();
    public m2o C = new b();

    public class a implements j66 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.j66
        public void a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, DeviceVersionBean deviceVersionBean) {
            if (dMProto$ConnectDeviceInfo != null) {
                DeviceUpdateActivity.this.k.setVisibility(0);
                DeviceUpdateActivity.this.m.setVisibility(0);
                DeviceUpdateActivity.this.k.setText(String.format(ed7.c(R$string.band_cur_newversion), lx5.B(dMProto$ConnectDeviceInfo.getDeviceSoftVersion())));
                DeviceUpdateActivity.this.m.setText("");
            } else {
                iin.e(ed7.c(R$string.band_device_info_error));
            }
            DeviceUpdateActivity.this.j.setVisibility(0);
            DeviceUpdateActivity.this.A.setVisibility(0);
            if (deviceVersionBean == null) {
                DeviceUpdateActivity.this.q.setVisibility(8);
                DeviceUpdateActivity.this.j.setText(R$string.band_version_isnew);
                DeviceUpdateActivity.this.o.setVisibility(8);
                return;
            }
            DeviceUpdateActivity.this.p = deviceVersionBean;
            DeviceUpdateActivity.this.j.setText(R$string.band_find_newversion);
            DeviceUpdateActivity.this.o.setVisibility(0);
            DeviceUpdateActivity.this.q.setVisibility(0);
            DeviceUpdateActivity.this.l.setText(ed7.c(R$string.band_new_version) + deviceVersionBean.shortVersion);
            DeviceUpdateActivity.this.m.setText(deviceVersionBean.summary);
            lx5.z(DeviceUpdateActivity.this.u).Q();
        }
    }

    public class b implements m2o {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.m2o
        public void a(float f) {
            DeviceUpdateActivity.this.Oa(Float.valueOf(f));
        }

        @Override // com.oplus.aiunit.vision.m2o
        public void b(float f) {
            DeviceUpdateActivity.this.Na(Float.valueOf(f));
        }
    }

    public class c implements COUISwitch.d {
        public c() {
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            dxg.f(!DeviceUpdateActivity.this.x.b() ? "1001000" : "1001001");
            DeviceUpdateActivity.this.Ha(!r1.x.b());
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    public class d extends agi {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.agi
        public void a(View view) {
            if (DeviceUpdateActivity.this.y) {
                DeviceUpdateActivity.this.Ma();
                return;
            }
            if (!DeviceUpdateActivity.this.x.a() || DeviceUpdateActivity.this.x.b()) {
                dxg.f("1001005");
                DeviceUpdateActivity.this.Pa();
            } else {
                DeviceUpdateActivity.this.Ja();
                DeviceUpdateActivity.this.x.f(false);
                DeviceUpdateActivity.this.x.d();
            }
        }
    }

    public class e implements Runnable {

        public class a implements v11.f {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.v11.f
            public void a(String str) {
                DeviceUpdateActivity deviceUpdateActivity = DeviceUpdateActivity.this;
                v11.t(deviceUpdateActivity, str, deviceUpdateActivity.r);
            }
        }

        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DeviceUpdateActivity deviceUpdateActivity = DeviceUpdateActivity.this;
            v11.f(deviceUpdateActivity, deviceUpdateActivity.u, new a());
        }
    }

    public class f implements DialogInterface.OnClickListener {
        public f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            DeviceUpdateActivity.this.o.setState(0);
            DeviceUpdateActivity.this.o.f(ed7.c(R$string.band_device_update_retry), 100.0f);
            dialogInterface.dismiss();
        }
    }

    public class g implements DialogInterface.OnClickListener {
        public g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class h implements DialogInterface.OnClickListener {
        public h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            DeviceUpdateActivity.this.Ha(true);
            DeviceUpdateActivity.this.Pa();
            dialogInterface.dismiss();
        }
    }

    public class i implements DialogInterface.OnClickListener {
        public i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    private void Fa() {
        Intent intent = getIntent();
        if (intent != null) {
            try {
                Bundle bundleExtra = intent.getBundleExtra("settingsDeviceMacBundle");
                this.t = bundleExtra;
                if (bundleExtra != null) {
                    this.z = bundleExtra.getBoolean("force_update", false);
                    String string = this.t.getString("settingsDeviceMac", "");
                    this.u = string;
                    this.x = g3o.c(string);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static Intent Ga(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) DeviceUpdateActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("settingsDeviceMac", str);
        intent.putExtra("settingsDeviceMacBundle", bundle);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Pa() {
        String str = lx5.l;
        f2b.o(str, "ota start======");
        if (this.p == null) {
            f2b.g(str, "ota start version is null");
            return;
        }
        this.i.setImageResource(R$drawable.band_dial_ota);
        lx5.z(this.u).K(this.p, this.C);
        this.o.setState(1);
    }

    private void initView() {
        this.i = (ImageView) findViewById(R$id.iv_dial);
        this.r = (ImageView) findViewById(R$id.iv_band);
        this.j = (TextView) findViewById(R$id.tv_status);
        this.A = findViewById(R$id.divider1);
        this.k = (TextView) findViewById(R$id.tv_cur_version);
        this.l = (TextView) findViewById(R$id.tv_new_version);
        this.m = (TextView) findViewById(R$id.tv_version_desc);
        this.n = (TextView) findViewById(R$id.tv_update_status);
        this.o = (ProgressView) findViewById(R$id.progress);
        this.q = findViewById(R$id.lay_newversion);
        COUISwitch cOUISwitch = (COUISwitch) findViewById(R$id.cswitch);
        this.s = cOUISwitch;
        cOUISwitch.setLoadingStyle(true);
        this.s.setChecked(this.x.b());
        this.s.setOnLoadingStateChangedListener(new c());
        this.o.f(ed7.c(R$string.band_device_update), 0.0f);
        this.o.setOnClickListener(new d());
        this.r.post(new e());
    }

    public final void Ea() {
        lx5.z(this.u).q(this);
        lx5.z(this.u).w(this, this.B);
    }

    public final void Ha(boolean z) {
        this.s.H();
        this.x.e(z);
        this.x.d();
        this.s.setChecked(this.x.b());
    }

    public final void Ia() {
        new AlertDismissDialog.Builder(this).setTitle(getString(R$string.band_update_lowpower_title)).setMessage(getString(R$string.band_update_lowpower_message)).setPositiveButton(getString(R$string.band_clock_dialog_sure), new f()).create().show();
    }

    public final void Ja() {
        new AlertDismissDialog.Builder(this).setTitle(getString(R$string.band_update_wlan_title)).setMessage(getString(R$string.band_update_wlan_message)).setPositiveButton(getString(com.heytap.health.base.R$string.lib_base_open), new h()).setNegativeButton(getString(R$string.band_wlan_cancel), new g()).create().show();
    }

    public final void Ka(int i2) {
        f2b.o(lx5.l, "otaStatus = " + i2 + "updateStatus = " + this.o.getState());
        if (this.o.getState() == 1) {
            return;
        }
        if (i2 == 4) {
            this.o.setState(0);
            this.o.f(ed7.c(R$string.band_device_update_retry), 100.0f);
        } else {
            this.o.setState(0);
            this.o.f(ed7.c(R$string.band_device_update), 100.0f);
        }
        if (this.z) {
            Pa();
        }
    }

    public final void La() {
        new AlertDismissDialog.Builder(this).setTitle(getString(R$string.band_update_back_message)).setPositiveButton(getString(R$string.band_update_know), new i()).create().show();
    }

    public final void Ma() {
        setResult(-1, new Intent());
        finish();
    }

    public void Na(Float f2) {
        f2b.c(lx5.l, "updateBtLoadProgress =" + f2);
        if (f2.floatValue() == 1003.0f) {
            this.y = true;
            this.o.setState(1);
            ProgressView progressView = this.o;
            int i2 = R$string.band_device_update_done;
            progressView.f(ed7.c(i2), f2.floatValue());
            iin.e(ed7.c(i2));
            Ma();
            return;
        }
        if (f2.floatValue() == 10012.0f) {
            iin.e(ed7.c(R$string.band_settings_toast_disconnected_with_watch));
            finish();
            return;
        }
        if (f2.floatValue() == 1001.0f) {
            iin.e(ed7.c(R$string.band_device_update_fail));
            this.o.setState(0);
            this.o.f(ed7.c(R$string.band_device_update_retry), 100.0f);
        } else if (f2.floatValue() == 1002.0f) {
            this.o.setState(1);
            this.o.f(ed7.c(R$string.band_device_updateing), this.v);
        } else {
            if (f2.floatValue() == 100111.0f) {
                Ia();
                return;
            }
            this.o.setState(1);
            float fFloatValue = ((this.w / 100.0f) * f2.floatValue()) + this.v;
            if (fFloatValue == 100.0f) {
                this.o.f(ed7.c(R$string.band_device_file_complete), fFloatValue);
            } else {
                this.o.f(ed7.c(R$string.band_device_updateing), fFloatValue);
            }
        }
    }

    public void Oa(Float f2) {
        f2b.c(lx5.l, "updateDownloadProgress =" + f2);
        if (f2.floatValue() == 1003.0f) {
            this.o.setState(1);
            this.o.f(ed7.c(R$string.band_device_updateing), this.v);
        } else if (f2.floatValue() == 1001.0f) {
            iin.e(ed7.c(R$string.band_device_network_disconnect));
            this.o.setState(0);
            this.o.f(ed7.c(R$string.band_device_update_retry), 100.0f);
        } else {
            this.o.setState(1);
            this.o.f(ed7.c(R$string.band_device_downloading), (this.v / 100.0f) * f2.floatValue());
        }
    }

    @Override // com.oplus.aiunit.vision.w06
    public void Y7(String str, OTAProto$Ota oTAProto$Ota) {
        if (this.u.equals(str)) {
            Ka(oTAProto$Ota.getDeviceStatus());
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.o.getState() == 1) {
            La();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.band_device_update);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.band_settings_update_software));
        initToolbar(this.mToolbar, true);
        Fa();
        initView();
        Ea();
        dxg.f("1001003");
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            lx5.z(this.u).u(this.C);
            lx5.z(this.u).M(this);
        } catch (Exception e2) {
            f2b.v("DeviceUpdateActivity", "onDestroy Exception " + e2);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }
}
