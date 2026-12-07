package com.google.android.gms.measurement.internal;

import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.BinderThread;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzc;
import com.oplus.aiunit.vision.ayr;
import com.oplus.aiunit.vision.azr;
import com.oplus.aiunit.vision.bwr;
import com.oplus.aiunit.vision.cns;
import com.oplus.aiunit.vision.fwr;
import com.oplus.aiunit.vision.fyr;
import com.oplus.aiunit.vision.hrq;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.jvr;
import com.oplus.aiunit.vision.jwr;
import com.oplus.aiunit.vision.kyr;
import com.oplus.aiunit.vision.kzr;
import com.oplus.aiunit.vision.l0s;
import com.oplus.aiunit.vision.lns;
import com.oplus.aiunit.vision.myn;
import com.oplus.aiunit.vision.nkr;
import com.oplus.aiunit.vision.owr;
import com.oplus.aiunit.vision.pyr;
import com.oplus.aiunit.vision.rvr;
import com.oplus.aiunit.vision.sxr;
import com.oplus.aiunit.vision.twr;
import com.oplus.aiunit.vision.tyr;
import com.oplus.aiunit.vision.vjq;
import com.oplus.aiunit.vision.wvr;
import com.oplus.aiunit.vision.wxr;
import com.oplus.aiunit.vision.yyr;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes3.dex */
public final class zzhn extends zzfo {
    private final n zza;
    private Boolean zzb;
    private String zzc;

    public zzhn(n nVar) {
        this(nVar, null);
    }

    private final void zzd(zzbf zzbfVar, zzn zznVar) throws IOException {
        this.zza.p0();
        this.zza.q(zzbfVar, zznVar);
    }

