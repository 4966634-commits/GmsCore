package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.heytap.health.base.base.BaseActivity;
import com.op.proto.NightModeData;
import com.op.proto.RaiseWristData;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class xkf implements bd1 {
    public final pkf i;
    public final j11 j;
    public BaseActivity k;
    public int l;
    public qkf m;
    public qkf n;
    public ftc o;
    public ftc p;
    public int q;
    public rkf r;
    public agd s = new a();

    public class a extends t5c {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.t5c, com.oplus.aiunit.vision.agd
        public void a(int i, final int i2, byte[] bArr) {
            xkf.this.k.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.vkf
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.s(i2);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.t5c, com.oplus.aiunit.vision.agd
        public void b(int i, final int i2, byte[] bArr) {
            xkf.this.k.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.wkf
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.t(i2);
                }
            });
        }

        public final /* synthetic */ void s(int i) {
            xkf.this.o0(i);
        }

        public final /* synthetic */ void t(int i) {
            xkf.this.Z(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xkf(pkf pkfVar, Bundle bundle, int i) {
        this.i = pkfVar;
        this.l = i;
        j11 j11VarA = k11.a();
        this.j = j11VarA;
        j11VarA.c(1, this.s);
        this.k = (BaseActivity) pkfVar;
        this.r = new rkf(bundle);
        p0();
    }

    public final void Z(int i) {
        if (i == 10) {
            this.n.h(this.m);
        }
        if (i == 11) {
            this.p.g(this.o);
        }
        this.i.R2(i);
        c0();
    }

    public void c0() {
        ArrayList<okf> arrayList = new ArrayList<>();
        int i = this.l;
        if (i == 2) {
            r0(arrayList);
        } else if (i == 1) {
            q0(arrayList);
        }
        this.i.p(arrayList);
    }

    public void g(int i, boolean z) {
        if (i == -7) {
            v0(z);
            dxg.h("1000902", z ? blb.a : blb.b);
        } else if (i == -6) {
            x0(z);
            dxg.h("1000901", z ? blb.a : blb.b);
        } else {
            if (i != -5) {
                return;
            }
            w0(z);
        }
    }

    public void j0(int i) {
        this.q = i;
        if (i == -1) {
            this.i.d2(ed7.c(com.heytap.health.band.R$string.band_setting_start_time), this.m.e());
            return;
        }
        if (i == -2) {
            this.i.d2(ed7.c(com.heytap.health.band.R$string.band_setting_end_time), this.m.c());
        } else if (i == -3) {
            this.i.d2(ed7.c(com.heytap.health.band.R$string.band_setting_start_time), this.o.e());
        } else if (i == -4) {
            this.i.d2(ed7.c(com.heytap.health.band.R$string.band_setting_end_time), this.o.c());
        }
    }

    public final void o0(int i) {
        if (i == 10) {
            this.m.h(this.n);
            this.r.d(this.m);
            c0();
        } else if (i == 11) {
            this.o.g(this.p);
            this.r.e(this.o);
            c0();
        }
    }

    public void p0() {
        qkf qkfVarC = this.r.c();
        this.m = qkfVarC;
        this.n = qkfVarC.b();
        ftc ftcVarB = this.r.b();
        this.o = ftcVarB;
        this.p = ftcVarB.b();
    }

    public final void q0(ArrayList<okf> arrayList) {
        okf okfVar = new okf();
        okfVar.n(ed7.c(com.heytap.health.band.R$string.band_settings_raise_wrist));
        okfVar.m(true);
        okfVar.k(this.m.g());
        okfVar.l(-6);
        arrayList.add(okfVar);
        if (this.m.g()) {
            okf okfVar2 = new okf();
            okfVar2.n(ed7.c(com.heytap.health.band.R$string.band_raisewrist_allday));
            okfVar2.m(true);
            okfVar2.l(-7);
            okfVar2.k(this.m.f());
            okf okfVar3 = new okf();
            okfVar3.j(true);
            arrayList.add(okfVar2);
            arrayList.add(okfVar3);
            if (this.m.f()) {
                return;
            }
            okf okfVar4 = new okf();
            okfVar4.n(ed7.c(com.heytap.health.band.R$string.band_setting_start_time));
            okfVar4.o(this.m.e());
            okfVar4.l(-1);
            okf okfVar5 = new okf();
            okfVar5.n(ed7.c(com.heytap.health.band.R$string.band_setting_end_time));
            okfVar5.o(this.m.c());
            okfVar5.l(-2);
            new okf().j(true);
            arrayList.add(okfVar4);
            arrayList.add(okfVar5);
        }
    }

    public final void r0(ArrayList<okf> arrayList) {
        okf okfVar = new okf();
        okfVar.n(ed7.c(com.heytap.health.band.R$string.band_raisewrist_nightmode));
        okfVar.i(ed7.c(com.heytap.health.band.R$string.band_raisewrist_nightmode_desc_i));
        okfVar.m(true);
        okfVar.k(this.o.f());
        okfVar.l(-5);
        arrayList.add(okfVar);
        if (this.o.f()) {
            okf okfVar2 = new okf();
            okfVar2.j(true);
            okf okfVar3 = new okf();
            okfVar3.n(ed7.c(com.heytap.health.band.R$string.band_setting_start_time));
            okfVar3.o(this.o.e());
            okfVar3.l(-3);
            okf okfVar4 = new okf();
            okfVar4.n(ed7.c(com.heytap.health.band.R$string.band_setting_end_time));
            okfVar4.o(this.o.c());
            okfVar4.l(-4);
            arrayList.add(okfVar2);
            arrayList.add(okfVar3);
            arrayList.add(okfVar4);
        }
    }

    public void s0() {
        j11 j11Var = this.j;
        if (j11Var != null) {
            j11Var.i(1, this.s);
        }
    }

    public void t0() {
        this.i.S4();
        ArrayList arrayList = new ArrayList();
        if (this.p.c() < this.p.e()) {
            NightModeData.time_range time_rangeVarBuild = NightModeData.time_range.newBuilder().setStartTime(this.p.e()).setEndTime(rdn.f(23, 59)).build();
            NightModeData.time_range time_rangeVarBuild2 = NightModeData.time_range.newBuilder().setStartTime(rdn.f(0, 0)).setEndTime(this.p.c()).build();
            arrayList.add(time_rangeVarBuild);
            arrayList.add(time_rangeVarBuild2);
        } else {
            arrayList.add(NightModeData.time_range.newBuilder().setStartTime(this.p.e()).setEndTime(this.p.c()).build());
        }
        this.j.b(new MessageEvent(1, 11, NightModeData.night_mode_enable_t.newBuilder().setSw(this.p.f() ? 1 : 0).addAllTimeSets(arrayList).build().toByteArray()));
    }

    public void u0() {
        this.i.S4();
        f2b.n("=======================sendBleRaiseWirst start =========");
        ArrayList arrayList = new ArrayList();
        if (this.n.f()) {
            arrayList.add(RaiseWristData.time_range_t.newBuilder().setStartTime(rdn.f(0, 0)).setEndTime(rdn.f(23, 59)).build());
        } else if (this.n.c() < this.n.e()) {
            RaiseWristData.time_range_t time_range_tVarBuild = RaiseWristData.time_range_t.newBuilder().setStartTime(this.n.e()).setEndTime(rdn.f(23, 59)).build();
            RaiseWristData.time_range_t time_range_tVarBuild2 = RaiseWristData.time_range_t.newBuilder().setStartTime(rdn.f(0, 0)).setEndTime(this.n.c()).build();
            arrayList.add(time_range_tVarBuild);
            arrayList.add(time_range_tVarBuild2);
        } else {
            arrayList.add(RaiseWristData.time_range_t.newBuilder().setStartTime(this.n.e()).setEndTime(this.n.c()).build());
        }
        this.j.b(new MessageEvent(1, 10, RaiseWristData.auto_light_screen_enable_t.newBuilder().setSw(this.n.g() ? 1 : 0).addAllTimeSets(arrayList).build().toByteArray()));
        f2b.n("=======================sendBleRaiseWirst end =========");
    }

    public void v0(boolean z) {
        this.n.i(z);
        u0();
    }

    public void w0(boolean z) {
        this.p.i(z);
        t0();
    }

    public void x0(boolean z) {
        this.n.k(z);
        u0();
    }

    public void y0(int i) {
        f2b.o("time", "postion=" + this.q + ";time=" + i);
        int i2 = this.q;
        if (i2 == -1) {
            this.n.l(i);
            u0();
            dxg.h("1000903", i + "");
            return;
        }
        if (i2 == -2) {
            this.n.j(i);
            u0();
            dxg.h("1000904", i + "");
            return;
        }
        if (i2 == -3) {
            this.p.j(i);
            t0();
        } else if (i2 == -4) {
            this.p.h(i);
            t0();
        }
    }
}
