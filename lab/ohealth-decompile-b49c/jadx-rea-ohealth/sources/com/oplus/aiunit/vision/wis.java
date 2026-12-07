package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.WorkerThread;

/* loaded from: classes3.dex */
public final class wis extends nlr {
    public Handler c;
    public boolean d;
    public final vjs e;
    public final pjs f;
    public final zis g;

    public wis(bur burVar) {
        super(burVar);
        this.d = true;
        this.e = new vjs(this);
        this.f = new pjs(this);
        this.g = new zis(this);
    }

    public static /* synthetic */ void D(wis wisVar, long j) {
        wisVar.i();
        wisVar.B();
        wisVar.zzj().F().b("Activity resumed, time", Long.valueOf(j));
        if (wisVar.b().o(cuq.I0)) {
            if (wisVar.b().O() || wisVar.d) {
                wisVar.f.f(j);
            }
        } else if (wisVar.b().O() || wisVar.e().u.b()) {
            wisVar.f.f(j);
        }
        wisVar.g.a();
        vjs vjsVar = wisVar.e;
        vjsVar.a.i();
        if (vjsVar.a.a.k()) {
            vjsVar.b(vjsVar.a.zzb().currentTimeMillis(), false);
        }
    }

    public static /* synthetic */ void x(wis wisVar, long j) {
        wisVar.i();
        wisVar.B();
        wisVar.zzj().F().b("Activity paused, time", Long.valueOf(j));
        wisVar.g.b(j);
        if (wisVar.b().O()) {
            wisVar.f.e(j);
        }
    }

    @WorkerThread
    public final boolean A() {
        i();
        return this.d;
    }

    @WorkerThread
    public final void B() {
        i();
        if (this.c == null) {
            this.c = new c4r(Looper.getMainLooper());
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

    @Override // com.oplus.aiunit.vision.nlr
    public final boolean v() {
        return false;
    }

    @WorkerThread
    public final void y(boolean z) {
        i();
        this.d = z;
    }

    public final boolean z(boolean z, boolean z2, long j) {
        return this.f.d(z, z2, j);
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
