package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzal;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzfp;
import com.google.android.gms.measurement.internal.zzmu;
import com.google.android.gms.measurement.internal.zzno;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class xcs extends nlr {
    public final ags c;
    public zzfp d;
    public volatile Boolean e;
    public final wpq f;
    public final cks g;
    public final List<Runnable> h;
    public final wpq i;

    public xcs(bur burVar) {
        super(burVar);
        this.h = new ArrayList();
        this.g = new cks(burVar.zzb());
        this.c = new ags(this);
        this.f = new bds(this, burVar);
        this.i = new yes(this, burVar);
    }

    public static /* synthetic */ void I(xcs xcsVar, ComponentName componentName) {
        xcsVar.i();
        if (xcsVar.d != null) {
            xcsVar.d = null;
            xcsVar.zzj().F().b("Disconnected from device MeasurementService", componentName);
            xcsVar.i();
            xcsVar.T();
        }
    }

    @WorkerThread
    private final void K(Runnable runnable) throws IllegalStateException {
        i();
        if (a0()) {
            runnable.run();
        } else {
            if (this.h.size() >= 1000) {
                zzj().B().a("Discarding data. Max runnable queue size reached");
                return;
            }
            this.h.add(runnable);
            this.i.b(60000L);
            T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void f0() {
        i();
        zzj().F().b("Processing queued up service tasks", Integer.valueOf(this.h.size()));
        Iterator<Runnable> it = this.h.iterator();
        while (it.hasNext()) {
            try {
                it.next().run();
            } catch (RuntimeException e) {
                zzj().B().b("Task exception while flushing queue", e);
            }
        }
        this.h.clear();
        this.i.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void g0() {
        i();
        this.g.c();
        this.f.b(cuq.K.a(null).longValue());
    }

    public static /* synthetic */ void l0(xcs xcsVar) {
        xcsVar.i();
        if (xcsVar.a0()) {
            xcsVar.zzj().F().a("Inactivity, disconnecting from the service");
            xcsVar.U();
        }
    }

    @WorkerThread
    public final void A(zzdd zzddVar, String str, String str2) throws IllegalStateException {
        i();
        q();
        K(new sfs(this, str, str2, j0(false), zzddVar));
    }

    @WorkerThread
    public final void B(zzdd zzddVar, String str, String str2, boolean z) throws IllegalStateException {
        i();
        q();
        K(new lds(this, str, str2, j0(false), z, zzddVar));
    }

    @WorkerThread
    public final void C(zzac zzacVar) {
        ise.l(zzacVar);
        i();
        q();
        K(new kfs(this, true, j0(true), l().z(zzacVar), new zzac(zzacVar), zzacVar));
    }

    @WorkerThread
    public final void D(zzbf zzbfVar, String str) {
        ise.l(zzbfVar);
        i();
        q();
        K(new ofs(this, true, j0(true), l().A(zzbfVar), zzbfVar, str));
    }

    @WorkerThread
    public final void E(zzfp zzfpVar) {
        i();
        ise.l(zzfpVar);
        this.d = zzfpVar;
        g0();
        f0();
    }

    @WorkerThread
    public final void F(zzfp zzfpVar, AbstractSafeParcelable abstractSafeParcelable, com.google.android.gms.measurement.internal.zzn zznVar) throws Throwable {
        int size;
        i();
        q();
        int i = 100;
        int i2 = 0;
        while (i2 < 1001 && i == 100) {
            ArrayList arrayList = new ArrayList();
            List<AbstractSafeParcelable> listX = l().x(100);
            if (listX != null) {
                arrayList.addAll(listX);
                size = listX.size();
            } else {
                size = 0;
            }
            if (abstractSafeParcelable != null && size < 100) {
                arrayList.add(abstractSafeParcelable);
            }
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                AbstractSafeParcelable abstractSafeParcelable2 = (AbstractSafeParcelable) obj;
                if (abstractSafeParcelable2 instanceof zzbf) {
                    try {
                        zzfpVar.zza((zzbf) abstractSafeParcelable2, zznVar);
                    } catch (RemoteException e) {
                        zzj().B().b("Failed to send event to the service", e);
                    }
                } else if (abstractSafeParcelable2 instanceof zzno) {
                    try {
                        zzfpVar.zza((zzno) abstractSafeParcelable2, zznVar);
                    } catch (RemoteException e2) {
                        zzj().B().b("Failed to send user property to the service", e2);
                    }
                } else if (abstractSafeParcelable2 instanceof zzac) {
                    try {
                        zzfpVar.zza((zzac) abstractSafeParcelable2, zznVar);
                    } catch (RemoteException e3) {
                        zzj().B().b("Failed to send conditional user property to the service", e3);
                    }
                } else {
                    zzj().B().a("Discarding data. Unrecognized parcel type.");
                }
            }
            i2++;
            i = size;
        }
    }

    @WorkerThread
    public final void G(zzno zznoVar) {
        i();
        q();
        K(new pds(this, j0(true), l().B(zznoVar), zznoVar));
    }

    @WorkerThread
    public final void H(was wasVar) {
        i();
        q();
        K(new qes(this, wasVar));
    }

    @WorkerThread
    public final void L(AtomicReference<String> atomicReference) {
        i();
        q();
        K(new xds(this, atomicReference, j0(false)));
    }

    @WorkerThread
    public final void M(AtomicReference<List<zzmu>> atomicReference, Bundle bundle) {
        i();
        q();
        K(new tds(this, atomicReference, j0(false), bundle));
    }

    @WorkerThread
    public final void N(AtomicReference<List<zzac>> atomicReference, String str, String str2, String str3) throws IllegalStateException {
        i();
        q();
        K(new wfs(this, atomicReference, str, str2, str3, j0(false)));
    }

    @WorkerThread
    public final void O(AtomicReference<List<zzno>> atomicReference, String str, String str2, String str3, boolean z) throws IllegalStateException {
        i();
        q();
        K(new egs(this, atomicReference, str, str2, str3, j0(false), z));
    }

    @WorkerThread
    public final void P(boolean z) {
        i();
        q();
        if ((!ems.a() || !b().o(cuq.c1)) && z) {
            l().C();
        }
        if (c0()) {
            K(new cfs(this, j0(false)));
        }
    }

    @WorkerThread
    public final zzal Q() {
        i();
        q();
        zzfp zzfpVar = this.d;
        if (zzfpVar == null) {
            T();
            zzj().A().a("Failed to get consents; not connected to service yet.");
            return null;
        }
        com.google.android.gms.measurement.internal.zzn zznVarJ0 = j0(false);
        ise.l(zznVarJ0);
        try {
            zzal zzalVarZza = zzfpVar.zza(zznVarJ0);
            g0();
            return zzalVarZza;
        } catch (RemoteException e) {
            zzj().B().b("Failed to get consents; remote exception", e);
            return null;
        }
    }

    public final Boolean R() {
        return this.e;
    }

    @WorkerThread
    public final void S() {
        i();
        q();
        com.google.android.gms.measurement.internal.zzn zznVarJ0 = j0(true);
        l().D();
        K(new ees(this, zznVarJ0));
    }

    @WorkerThread
    public final void T() {
        i();
        q();
        if (a0()) {
            return;
        }
        if (e0()) {
            this.c.a();
            return;
        }
        if (b().Q()) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = zza().getPackageManager().queryIntentServices(new Intent().setClassName(zza(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            zzj().B().a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(zza(), "com.google.android.gms.measurement.AppMeasurementService"));
        this.c.b(intent);
    }

    @WorkerThread
    public final void U() {
        i();
        q();
        this.c.d();
        try {
            vy3.b().c(zza(), this.c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.d = null;
    }

    public final /* synthetic */ void V() {
        zzfp zzfpVar = this.d;
        if (zzfpVar == null) {
            zzj().B().a("Failed to send Dma consent settings to service");
            return;
        }
        try {
            com.google.android.gms.measurement.internal.zzn zznVarJ0 = j0(false);
            ise.l(zznVarJ0);
            zzfpVar.zzf(zznVarJ0);
            g0();
        } catch (RemoteException e) {
            zzj().B().b("Failed to send Dma consent settings to the service", e);
        }
    }

    public final /* synthetic */ void W() {
        zzfp zzfpVar = this.d;
        if (zzfpVar == null) {
            zzj().B().a("Failed to send storage consent settings to service");
            return;
        }
        try {
            com.google.android.gms.measurement.internal.zzn zznVarJ0 = j0(false);
            ise.l(zznVarJ0);
            zzfpVar.zzh(zznVarJ0);
            g0();
        } catch (RemoteException e) {
            zzj().B().b("Failed to send storage consent settings to the service", e);
        }
    }

    @WorkerThread
    public final void X() {
        i();
        q();
        com.google.android.gms.measurement.internal.zzn zznVarJ0 = j0(false);
        l().C();
        K(new aes(this, zznVarJ0));
    }

    @WorkerThread
    public final void Y() throws IllegalStateException {
        i();
        q();
        K(new Runnable() { // from class: com.oplus.aiunit.vision.fds
            @Override // java.lang.Runnable
            public final void run() {
                this.i.V();
            }
        });
    }

    @WorkerThread
    public final void Z() {
        i();
        q();
        K(new gfs(this, j0(true)));
    }

    @WorkerThread
    public final boolean a0() {
        i();
        q();
        return this.d != null;
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ fkq b() {
        return super.b();
    }

    @WorkerThread
    public final boolean b0() {
        i();
        q();
        return !e0() || f().D0() >= 200900;
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ arq c() {
        return super.c();
    }

    @WorkerThread
    public final boolean c0() {
        i();
        q();
        return !e0() || f().D0() >= cuq.q0.a(null).intValue();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ hkr d() {
        return super.d();
    }

    @WorkerThread
    public final boolean d0() {
        i();
        q();
        return !e0() || f().D0() >= 241200;
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ ror e() {
        return super.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f6  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e0() {
        boolean z;
        i();
        q();
        if (this.e == null) {
            i();
            q();
            Boolean boolI = e().I();
            if (boolI == null || !boolI.booleanValue()) {
                boolean z2 = false;
                if (k().x() == 1) {
                    z = true;
                    if (z && b().Q()) {
                        zzj().B().a("No way to upload. Consider using the full version of Analytics");
                    } else {
                        z2 = z;
                    }
                    if (z2) {
                        e().s(z);
                    }
                } else {
                    zzj().F().a("Checking service availability");
                    int iP = f().p(12451000);
                    if (iP != 0) {
                        if (iP != 1) {
                            if (iP != 2) {
                                if (iP == 3) {
                                    zzj().G().a("Service disabled");
                                } else if (iP == 9) {
                                    zzj().G().a("Service invalid");
                                } else if (iP != 18) {
                                    zzj().G().b("Unexpected service status", Integer.valueOf(iP));
                                } else {
                                    zzj().G().a("Service updating");
                                }
                                z = false;
                                z = false;
                            } else {
                                zzj().A().a("Service container out of date");
                                if (f().D0() >= 17443) {
                                    z = boolI == null;
                                    z = false;
                                }
                            }
                            if (z) {
                                z2 = z;
                                if (z2) {
                                }
                            }
                        } else {
                            zzj().F().a("Service missing");
                        }
                        z = true;
                        z = false;
                        if (z) {
                        }
                    } else {
                        zzj().F().a("Service available");
                    }
                    z = true;
                    if (z) {
                    }
                }
            }
            this.e = Boolean.valueOf(z);
        }
        return this.e.booleanValue();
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

    @WorkerThread
    public final void i0(boolean z) {
        i();
        q();
        if ((!ems.a() || !b().o(cuq.c1)) && z) {
            l().C();
        }
        K(new Runnable() { // from class: com.oplus.aiunit.vision.scs
            @Override // java.lang.Runnable
            public final void run() {
                this.i.W();
            }
        });
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ chq j() {
        return super.j();
    }

    @WorkerThread
    public final com.google.android.gms.measurement.internal.zzn j0(boolean z) {
        return k().w(z ? zzj().J() : null);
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
    public final void x(Bundle bundle) {
        i();
        q();
        K(new mes(this, j0(false), bundle));
    }

    @WorkerThread
    public final void y(zzdd zzddVar) throws IllegalStateException {
        i();
        q();
        K(new ies(this, j0(false), zzddVar));
    }

    @WorkerThread
    public final void z(zzdd zzddVar, zzbf zzbfVar, String str) throws IllegalStateException {
        i();
        q();
        if (f().p(12451000) == 0) {
            K(new ues(this, zzbfVar, str, zzddVar));
        } else {
            zzj().G().a("Not bundling data. Service unavailable or out of date");
            f().Q(zzddVar, new byte[0]);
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
