package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.text.TextUtils;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watchpair.controller.BTDevice;
import com.op.proto.HealthGoalResult;
import com.oplus.aiunit.vision.j41;
import com.oplus.aiunit.vision.tq5;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class isa implements bd1 {
    public final String i;
    public final String j;
    public final Bundle k;
    public BaseActivity l;
    public csa m;
    public i75 n;
    public final bsa o;
    public final mz0 p;
    public s5c q = new a();

    public class a extends s5c {

        /* renamed from: com.oplus.aiunit.vision.isa$a$a, reason: collision with other inner class name */
        public class C0532a implements j41.a {
            public C0532a() {
            }

            @Override // com.oplus.aiunit.vision.j41.a
            public void a() {
                f2b.v("LawInfoPresenter", "set database exception");
                isa isaVar = isa.this;
                isaVar.D0(isaVar.o.a());
            }

            @Override // com.oplus.aiunit.vision.j41.a
            public void b(String str) {
                isa.this.D0(bbo.w(str));
            }
        }

        public a() {
        }

        @Override // com.oplus.aiunit.vision.s5c, com.oplus.aiunit.vision.zfd
        public void b(int i, int i2, byte[] bArr) {
            if (i == 1 && i2 == 17) {
                f2b.c("LawInfoPresenter", "notifySendMessageTimeout, sid=" + i + ",cid=" + i2);
                isa.this.m.A2();
                isa isaVar = isa.this;
                isaVar.D0(isaVar.o.a());
            }
        }

        @Override // com.oplus.aiunit.vision.s5c
        public void n(int i) {
            f2b.c("LawInfoPresenter", "notifyQueryUeStateReqReceived:" + i);
            isa.this.D0(i == 1);
        }

        @Override // com.oplus.aiunit.vision.s5c
        public void p(final HealthGoalResult.HealthGoalResultData healthGoalResultData) {
            f2b.c("LawInfoPresenter", "notifySetUeResult:" + healthGoalResultData.getErrorCode());
            isa.this.l.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.hsa
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.u(healthGoalResultData);
                }
            });
        }

        public final /* synthetic */ void u(HealthGoalResult.HealthGoalResultData healthGoalResultData) {
            if (healthGoalResultData.getErrorCode() == 100000) {
                isa.this.n.c(isa.this.l, SportHealthSetting.EXPERIENCE_PLAN, bbo.h(!isa.this.o.a()), new C0532a());
            } else {
                isa isaVar = isa.this;
                isaVar.D0(isaVar.o.a());
            }
        }
    }

    public class b implements j41.a {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.j41.a
        public void a() {
            boolean zW = bbo.w(bbo.p(SportHealthSetting.EXPERIENCE_PLAN, isa.this.j));
            f2b.v("LawInfoPresenter", "get database exception, default:" + zW);
            isa.this.D0(zW);
        }

        @Override // com.oplus.aiunit.vision.j41.a
        public void b(String str) {
            boolean zW = bbo.w(str);
            f2b.o("LawInfoPresenter", "get database, value:" + zW);
            isa.this.D0(zW);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public isa(csa csaVar, Bundle bundle) {
        this.m = csaVar;
        this.l = (BaseActivity) csaVar;
        this.k = bundle;
        String string = bundle.getString("settingsDeviceMac", "");
        this.i = string;
        this.j = w56.c(string);
        this.n = new i75(string);
        this.o = new bsa();
        mz0 mz0VarH = mz0.h();
        this.p = mz0VarH;
        mz0VarH.l(1, this.q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0(boolean z) {
        this.o.b(z);
        this.m.f3(z);
    }

    public void A0() {
        B0();
        if (u0()) {
            ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.dsa
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.y0(addVar);
                }
            }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(this.l))).c();
        }
    }

    public final void B0() {
        this.n.a(this.l, SportHealthSetting.EXPERIENCE_PLAN, new b());
    }

    public void C0(final boolean z) {
        if (!u0()) {
            this.m.A2();
            return;
        }
        f2b.c("LawInfoPresenter", "setUserExperienceState:" + z);
        ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.gsa
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.z0(z, addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(this.l))).c();
    }

    public void onDestroy() {
        this.p.B(1, this.q);
    }

    public List<Integer> t0(int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(0);
        arrayList.add(1);
        kk3 kk3VarE = ur5.e(this.j);
        if (((Boolean) kk3VarE.a(new Function1() { // from class: com.oplus.aiunit.vision.esa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                DeviceModel deviceModel = (DeviceModel) obj;
                return Boolean.valueOf(deviceModel.j8() || deviceModel.I7());
            }
        })).booleanValue()) {
            arrayList.add(4);
        }
        if (v0()) {
            arrayList.add(6);
        }
        f2b.c("LawInfoPresenter", "watch region=" + i + "");
        if (w0(i)) {
            f2b.o("LawInfoPresenter", "Support feel switch");
            arrayList.add(3);
        } else {
            f2b.o("LawInfoPresenter", "Not support feel switch");
        }
        if (((Boolean) kk3VarE.a(new fsa())).booleanValue()) {
            arrayList.add(5);
        }
        return arrayList;
    }

    public boolean u0() {
        UserDeviceInfo userDeviceInfoF;
        return (TextUtils.isEmpty(this.i) || (userDeviceInfoF = lo4.managerApi.f(tq5.a.c)) == null || !UserDeviceInfo.isSameDevice(userDeviceInfoF, this.i) || !userDeviceInfoF.isConnect() || userDeviceInfoF.isConnectBLE()) ? false : true;
    }

    public final boolean v0() {
        return b36.a(this.i).w1();
    }

    public final boolean w0(int i) {
        return gjd.a(lo4.managerApi.f(tq5.a.c)).I5() && i != 1;
    }

    public boolean x0() {
        List<BTDevice> listD;
        BTDevice bTDevice;
        if (!TextUtils.isEmpty(this.i) && (listD = mz0.h().d()) != null && !listD.isEmpty()) {
            for (int i = 0; i < listD.size() && (bTDevice = listD.get(i)) != null; i++) {
                if (TextUtils.equals(this.i, bTDevice.getMac()) && bTDevice.isBleDevice()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final /* synthetic */ void y0(add addVar) throws Throwable {
        addVar.onNext(Boolean.valueOf(this.p.g()));
    }

    public final /* synthetic */ void z0(boolean z, add addVar) throws Throwable {
        this.p.z(z);
    }
}
