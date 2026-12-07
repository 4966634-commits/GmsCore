package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
final class zzjvd extends zzjvc {
    final zzjwi zzc;
    Throwable zzd;
    volatile boolean zze;
    final AtomicInteger zzf;

    public zzjvd(itl itlVar, int i) {
        super(itlVar);
        this.zzc = new zzjwi(i);
        this.zzf = new AtomicInteger();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtb
    public final void zza(Object obj) {
        if (this.zze || this.zzb.zze()) {
            return;
        }
        if (obj == null) {
            zzd(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
        } else {
            this.zzc.zza(obj);
            zzi();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjvc
    public final boolean zze(Throwable th) {
        if (this.zze || this.zzb.zze()) {
            return false;
        }
        this.zzd = th;
        this.zze = true;
        zzi();
        return true;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjvc
    public final void zzg() {
        if (this.zzf.getAndIncrement() == 0) {
            this.zzc.zzc();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjvc
    public final void zzh() {
        zzi();
    }

    public final void zzi() {
        AtomicInteger atomicInteger = this.zzf;
        if (atomicInteger.getAndIncrement() != 0) {
            return;
        }
        itl itlVar = this.zza;
        zzjwi zzjwiVar = this.zzc;
        int iAddAndGet = 1;
        do {
            long j = get();
            long j2 = 0;
            while (j2 != j) {
                if (this.zzb.zze()) {
                    zzjwiVar.zzc();
                    return;
                }
                boolean z = this.zze;
                Object objZzb = zzjwiVar.zzb();
                if (z) {
                    if (objZzb == null) {
                        Throwable th = this.zzd;
                        if (th != null) {
                            zzf(th);
                            return;
                        } else {
                            zzc();
                            return;
                        }
                    }
                } else if (objZzb == null) {
                    break;
                }
                itlVar.onNext(objZzb);
                j2++;
            }
            if (j2 == j) {
                if (this.zzb.zze()) {
                    zzjwiVar.zzc();
                    return;
                }
                boolean z2 = this.zze;
                boolean zZzd = zzjwiVar.zzd();
                if (z2 && zZzd) {
                    Throwable th2 = this.zzd;
                    if (th2 != null) {
                        zzf(th2);
                        return;
                    } else {
                        zzc();
                        return;
                    }
                }
            }
            if (j2 != 0) {
                zzjwu.zzc(this, j2);
            }
            iAddAndGet = atomicInteger.addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }
}
