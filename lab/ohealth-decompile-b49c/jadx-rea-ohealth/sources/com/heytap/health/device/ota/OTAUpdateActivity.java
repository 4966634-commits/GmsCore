package com.heytap.health.device.ota;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.widget.TextViewCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.base.view.processbuttonview.ProgressView;
import com.heytap.health.device.ota.OTAUpdateActivity;
import com.heytap.health.device.ota.bean.OTASpBean;
import com.heytap.health.device.ota.bean.OTAStatus;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.device.ota.cloud.OppoOtaUtils;
import com.heytap.health.device.ota.privacy.DevicePrivacyActivity;
import com.heytap.health.device.ota.privacy.DevicePrivacyManager;
import com.heytap.health.device.ota.setting.LinkOTASettingActivity;
import com.heytap.health.device.ota.setting.UnLinkOTASettingActivity;
import com.heytap.health.device.ota.viewmodel.OTADownloadViewModel;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.heytap.health.protocol.dm.DMProto$Package;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.e7d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h7d;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.j7d;
import com.oplus.aiunit.vision.krd;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mrd;
import com.oplus.aiunit.vision.o6d;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.q8d;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.v6d;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.yng;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Route(path = "/deviceota/DeviceUpdateActivity")
/* loaded from: classes10.dex */
public class OTAUpdateActivity extends BaseActivity implements hgd {
    public AlertDialog A;
    public AlertDialog B;
    public AlertDialog C;
    public AlertDialog D;
    public AlertDialog E;
    public AlertDialog F;
    public AlertDialog G;
    public AlertDialog H;

    @Nullable
    public OTAVersion I;
    public DevicePageLayout i;
    public TextView j;
    public TextView k;
    public TextView l;
    public ProgressView m;
    public String n;
    public String o;
    public String p;
    public OTASpBean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u = true;
    public boolean v = false;
    public boolean w = false;
    public OTADownloadViewModel x;
    public Observer<OTAStatus> y;
    public Observer<OTAStatus> z;

