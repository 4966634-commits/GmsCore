package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class chq extends p4r {
    public final Map<String, Long> b;
    public final Map<String, Integer> c;
    public long d;

    public chq(bur burVar) {
        super(burVar);
        this.c = new ArrayMap();
        this.b = new ArrayMap();
    }

    public static /* synthetic */ void t(chq chqVar, String str, long j) {
        chqVar.i();
        ise.f(str);
        if (chqVar.c.isEmpty()) {
            chqVar.d = j;
        }
        Integer num = chqVar.c.get(str);
        if (num != null) {
            chqVar.c.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (chqVar.c.size() >= 100) {
            chqVar.zzj().G().a("Too many ads visible");
        } else {
            chqVar.c.put(str, 1);
            chqVar.b.put(str, Long.valueOf(j));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void w(long j) {
        Iterator<String> it = this.b.keySet().iterator();
        while (it.hasNext()) {
            this.b.put(it.next(), Long.valueOf(j));
        }
        if (this.b.isEmpty()) {
            return;
        }
        this.d = j;
    }

    public static /* synthetic */ void x(chq chqVar, String str, long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        chqVar.i();
        ise.f(str);
        Integer num = chqVar.c.get(str);
        if (num == null) {
            chqVar.zzj().B().b("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        was wasVarX = chqVar.n().x(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            chqVar.c.put(str, Integer.valueOf(iIntValue));
            return;
        }
        chqVar.c.remove(str);
        Long l = chqVar.b.get(str);
        if (l == null) {
            chqVar.zzj().B().a("First ad unit exposure time was never set");
        } else {
            long jLongValue = j - l.longValue();
            chqVar.b.remove(str);
            chqVar.v(str, jLongValue, wasVarX);
        }
        if (chqVar.c.isEmpty()) {
            long j2 = chqVar.d;
            if (j2 == 0) {
                chqVar.zzj().B().a("First ad exposure time was never set");
            } else {
                chqVar.r(j - j2, wasVarX);
                chqVar.d = 0L;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ fkq b() {
        return super.b();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ arq c() {
        return super.c();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ hkr d() {
        return super.d();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ ror e() {
        return super.e();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ lns f() {
        return super.f();
    }

    @Override // com.oplus.aiunit.vision.p4r, com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.oplus.aiunit.vision.p4r, com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void h() {
        super.h();
    }

    @Override // com.oplus.aiunit.vision.p4r, com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void i() {
        super.i();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ chq j() {
        return super.j();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ com.google.android.gms.measurement.internal.c k() {
        return super.k();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ wjr l() {
        return super.l();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ com.google.android.gms.measurement.internal.h m() {
        return super.m();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ ras n() {
        return super.n();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ xcs o() {
        return super.o();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ wis p() {
        return super.p();
    }

    @WorkerThread
    public final void q(long j) {
        was wasVarX = n().x(false);
        for (String str : this.b.keySet()) {
            v(str, j - this.b.get(str).longValue(), wasVarX);
        }
        if (!this.b.isEmpty()) {
            r(j - this.d, wasVarX);
        }
        w(j);
    }

    @WorkerThread
    public final void r(long j, was wasVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (wasVar == null) {
            zzj().F().a("Not logging ad exposure. No active activity");
            return;
        }
        if (j < 1000) {
            zzj().F().b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j);
        lns.S(wasVar, bundle, true);
        m().T0("am", "_xa", bundle);
    }

    public final void u(String str, long j) throws IllegalStateException {
        if (str == null || str.length() == 0) {
            zzj().B().a("Ad unit id must be a non-empty string");
        } else {
            zzl().y(new lyq(this, str, j));
        }
    }

    @WorkerThread
    public final void v(String str, long j, was wasVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (wasVar == null) {
            zzj().F().a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j < 1000) {
            zzj().F().b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j);
        lns.S(wasVar, bundle, true);
        m().T0("am", "_xu", bundle);
    }

    public final void y(String str, long j) throws IllegalStateException {
        if (str == null || str.length() == 0) {
            zzj().B().a("Ad unit id must be a non-empty string");
        } else {
            zzl().y(new nrq(this, str, j));
        }
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ y93 zzb() {
        return super.zzb();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ bkq zzd() {
        return super.zzd();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ nkr zzj() {
        return super.zzj();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ ntr zzl() {
        return super.zzl();
    }
}