    @VisibleForTesting
    public final zzbf zzb(zzbf zzbfVar, zzn zznVar) {
        zzba zzbaVar;
        if (!"_cmp".equals(zzbfVar.zza) || (zzbaVar = zzbfVar.zzb) == null || zzbaVar.zza() == 0) {
            return zzbfVar;
        }
        String strZzd = zzbfVar.zzb.zzd("_cis");
        if (!"referrer broadcast".equals(strZzd) && !"referrer API".equals(strZzd)) {
            return zzbfVar;
        }
        this.zza.zzj().E().b("Event has been filtered ", zzbfVar.toString());
        return new zzbf("_cmpx", zzbfVar.zzb, zzbfVar.zzc, zzbfVar.zzd);
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final void zzc(zzn zznVar) throws IllegalStateException {
        zzb(zznVar, false);
        zzb(new wvr(this, zznVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final void zze(zzn zznVar) throws IllegalStateException {
        ise.f(zznVar.zza);
        ise.l(zznVar.zzt);
        zza(new wxr(this, zznVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final void zzf(final zzn zznVar) throws IllegalStateException {
        ise.f(zznVar.zza);
        ise.l(zznVar.zzt);
        zza(new Runnable() { // from class: com.oplus.aiunit.vision.avr
            @Override // java.lang.Runnable
            public final void run() throws IOException, NumberFormatException {
                this.i.zzi(zznVar);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final void zzg(zzn zznVar) throws IllegalStateException {
        zzb(zznVar, false);
        zzb(new jvr(this, zznVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final void zzh(final zzn zznVar) throws IllegalStateException {
        ise.f(zznVar.zza);
        ise.l(zznVar.zzt);
        zza(new Runnable() { // from class: com.oplus.aiunit.vision.evr
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.i.zzj(zznVar);
            }
        });
    }

    public final /* synthetic */ void zzi(zzn zznVar) throws IOException, NumberFormatException {
        this.zza.p0();
        this.zza.b0(zznVar);
    }

    public final /* synthetic */ void zzj(zzn zznVar) throws IOException {
        this.zza.p0();
        this.zza.d0(zznVar);
    }

    private zzhn(n nVar, String str) {
        ise.l(nVar);
        this.zza = nVar;
        this.zzc = null;
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final zzal zza(zzn zznVar) throws IllegalStateException {
        zzb(zznVar, false);
        ise.f(zznVar.zza);
        try {
            return (zzal) this.zza.zzl().w(new kyr(this, zznVar)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            this.zza.zzj().B().c("Failed to get consent. appId", nkr.q(zznVar.zza), e);
            return new zzal(null);
        }
    }

    public final void zzc(zzbf zzbfVar, zzn zznVar) throws IOException {
        boolean zD;
        if (!this.zza.i0().S(zznVar.zza)) {
            zzd(zzbfVar, zznVar);
            return;
        }
        this.zza.zzj().F().b("EES config found for", zznVar.zza);
        d dVarI0 = this.zza.i0();
        String str = zznVar.zza;
        hrq hrqVar = TextUtils.isEmpty(str) ? null : dVarI0.j.get(str);
        if (hrqVar == null) {
            this.zza.zzj().F().b("EES not loaded for", zznVar.zza);
            zzd(zzbfVar, zznVar);
            return;
        }
        try {
            Map<String, Object> mapK = this.zza.n0().K(zzbfVar.zzb.zzb(), true);
            String strA = l0s.a(zzbfVar.zza);
            if (strA == null) {
                strA = zzbfVar.zza;
            }
            zD = hrqVar.d(new vjq(strA, zzbfVar.zzd, mapK));
        } catch (zzc unused) {
            this.zza.zzj().B().c("EES error. appId, eventName", zznVar.zzb, zzbfVar.zza);
            zD = false;
        }
        if (!zD) {
            this.zza.zzj().F().b("EES was not applied to event", zzbfVar.zza);
            zzd(zzbfVar, zznVar);
            return;
        }
        if (hrqVar.g()) {
            this.zza.zzj().F().b("EES edited event", zzbfVar.zza);
            zzd(this.zza.n0().B(hrqVar.a().d()), zznVar);
        } else {
            zzd(zzbfVar, zznVar);
        }
        if (hrqVar.f()) {
            for (vjq vjqVar : hrqVar.a().f()) {
                this.zza.zzj().F().b("EES logging created event", vjqVar.e());
                zzd(this.zza.n0().B(vjqVar), zznVar);
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final void zzd(zzn zznVar) throws IllegalStateException {
        ise.f(zznVar.zza);
        zza(zznVar.zza, false);
        zzb(new ayr(this, zznVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final String zzb(zzn zznVar) {
        zzb(zznVar, false);
        return this.zza.P(zznVar);
    }

    @BinderThread
    private final void zzb(zzn zznVar, boolean z) {
        ise.l(zznVar);
        ise.f(zznVar.zza);
        zza(zznVar.zza, false);
        this.zza.o0().f0(zznVar.zzb, zznVar.zzp);
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final List<zzmu> zza(zzn zznVar, Bundle bundle) {
        zzb(zznVar, false);
        ise.l(zznVar.zza);
        try {
            return (List) this.zza.zzl().r(new yyr(this, zznVar, bundle)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.zza.zzj().B().c("Failed to get trigger URIs. appId", nkr.q(zznVar.zza), e);
            return Collections.EMPTY_LIST;
        }
    }

    @VisibleForTesting
    private final void zzb(Runnable runnable) throws IllegalStateException {
        ise.l(runnable);
        if (this.zza.zzl().E()) {
            runnable.run();
        } else {
            this.zza.zzl().y(runnable);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final List<zzno> zza(zzn zznVar, boolean z) {
        zzb(zznVar, false);
        String str = zznVar.zza;
        ise.l(str);
        try {
            List<cns> list = (List) this.zza.zzl().r(new kzr(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (cns cnsVar : list) {
                if (z || !lns.E0(cnsVar.c)) {
                    arrayList.add(new zzno(cnsVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.zza.zzj().B().c("Failed to get user properties. appId", nkr.q(zznVar.zza), e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final List<zzac> zza(String str, String str2, zzn zznVar) {
        zzb(zznVar, false);
        String str3 = zznVar.zza;
        ise.l(str3);
        try {
            return (List) this.zza.zzl().r(new sxr(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.zza.zzj().B().b("Failed to get conditional user properties", e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final List<zzac> zza(String str, String str2, String str3) {
        zza(str, true);
        try {
            return (List) this.zza.zzl().r(new twr(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.zza.zzj().B().b("Failed to get conditional user properties as", e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final List<zzno> zza(String str, String str2, boolean z, zzn zznVar) {
        zzb(zznVar, false);
        String str3 = zznVar.zza;
        ise.l(str3);
        try {
            List<cns> list = (List) this.zza.zzl().r(new owr(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (cns cnsVar : list) {
                if (z || !lns.E0(cnsVar.c)) {
                    arrayList.add(new zzno(cnsVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.zza.zzj().B().c("Failed to query user properties. appId", nkr.q(zznVar.zza), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final List<zzno> zza(String str, String str2, String str3, boolean z) {
        zza(str, true);
        try {
            List<cns> list = (List) this.zza.zzl().r(new jwr(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (cns cnsVar : list) {
                if (z || !lns.E0(cnsVar.c)) {
                    arrayList.add(new zzno(cnsVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.zza.zzj().B().c("Failed to get user properties as. appId", nkr.q(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    @BinderThread
    private final void zza(String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            if (z) {
                try {
                    if (this.zzb == null) {
                        this.zzb = Boolean.valueOf("com.google.android.gms".equals(this.zzc) || myn.a(this.zza.zza(), Binder.getCallingUid()) || com.google.android.gms.common.d.a(this.zza.zza()).c(Binder.getCallingUid()));
                    }
                    if (this.zzb.booleanValue()) {
                        return;
                    }
                } catch (SecurityException e) {
                    this.zza.zzj().B().b("Measurement Service called with invalid calling package. appId", nkr.q(str));
                    throw e;
                }
            }
            if (this.zzc == null && com.google.android.gms.common.c.uidHasPackageName(this.zza.zza(), Binder.getCallingUid(), str)) {
                this.zzc = str;
            }
            if (str.equals(this.zzc)) {
                return;
            } else {
                throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
            }
        }
        this.zza.zzj().B().a("Measurement Service called without app package");
        throw new SecurityException("Measurement Service called without app package");
    }

    public final /* synthetic */ void zza(String str, Bundle bundle) {
        this.zza.c0().d0(str, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final void zza(zzbf zzbfVar, zzn zznVar) throws IllegalStateException {
        ise.l(zzbfVar);
        zzb(zznVar, false);
        zzb(new fyr(this, zzbfVar, zznVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final void zza(zzbf zzbfVar, String str, String str2) throws IllegalStateException {
        ise.l(zzbfVar);
        ise.f(str);
        zza(str, true);
        zzb(new tyr(this, zzbfVar, str));
    }

    @VisibleForTesting
    private final void zza(Runnable runnable) throws IllegalStateException {
        ise.l(runnable);
        if (this.zza.zzl().E()) {
            runnable.run();
        } else {
            this.zza.zzl().B(runnable);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final void zza(zzac zzacVar, zzn zznVar) throws IllegalStateException {
        ise.l(zzacVar);
        ise.l(zzacVar.zzc);
        zzb(zznVar, false);
        zzac zzacVar2 = new zzac(zzacVar);
        zzacVar2.zza = zznVar.zza;
        zzb(new fwr(this, zzacVar2, zznVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final void zza(zzac zzacVar) throws IllegalStateException {
        ise.l(zzacVar);
        ise.l(zzacVar.zzc);
        ise.f(zzacVar.zza);
        zza(zzacVar.zza, true);
        zzb(new bwr(this, new zzac(zzacVar)));
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final void zza(long j, String str, String str2, String str3) throws IllegalStateException {
        zzb(new rvr(this, str2, str3, str, j));
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final void zza(final Bundle bundle, zzn zznVar) throws IllegalStateException {
        zzb(zznVar, false);
        final String str = zznVar.zza;
        ise.l(str);
        zzb(new Runnable() { // from class: com.oplus.aiunit.vision.ovr
            @Override // java.lang.Runnable
            public final void run() {
                this.i.zza(str, bundle);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final void zza(zzno zznoVar, zzn zznVar) throws IllegalStateException {
        ise.l(zznoVar);
        zzb(zznVar, false);
        zzb(new azr(this, zznoVar, zznVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzfp
    @BinderThread
    public final byte[] zza(zzbf zzbfVar, String str) {
        ise.f(str);
        ise.l(zzbfVar);
        zza(str, true);
        this.zza.zzj().A().b("Log and bundle. event", this.zza.e0().c(zzbfVar.zza));
        long jNanoTime = this.zza.zzb().nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) this.zza.zzl().w(new pyr(this, zzbfVar, str)).get();
            if (bArr == null) {
                this.zza.zzj().B().b("Log and bundle returned null. appId", nkr.q(str));
                bArr = new byte[0];
            }
            this.zza.zzj().A().d("Log and bundle processed. event, size, time_ms", this.zza.e0().c(zzbfVar.zza), Integer.valueOf(bArr.length), Long.valueOf((this.zza.zzb().nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException | ExecutionException e) {
            this.zza.zzj().B().d("Failed to log and bundle. appId, event, error", nkr.q(str), this.zza.e0().c(zzbfVar.zza), e);
            return null;
        }
    }
}
