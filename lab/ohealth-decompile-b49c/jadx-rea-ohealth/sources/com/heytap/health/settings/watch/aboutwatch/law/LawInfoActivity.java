package com.heytap.health.settings.watch.aboutwatch.law;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.aboutwatch.law.LawInfoAdapter;
import com.heytap.health.settings.watch.aboutwatch.opensource.OpenSourceLicensesAPPListActivity;
import com.heytap.health.watchpair.clause.PrivacyActivity;
import com.oplus.aiunit.vision.csa;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.isa;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class LawInfoActivity extends BaseActivity implements LawInfoAdapter.f, csa {
    public Bundle i;
    public RecyclerView j;
    public LawInfoAdapter k;
    public isa l;
    public String m;
    public int n;

    private void ta() {
        this.l.A0();
    }

    @Override // com.oplus.aiunit.vision.csa
    public void A2() {
        if (this.l.x0()) {
            iin.e(this.mContext.getString(R$string.settings_watch_wear_model_error));
        } else if (((Boolean) ur5.d(this.m).a(new Function1() { // from class: com.oplus.aiunit.vision.xra
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).I7());
            }
        })).booleanValue()) {
            iin.e(this.mContext.getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
        } else {
            iin.e(this.mContext.getString(R$string.settings_toast_disconnected_with_watch));
        }
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.yra
            @Override // java.lang.Runnable
            public final void run() {
                this.i.wa();
            }
        });
    }

    @Override // com.heytap.health.settings.watch.aboutwatch.law.LawInfoAdapter.f
    public void M2(boolean z) {
        this.l.C0(z);
    }

    @Override // com.heytap.health.settings.watch.aboutwatch.law.LawInfoAdapter.f
    public void S6() {
        if (gjd.a(lo4.managerApi.f(tq5.a.c)).i1()) {
            va(2);
        } else {
            u1.c().a("/app/UserExperiencePlanActivity").navigation();
        }
    }

    @Override // com.heytap.health.settings.watch.aboutwatch.law.LawInfoAdapter.f
    public void a(int i) {
        if (i == 0) {
            va(0);
            return;
        }
        if (i == 1) {
            va(1);
            dxg.f("630405");
            return;
        }
        if (i == 4) {
            va(3);
            return;
        }
        if (i != 5) {
            if (i != 6) {
                return;
            }
            va(4);
        } else if (ua().booleanValue()) {
            startActivity(new Intent(this, (Class<?>) OpenSourceLicensesAPPListActivity.class));
        } else {
            iin.e(ra());
        }
    }

    @Override // com.oplus.aiunit.vision.csa
    public void f3(final boolean z) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.wra
            @Override // java.lang.Runnable
            public final void run() {
                this.i.xa(z);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.settings_activity_law_info);
        Bundle bundleSa = sa();
        this.i = bundleSa;
        if (bundleSa == null) {
            finish();
            return;
        }
        this.n = bundleSa.getInt("WatchRegion", 0);
        this.m = this.i.getString("settingsDeviceMac", "");
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.settings_about_watch_law));
        initToolbar(this.mToolbar, true);
        this.j = (RecyclerView) findViewById(R$id.rv_law_info);
        isa isaVar = new isa(this, this.i);
        this.l = isaVar;
        this.k = new LawInfoAdapter(isaVar.t0(this.n));
        this.j.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
        this.j.setAdapter(this.k);
        this.k.setonItemClickListener(this);
        ta();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        isa isaVar = this.l;
        if (isaVar != null) {
            isaVar.onDestroy();
        }
    }

    public final String ra() {
        UserDeviceInfo userDeviceInfoF = lo4.managerApi.f(tq5.a.c);
        if (userDeviceInfoF != null && userDeviceInfoF.isConnectBLE()) {
            return getResources().getString(DevicePageType.getExceptionPageBean((DevicePageType) ur5.b(userDeviceInfoF).a(new Function1() { // from class: com.oplus.aiunit.vision.vra
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ((uv5) obj).s7();
                }
            })).c());
        }
        return getResources().getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later);
    }

    public final Bundle sa() {
        Intent intent = getIntent();
        if (intent != null) {
            return intent.getBundleExtra("settingsDeviceMacBundle");
        }
        return null;
    }

    public final Boolean ua() {
        return Boolean.valueOf(lo4.devicePrimary.wearOsNodeApi.c());
    }

    public final void va(int i) {
        Intent intent = new Intent(this, (Class<?>) PrivacyActivity.class);
        intent.putExtra("ContentType", i);
        intent.putExtra("DeviceMac", this.m);
        intent.putExtra("WatchRegion", this.n);
        startActivity(intent);
    }

    public final /* synthetic */ void wa() {
        LawInfoAdapter lawInfoAdapter = this.k;
        if (lawInfoAdapter != null) {
            lawInfoAdapter.z();
        }
    }

    public final /* synthetic */ void xa(boolean z) {
        this.k.A(z);
    }
}
