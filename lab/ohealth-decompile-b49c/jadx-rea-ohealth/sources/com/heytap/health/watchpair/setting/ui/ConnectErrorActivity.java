package com.heytap.health.watchpair.setting.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArraySet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.BaseOobeActivity;
import com.heytap.health.devicemanager.client.params.ConnectParams;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.view.PairFailView;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hjd;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.kx1;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.xkd;
import com.oplus.aiunit.vision.yv0;
import com.oplus.aiunit.vision.yx1;
import com.oplus.aiunit.vision.z2h;
import com.oplus.wearable.linkservice.sdk.Node;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ConnectErrorActivity extends BaseOobeActivity implements up4.b {
    public static WeakReference<ConnectErrorActivity> s;
    public String n = "ConnectErrorActivity";
    public b o;
    public String p;
    public PairFailView q;
    public kx1 r;

    public class a extends yv0<z2h<UserDeviceInfo>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(z2h<UserDeviceInfo> z2hVar) {
            UserDeviceInfo userDeviceInfoB = z2hVar.b();
            if (userDeviceInfoB == null) {
                gp4.a(ConnectErrorActivity.this.n, " getDeviceSecret is empty");
            } else {
                ConnectErrorActivity.this.p = userDeviceInfoB.getBleSecretMetadata();
            }
        }
    }

    public class b extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1) == 12) {
                gp4.a(ConnectErrorActivity.this.n, " BTEnableReceiver, BT state ON");
                ConnectErrorActivity connectErrorActivity = ConnectErrorActivity.this;
                connectErrorActivity.Ma(connectErrorActivity.l);
            }
        }

        public b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ma(String str) {
        gp4.a(this.n, "connectDevice,address=" + this.k + " Secret:" + this.p);
        if (TextUtils.isEmpty(this.k) || Oa()) {
            return;
        }
        Sa(str);
        lo4.managerApi.connectDeviceByMac(new ConnectParams(this.k, "oobe reconnect"));
    }

    public static void R() {
        WeakReference<ConnectErrorActivity> weakReference = s;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        s.get().finish();
    }

    @Override // com.oplus.aiunit.vision.up4.b
    public void J(@NonNull Node node, @NonNull mvc mvcVar) {
        String nodeId = node.getNodeId();
        if (mvcVar != mvc.g.e) {
            if (mvcVar == mvc.f.e) {
                gp4.d(this.n, "onDisConnected");
                if (nodeId.equals(this.k)) {
                    La();
                    return;
                }
                return;
            }
            return;
        }
        gp4.d(this.n, "onConnected");
        if (nodeId.equals(this.k)) {
            return;
        }
        gp4.a(this.n, "other device ,mac" + nodeId);
    }

    public void La() {
        closeDialogLoading();
    }

    public final void Na() {
        ((wdd) lo4.managerApi.l(this.k).n().D0(mqh.d()).h0(oc0.b()).P0(kfh.b(this))).subscribe(new a());
    }

    public final boolean Oa() {
        return TextUtils.equals(lo4.managerApi.getCurrentConnectId(), this.k);
    }

    public final /* synthetic */ void Pa(View view) {
        Ta();
    }

    public final /* synthetic */ void Qa(View view) {
        Ra();
    }

    public final void Ra() {
        if (yx1.a.o()) {
            Ma(this.l);
        } else {
            this.r.F();
        }
    }

    public final void Sa(String str) {
        showDialogLoading(getString(((Boolean) ur5.e(str).a(new Function1() { // from class: com.oplus.aiunit.vision.xw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).F7());
            }
        })).booleanValue() ? R$string.oobe_connecting_band : R$string.oobe_connecting_watch));
    }

    public final void Ta() {
        xkd.r(this);
        finish();
        hjd.c().b();
    }

    @Override // com.oplus.aiunit.vision.up4.b
    public void getInterestingStatus(@NonNull ArraySet<mvc> arraySet) {
        arraySet.add(mvc.g.e);
        arraySet.add(mvc.f.e);
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        PairFailView pairFailView = new PairFailView(this);
        this.q = pairFailView;
        setContentView(pairFailView);
        za(false);
        COUIToolbar toolbar = this.q.getToolbar();
        this.mToolbar = toolbar;
        toolbar.setTitle("");
        initToolbar(this.mToolbar, true);
        this.mToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tw3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Pa(view);
            }
        });
        this.q.p(getString(R$string.oobe_bluetooth_disconnect_title), getString(((Boolean) ur5.e(this.l).a(new Function1() { // from class: com.oplus.aiunit.vision.uw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).P7());
            }
        })).booleanValue() ? R$string.oobe_bluetooth_disconnect : R$string.oobe_bluetooth_disconnect_band));
        this.q.o(getString(R$string.oobe_pair_device_sure), "");
        this.q.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.vw3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Qa(view);
            }
        });
        s = new WeakReference<>(this);
        this.o = new b();
        Na();
        orf.a(this, this.o, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"), 2);
        lo4.devicePrimary.nodeApi.b(this);
        dxg.f(((Boolean) ur5.e(this.l).a(new Function1() { // from class: com.oplus.aiunit.vision.ww3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).F7());
            }
        })).booleanValue() ? "1000215" : "610146");
        this.r = kx1.n(this);
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        La();
        unregisterReceiver(this.o);
        lo4.devicePrimary.nodeApi.a(this);
        kx1 kx1Var = this.r;
        if (kx1Var != null) {
            kx1Var.y();
            this.r = null;
        }
    }

    @Override // com.heytap.health.base.BaseOobeActivity
    public boolean ua() {
        return false;
    }
}
