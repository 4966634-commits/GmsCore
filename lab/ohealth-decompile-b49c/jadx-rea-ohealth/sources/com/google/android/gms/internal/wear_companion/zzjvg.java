package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
final class zzjvg extends zzjvc {
    final AtomicReference zzc;
    Throwable zzd;
    volatile boolean zze;
    final AtomicInteger zzf;

    public zzjvg(itl itlVar) {
        super(itlVar);
        this.zzc = new AtomicReference();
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
            this.zzc.set(obj);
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
            this.zzc.lazySet(null);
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
        AtomicReference atomicReference = this.zzc;
        int iAddAndGet = 1;
        do {
            long j = get();
            long j2 = 0;
            while (j2 != j) {
                if (this.zzb.zze()) {
                    atomicReference.lazySet(null);
                    return;
                }
                boolean z = this.zze;
                Object andSet = atomicReference.getAndSet(null);
                if (z) {
                    if (andSet == null) {
                        Throwable th = this.zzd;
                        if (th != null) {
                            zzf(th);
                            return;
                        } else {
                            zzc();
                            return;
                        }
                    }
                } else if (andSet == null) {
                    break;
                }
                itlVar.onNext(andSet);
                j2++;
            }
            if (j2 == j) {
                if (this.zzb.zze()) {
                    atomicReference.lazySet(null);
                    return;
                }
                boolean z2 = this.zze;
                Object obj = atomicReference.get();
                if (z2 && obj == null) {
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