    public class a extends ClickableSpan {
        public a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            OTAUpdateActivity oTAUpdateActivity = OTAUpdateActivity.this;
            DevicePrivacyActivity.ya(oTAUpdateActivity, oTAUpdateActivity.n, OTAUpdateActivity.this.I.otaVersion);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(OTAUpdateActivity.this.getColor(com.heytap.health.base.R$color.lib_base_colorPrimary));
            textPaint.setUnderlineText(false);
        }
    }

    private boolean Ya() {
        Intent intent = getIntent();
        if (intent == null) {
            f2b.v("OTAUpdateActivity", "intent is null, finish");
            return false;
        }
        Bundle bundleC = oea.c(intent, "settingsDeviceMacBundle");
        if (bundleC == null) {
            f2b.v("OTAUpdateActivity", "bundle is null, finish");
            return false;
        }
        this.r = bundleC.getBoolean("force_update", false);
        this.s = bundleC.getBoolean("auto_start", false);
        this.n = bundleC.getString("settingsDeviceMac", "");
        this.o = bundleC.getString("settingsDeviceBleMac", "");
        this.p = bundleC.getString("settingsDeviceMacType");
        if (TextUtils.isEmpty(this.n)) {
            f2b.v("OTAUpdateActivity", "macAddress is empty, finish");
            return false;
        }
        if (!TextUtils.isEmpty(this.o.trim())) {
            return true;
        }
        this.o = this.n;
        return true;
    }

    private void bb() {
        this.q = OTASpBean.newItem(this.n);
        OTADownloadViewModel oTADownloadViewModel = (OTADownloadViewModel) new ViewModelProvider(this, new OTADownloadViewModel.OTADownloadViewModelFactory(this.n, this.o)).get(OTADownloadViewModel.class);
        this.x = oTADownloadViewModel;
        oTADownloadViewModel.s().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.y7d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.hb((Boolean) obj);
            }
        });
        this.x.u().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.z7d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.kb((OTAVersion) obj);
            }
        });
        this.x.t().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.a8d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.lb((o6d) obj);
            }
        });
        this.x.r().observeForever(Za());
        this.x.v().observeForever(ab());
        this.x.o().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.b8d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.mb((String) obj);
            }
        });
    }

    private void initView() throws IllegalArgumentException {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        this.i = (DevicePageLayout) findViewById(R$id.dpl_layout);
        this.j = (TextView) findViewById(R$id.tv_ota_status_title);
        this.k = (TextView) findViewById(R$id.tv_version_description);
        this.l = (TextView) findViewById(R$id.tv_summary);
        this.m = (ProgressView) findViewById(R$id.progress);
        TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(this.j, 26, 38, 1, 2);
        cOUIToolbar.setTitle(R$string.device_ota_settings_update_software);
        initToolbar(this, cOUIToolbar, true);
        this.i.setOnRetryListener(this);
        this.m.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.c8d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.lambda$initView$0(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        ub();
    }

    public static /* synthetic */ void va(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        pqc.a().a("moduleid", 4).a("position1", 2).b();
    }

    public final void Ab() {
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.device_ota_layout_device_privacy, (ViewGroup) null);
        Ua((TextView) viewInflate.findViewById(R$id.tv_message));
        this.E = new HealthAlertDialogBuilder(this).setTitle(R$string.device_ota_privacy_statement).setView(viewInflate).setCancelable(false).setPositiveButton(R$string.device_ota_agree_device_privacy, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.w7d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.qb(dialogInterface, i);
            }
        }).setNegativeButton(R$string.device_ota_not_agree_device_privacy, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.x7d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                OTAUpdateActivity.va(dialogInterface, i);
            }
        }).show();
    }

    public final void Bb() {
        this.C = new HealthAlertDialogBuilder(this).setTitle(getString(R$string.device_ota_update_lowpower_message)).setPositiveButton(getString(R$string.device_ota_update_know), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.v7d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.rb(dialogInterface, i);
            }
        }).show();
    }

    public final void Cb() {
        this.A = new HealthAlertDialogBuilder(this).setTitle(R$string.device_ota_update_transfer_complete_tip1).setPositiveButton(R$string.device_ota_update_know, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.t7d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.sb(dialogInterface, i);
            }
        }).setCancelable(false).show();
    }

    public final void Db() {
        f2b.c("OTAUpdateActivity", "show watch guide dialog");
        this.B = new HealthAlertDialogBuilder(this).setTitle(getString(R$string.device_ota_go_to_watch_title)).setPositiveButton(getString(R$string.device_ota_update_know), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.q7d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    public final void Eb() {
        f2b.o("OTAUpdateActivity", "[upgradeDevice] --> ota start");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.m7d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.tb();
            }
        });
    }

    public final void Ma() {
        if (!this.q.getFirstUpdate() || this.q.isAutoDownload() || mrd.a(this.n).a5()) {
            Eb();
            return;
        }
        xb();
        this.q.setFirstUpdate(false);
        this.q.save();
    }

    public final void Na() {
        if (this.I == null) {
            f2b.o("OTAUpdateActivity", "otaVersion is null, delay auto trigger");
            this.v = true;
        } else {
            f2b.o("OTAUpdateActivity", "init, auto perform click");
            ub();
        }
    }

    public final void Oa() {
        if (this.I == null) {
            f2b.o("OTAUpdateActivity", "otaVersion is null, delay auto register");
            this.w = true;
        } else {
            f2b.o("OTAUpdateActivity", "init, auto register");
            this.x.w();
        }
    }

    public final void Pa() {
        Wa(true);
        this.i.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
    }

    public final void Qa() {
        Wa(false);
        this.i.setCurrentPageType(DevicePageType.NETWORK_ERROR);
    }

    public final void Ra() {
        Wa(false);
        this.i.setCurrentPageType(mrd.a(this.n).a());
    }

    public final void Sa() {
        DevicePrivacyManager.d(this.x.p(), this.I, bra.d().replace("_", "-"), new Function1() { // from class: com.oplus.aiunit.vision.f8d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.db((Boolean) obj);
            }
        });
    }

    @MainThread
    public final boolean Ta(OTAVersion oTAVersion) {
        File fileD = v6d.d(oTAVersion.firmwareUrl);
        if (!wrc.d(this) || fileD != null) {
            return true;
        }
        this.H = new HealthAlertDialogBuilder(this).setTitle(getString(R$string.device_ota_not_wifi)).setPositiveButton(getString(R$string.device_ota_device_update), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.s7d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.eb(dialogInterface, i);
            }
        }).setNegativeButton(getString(R$string.device_ota_later), null).show();
        return false;
    }

    public final void Ua(TextView textView) {
        String string = getString(R$string.device_ota_privacy_statement);
        String string2 = getString(R$string.app_protocol_update_dialog_privacy, string);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        a aVar = new a();
        spannableStringBuilder.append((CharSequence) string2);
        int iLastIndexOf = string2.lastIndexOf(string);
        spannableStringBuilder.setSpan(aVar, iLastIndexOf, string.length() + iLastIndexOf, 33);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableStringBuilder);
    }

    public final void Va(AlertDialog alertDialog) {
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        alertDialog.dismiss();
    }

    public final void Wa(boolean z) {
        if (!z) {
            Va(this.A);
        }
        Va(this.B);
        Va(this.C);
        Va(this.D);
        Va(this.E);
        Va(this.F);
        Va(this.G);
        Va(this.H);
    }

    public final void Xa(OTAStatus oTAStatus) {
        this.m.setState(0);
        this.m.f(getString(R$string.device_ota_device_update_retry), 0.0f);
        if (oTAStatus == null) {
            return;
        }
        int status = oTAStatus.getStatus();
        if (status == 2) {
            iin.e(getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
            return;
        }
        if (status != 3 && status != 4) {
            if (status != 5) {
                return;
            }
            iin.e(getString(com.heytap.health.base.R$string.lib_base_network_error_and_tips));
        } else {
            if (!lo4.managerApi.isConnected(this.n) || mrd.a(this.n).B1()) {
                return;
            }
            Bb();
        }
    }

    public final Observer<OTAStatus> Za() {
        if (this.y == null) {
            this.y = new Observer() { // from class: com.oplus.aiunit.vision.e8d
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.i.fb((OTAStatus) obj);
                }
            };
        }
        return this.y;
    }

    public final Observer<OTAStatus> ab() {
        if (this.z == null) {
            this.z = new Observer() { // from class: com.oplus.aiunit.vision.d8d
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.i.gb((OTAStatus) obj);
                }
            };
        }
        return this.z;
    }

    public final /* synthetic */ void cb(Boolean bool) {
        if (bool.booleanValue()) {
            Ab();
        } else {
            Ma();
        }
    }

    public final /* synthetic */ Unit db(final Boolean bool) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.r7d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.cb(bool);
            }
        });
        return null;
    }

    @Override // com.oplus.aiunit.vision.hgd
    public boolean e3(DevicePageLayout devicePageLayout) {
        if (wrc.e()) {
            this.x.x();
            return false;
        }
        Qa();
        return false;
    }

    public final /* synthetic */ void eb(DialogInterface dialogInterface, int i) {
        this.x.w();
        f2b.o("OTAUpdateActivity", "[checkNetwork] --> start in mobile network!");
    }

    public final /* synthetic */ void fb(OTAStatus oTAStatus) {
        if (oTAStatus == null) {
            return;
        }
        if (TextUtils.equals("status_disconnection_mode", this.x.o().getValue())) {
            f2b.c("OTAUpdateActivity", "ignore download status after disconnect: " + oTAStatus.getStatus());
            return;
        }
        int status = oTAStatus.getStatus();
        if (status != 100) {
            if (status == 200) {
                this.m.setState(1);
                this.m.f(getString(R$string.device_ota_device_downloading), oTAStatus.getProgress());
                return;
            }
            if (status == 300) {
                this.m.setState(0);
                this.m.f(getString(R$string.device_ota_device_update_retry), 0.0f);
                if (wrc.e()) {
                    iin.e(getString(com.heytap.health.base.R$string.lib_base_download_fail_retry));
                    return;
                } else {
                    iin.e(getString(com.heytap.health.base.R$string.lib_base_network_error_and_tips));
                    return;
                }
            }
            if (status == 400) {
                this.m.setState(1);
                this.m.f(getString(R$string.device_ota_device_updating), 0.0f);
                return;
            } else if (status != 500) {
                Xa(oTAStatus);
                return;
            }
        }
        if (((Boolean) ur5.e(this.p).a(new j7d())).booleanValue()) {
            this.m.setState(0);
            this.m.f(getString(R$string.device_ota_go_to_watch), 0.0f);
        } else {
            this.m.setState(0);
            this.m.f(getString(R$string.device_ota_device_update), 0.0f);
        }
    }

    public final /* synthetic */ void gb(OTAStatus oTAStatus) {
        if (oTAStatus == null) {
            return;
        }
        if (TextUtils.equals("status_disconnection_mode", this.x.o().getValue())) {
            f2b.c("OTAUpdateActivity", "ignore send status after disconnect: " + oTAStatus.getStatus());
            return;
        }
        int status = oTAStatus.getStatus();
        if (status == 100) {
            if (((Boolean) ur5.e(this.p).a(new j7d())).booleanValue()) {
                return;
            }
            if (OTAUpdateTransportApi.g()) {
                Oa();
                return;
            } else {
                if (this.r || this.s) {
                    Na();
                    return;
                }
                return;
            }
        }
        if (status == 1200) {
            this.m.setState(1);
            this.m.f(getString(R$string.device_ota_device_updating), oTAStatus.getProgress());
            return;
        }
        if (status == 1400) {
            this.m.setState(0);
            this.m.f(getString(R$string.device_ota_device_update), oTAStatus.getProgress());
            yng.c().g(this.n);
            krd krdVarA = mrd.a(this.n);
            if (this.I != null && !krdVarA.B1()) {
                q8d.k(this.n, this.I);
            }
            Cb();
            e7d.b();
            return;
        }
        if (status != 1600) {
            if (status == 1800) {
                this.m.setState(0);
                this.m.f(getString(R$string.device_ota_device_update_retry), 0.0f);
                iin.e(getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
                return;
            } else {
                if (status != 2000) {
                    Xa(oTAStatus);
                    return;
                }
                this.m.setState(0);
                this.m.f(getString(R$string.device_ota_device_update_retry), 0.0f);
                iin.e(getString(R$string.device_ota_transfer_fail));
                return;
            }
        }
        this.m.setState(0);
        this.m.f(getString(R$string.device_ota_device_update_retry), 0.0f);
        if (((Boolean) ur5.e(this.p).a(new j7d())).booleanValue()) {
            return;
        }
        if (OTAUpdateTransportApi.g()) {
            Oa();
        } else if (this.r || this.s || this.t) {
            Na();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final /* synthetic */ void hb(Boolean bool) {
        DevicePageType currentPageType = this.i.getCurrentPageType();
        f2b.c("OTAUpdateActivity", "isLoading:" + bool + ", status: " + currentPageType.name());
        Wa(false);
        if (bool.booleanValue()) {
            this.i.setCurrentPageType(DevicePageType.LOADING);
            this.i.setLoadingTips(getString(R$string.device_ota_loading));
        } else if (currentPageType == DevicePageType.LOADING || currentPageType == DevicePageType.NETWORK_ERROR) {
            this.i.setCurrentPageType(DevicePageType.NORMAL);
        }
    }

    public final /* synthetic */ void ib() {
        if (this.I != null) {
            this.x.w();
        }
    }

    public final /* synthetic */ void jb() {
        if (this.I != null) {
            ub();
        }
    }

    public final /* synthetic */ void kb(OTAVersion oTAVersion) {
        this.I = oTAVersion;
        DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfoP = this.x.p();
        if (dMProto$ConnectDeviceInfoP != null) {
            StringBuilder sb = new StringBuilder();
            boolean zBooleanValue = ((Boolean) ur5.e(dMProto$ConnectDeviceInfoP.getDeviceModel()).a(new j7d())).booleanValue();
            if (zBooleanValue) {
                sb.append("ColorOS Watch ");
                sb.append(dMProto$ConnectDeviceInfoP.getOsVersion());
                sb.append(" | ");
            }
            String deviceOtaVersion = oTAVersion == null ? dMProto$ConnectDeviceInfoP.getDeviceOtaVersion() : oTAVersion.otaVersion;
            sb.append(dMProto$ConnectDeviceInfoP.getDeviceModel());
            sb.append(" | ");
            sb.append(OppoOtaUtils.f(zBooleanValue, deviceOtaVersion));
            this.k.setText(sb.toString());
        } else {
            this.k.setText((CharSequence) null);
        }
        if (oTAVersion == null) {
            this.j.setText(R$string.device_ota_version_isnew);
            this.l.setText((CharSequence) null);
            this.m.setVisibility(8);
            return;
        }
        this.j.setText(R$string.device_ota_find_newversion);
        this.l.setText(oTAVersion.summary);
        if (!TextUtils.isEmpty(oTAVersion.size) && !TextUtils.equals(oTAVersion.size, AbstractJsonLexerKt.NULL)) {
            this.k.append(" | " + h7d.a(Long.parseLong(oTAVersion.size)));
        }
        this.m.setVisibility(0);
        if (this.w) {
            f2b.o("OTAUpdateActivity", "version loaded, perform pending register");
            this.w = false;
            this.m.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.k7d
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.ib();
                }
            }, 100L);
        } else if (this.v) {
            f2b.o("OTAUpdateActivity", "version loaded, perform pending auto trigger");
            this.v = false;
            this.m.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.l7d
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.jb();
                }
            }, 100L);
        }
    }

    public final /* synthetic */ void lb(o6d o6dVar) {
        if (o6dVar != null) {
            this.l.setText(o6dVar.c);
        }
    }

    public final /* synthetic */ void mb(String str) {
        if (str.equals("status_disconnection_mode")) {
            f2b.c("OTAUpdateActivity", "disconnect state");
            Pa();
            this.u = false;
            this.m.setState(0);
        } else if (str.equals("status_stub_mode")) {
            f2b.c("OTAUpdateActivity", "stub mode state");
            Ra();
            this.u = false;
        } else {
            f2b.c("OTAUpdateActivity", "normal connect state");
            if (wrc.e()) {
                this.x.x();
            } else {
                Qa();
            }
            this.u = !str.equals("status_low_smart_mode");
        }
        invalidateOptionsMenu();
    }

    public final /* synthetic */ void nb(DialogInterface dialogInterface, int i) {
        vb(true);
        Eb();
    }

    public final /* synthetic */ void ob(DialogInterface dialogInterface, int i) {
        Eb();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1 && intent != null) {
            vb(intent.getBooleanExtra("key_auto_download", false));
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (TextUtils.equals("status_disconnection_mode", this.x.o().getValue()) || this.m.getState() != 1) {
            super.onBackPressed();
        } else {
            yb();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws IllegalArgumentException {
        super.onCreate(bundle);
        setContentView(R$layout.device_ota_activity_update);
        if (!Ya()) {
            finish();
            return;
        }
        initView();
        bb();
        pqc.d().c("moduleid", -1);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.menu_ota_update, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.y != null) {
            this.x.r().removeObserver(this.y);
        }
        if (this.z != null) {
            this.x.v().removeObserver(this.z);
        }
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        if (menuItem.getItemId() != R$id.settings) {
            return super.onOptionsItemSelected(menuItem);
        }
        pqc.a().a("moduleid", 1).b();
        if (((Boolean) ur5.e(this.p).a(new j7d())).booleanValue()) {
            LinkOTASettingActivity.ua(this, this.n, this.o, this.p);
        } else {
            UnLinkOTASettingActivity.ra(this, 1, this.q.isAutoDownload(), this.n);
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        MenuItem menuItemFindItem = menu.findItem(R$id.settings);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(this.u);
            menuItemFindItem.setEnabled(this.u);
        }
        return super.onPrepareOptionsMenu(menu);
    }

    public final /* synthetic */ void pb(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        finish();
    }

    public final /* synthetic */ void qb(DialogInterface dialogInterface, int i) {
        OTAVersion oTAVersion = this.I;
        if (oTAVersion != null) {
            DevicePrivacyManager.g(this.n, oTAVersion.otaVersion);
        }
        Eb();
        pqc.a().a("moduleid", 4).a("position1", 1).b();
    }

    public final /* synthetic */ void rb(DialogInterface dialogInterface, int i) {
        this.m.setState(0);
        this.m.f(getString(R$string.device_ota_device_update_retry), 0.0f);
        dialogInterface.dismiss();
    }

    public final /* synthetic */ void sb(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        finish();
    }

    public final /* synthetic */ void tb() {
        OTAVersion oTAVersion = this.I;
        if (oTAVersion == null) {
            f2b.g("OTAUpdateActivity", "[upgradeDevice] --> ota start version is null");
        } else if (Ta(oTAVersion)) {
            this.x.w();
        }
    }

    public void ub() {
        f2b.o("OTAUpdateActivity", "onProgressViewClick");
        pqc.a().a("moduleid", 3).b();
        this.t = true;
        if (!lo4.managerApi.isConnected(this.n)) {
            f2b.v("OTAUpdateActivity", "[onProgressViewClick] --> disconnect from device, return");
            iin.e(getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
            return;
        }
        if (!((Boolean) ur5.e(this.p).a(new j7d())).booleanValue()) {
            if (mrd.a(this.n).l1()) {
                Sa();
                return;
            } else {
                Ma();
                return;
            }
        }
        if (TextUtils.equals("status_low_smart_mode", this.x.o().getValue())) {
            zb();
        } else {
            wb();
            Db();
        }
    }

    public final void vb(boolean z) {
        this.q.setAutoDownload(z);
        this.q.save();
    }

    public final void wb() {
        f2b.c("OTAUpdateActivity", "send watch message");
        lo4.devicePrimary.messageApi.b(new MessageEvent(1, 31, DMProto$Package.newBuilder().setPackageName("com.heytap.wearable.ota").setAction("oppo.intent.ota.action.SHOW_DETAIL").build().toByteArray()));
    }

    public final void xb() {
        this.F = new HealthAlertDialogBuilder(this).setTitle(getString(R$string.device_ota_update_wlan_title)).setMessage(getString(R$string.device_ota_update_wlan_message)).setPositiveButton(getString(R$string.device_ota_wlan_open), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.o7d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.nb(dialogInterface, i);
            }
        }).setNegativeButton(getString(R$string.device_ota_wlan_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.p7d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.ob(dialogInterface, i);
            }
        }).show();
    }

    public final void yb() {
        this.G = new HealthAlertDialogBuilder(this).setTitle(getString(R$string.device_ota_exit_message)).setPositiveButton(getString(R$string.device_ota_exit_later), null).setNegativeButton(getString(R$string.device_ota_exit_now), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.u7d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.pb(dialogInterface, i);
            }
        }).show();
    }

    public final void zb() {
        this.D = new HealthAlertDialogBuilder(this).setTitle(getString(R$string.device_ota_watch2_low_smart_mode_tip)).setPositiveButton(getString(R$string.device_ota_update_know), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.n7d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }
}
