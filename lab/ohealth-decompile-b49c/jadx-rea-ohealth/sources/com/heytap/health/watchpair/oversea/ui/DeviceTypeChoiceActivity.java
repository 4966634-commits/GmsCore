package com.heytap.health.watchpair.oversea.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.DeviceTypeChoiceBean;
import com.heytap.health.manager.DeviceIdManager;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.oversea.adapter.DeviceTypeChoiceAdapter;
import com.heytap.health.watchpair.watchconnect.pair.pair.DeviceListActivity;
import com.heytap.health.zxinglite.CaptureActivity;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.kx1;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nxn;
import com.oplus.aiunit.vision.s56;
import com.oplus.aiunit.vision.t56;
import com.oplus.aiunit.vision.u56;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uy9;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class DeviceTypeChoiceActivity extends BaseOverseaToolbarActivity implements s56, DeviceTypeChoiceAdapter.c, hgd {
    public t56 q;
    public RecyclerView r;
    public DeviceTypeChoiceAdapter s;
    public DeviceTypeChoiceBean t;
    public kx1 u;
    public DevicePageLayout v;

    public class a implements kx1.b {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.kx1.b
        public void a() {
            DeviceTypeChoiceActivity.this.Ma();
        }

        @Override // com.oplus.aiunit.vision.kx1.b
        public void b() {
        }
    }

    private void Ja() {
        this.q = new u56(this);
    }

    @Override // com.heytap.health.watchpair.oversea.ui.BaseOverseaToolbarActivity
    public int Da() {
        return R$layout.activity_device_type_choice;
    }

    @Override // com.heytap.health.watchpair.oversea.adapter.DeviceTypeChoiceAdapter.c
    public void G2(DeviceTypeChoiceBean deviceTypeChoiceBean, int i) {
        gp4.a("DeviceTypeChoiceActivity", "[onItemViewClick] position : " + i + "   :" + deviceTypeChoiceBean);
        this.t = deviceTypeChoiceBean;
        if (this.u == null) {
            kx1 kx1VarO = kx1.o(this, true);
            this.u = kx1VarO;
            kx1VarO.B(true);
            this.u.A(new a());
        }
        this.u.F();
    }

    @Override // com.oplus.aiunit.vision.s56
    public void J6(List<DeviceTypeChoiceBean> list) {
        this.v.setCurrentPageType(DevicePageType.NORMAL);
        StringBuilder sb = new StringBuilder();
        sb.append("updateListView:");
        sb.append(list != null ? list.toString() : AbstractJsonLexerKt.NULL);
        gp4.a("DeviceTypeChoiceActivity", sb.toString());
        this.s.refreshAllData(list);
    }

    public final void Ka() {
        gp4.a("DeviceTypeChoiceActivity", "enterBleDeviceListActivityWithPermissionCheck");
        La();
    }

    public final void La() {
        if (this.t == null) {
            gp4.b("DeviceTypeChoiceActivity", "enterDeviceListActivity mChoiceTypeData==null");
            return;
        }
        gp4.a("DeviceTypeChoiceActivity", "enterDeviceListActivity " + this.t.toString());
        if (((Boolean) ur5.e(this.t.getDeviceModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.r56
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).T6());
            }
        })).booleanValue()) {
            DeviceListActivity.Va(this, this.t.getDeviceModel(), this.t.getKeyword());
        } else {
            startActivity(new Intent(this, (Class<?>) DeviceCountryNotSupportActivity.class));
        }
    }

    public final void Ma() {
        DeviceTypeChoiceBean deviceTypeChoiceBean = this.t;
        if (deviceTypeChoiceBean == null) {
            gp4.b("DeviceTypeChoiceActivity", "choiceTypeData is null");
            return;
        }
        String deviceModel = deviceTypeChoiceBean.getDeviceModel();
        DeviceIdManager.a.c(deviceModel);
        ur5.e(deviceModel).a(new Function1() { // from class: com.oplus.aiunit.vision.p56
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.Oa((DeviceModel) obj);
            }
        });
    }

    public final void Na() {
        Intent intent = new Intent(this.mContext, (Class<?>) CaptureActivity.class);
        intent.setFlags(335544320);
        this.mContext.startActivity(intent);
    }

    public final /* synthetic */ Unit Oa(DeviceModel deviceModel) {
        if (deviceModel.B4()) {
            dxg.h("610113", "0");
            Pa(this.t);
        } else if (deviceModel.M()) {
            uy9.a.g(this, new Runnable() { // from class: com.oplus.aiunit.vision.q56
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.Na();
                }
            });
        } else {
            dxg.h("1000108", String.valueOf(this.t.getType()));
            Ka();
        }
        return Unit.INSTANCE;
    }

    public final void Pa(DeviceTypeChoiceBean deviceTypeChoiceBean) {
        Intent intent = new Intent();
        intent.putExtra("pair_device_title", deviceTypeChoiceBean.getTitle());
        intent.putExtra("device_model", deviceTypeChoiceBean.getDeviceModel());
        this.i.a(100, intent);
    }

    @Override // com.oplus.aiunit.vision.hgd
    public boolean e3(DevicePageLayout devicePageLayout) {
        this.q.a();
        return false;
    }

    @Override // com.oplus.aiunit.vision.dp9
    public BaseActivity getContext() {
        return this;
    }

    @Override // com.heytap.health.watchpair.oversea.ui.BaseOverseaToolbarActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watchpair.oversea.ui.BaseOverseaToolbarActivity
    public void initView() {
        this.r = (RecyclerView) findViewById(R$id.recycler_view);
        this.v = (DevicePageLayout) findViewById(R$id.page_layout);
        this.r.setLayoutManager(new LinearLayoutManager(this));
        DeviceTypeChoiceAdapter deviceTypeChoiceAdapterB = nxn.b();
        this.s = deviceTypeChoiceAdapterB;
        this.r.setAdapter(deviceTypeChoiceAdapterB);
        this.s.setOnItemClick(this);
        lo4.managerApi.disableTryConnect(true, "device choice activity");
        this.v.f(this, 1000L);
        this.v.setCurrentPageType(DevicePageType.LOADING);
    }

    @Override // com.oplus.aiunit.vision.s56
    public void k6() {
        this.v.setCurrentPageType(DevicePageType.NETWORK_ERROR);
    }

    @Override // com.heytap.health.watchpair.oversea.ui.BaseOverseaToolbarActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        za(true);
        super.onCreate(bundle);
        Ja();
        dxg.f("610112");
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        kx1 kx1Var = this.u;
        if (kx1Var != null) {
            kx1Var.y();
        }
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.q.a();
    }
}
