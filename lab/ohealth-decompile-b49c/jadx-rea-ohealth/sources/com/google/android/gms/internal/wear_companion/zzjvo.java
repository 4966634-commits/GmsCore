package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
final class zzjvo extends AtomicInteger implements zzjtf, ktl {
    final itl zza;
    ktl zzb;
    volatile boolean zzc;
    Throwable zzd;
    volatile boolean zze;
    final AtomicLong zzf = new AtomicLong();
    final AtomicReference zzg = new AtomicReference();

    public zzjvo(itl itlVar) {
        this.zza = itlVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void cancel() {
        if (this.zze) {
            return;
        }
        this.zze = true;
        this.zzb.cancel();
        if (getAndIncrement() == 0) {
            this.zzg.lazySet(null);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onComplete() {
        this.zzc = true;
        zza();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onError(Throwable th) {
        this.zzd = th;
        this.zzc = true;
        zza();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onNext(Object obj) {
        this.zzg.lazySet(obj);
        zza();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onSubscribe(ktl ktlVar) {
        if (zzjwq.zza(this.zzb, ktlVar)) {
            this.zzb = ktlVar;
            this.zza.onSubscribe(this);
            ktlVar.request(Long.MAX_VALUE);
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void request(long j) {
        if (zzjwq.zzc(j)) {
            zzjwu.zzb(this.zzf, j);
            zza();
        }
    }

    public final void zza() {
        if (getAndIncrement() != 0) {
            return;
        }
        itl itlVar = this.zza;
        AtomicLong atomicLong = this.zzf;
        AtomicReference atomicReference = this.zzg;
        int iAddAndGet = 1;
        do {
            long j = 0;
            while (true) {
                if (j == atomicLong.get()) {
                    break;
                }
                boolean z = this.zzc;
                Object andSet = atomicReference.getAndSet(null);
                boolean z2 = andSet == null;
                if (zzb(z, z2, itlVar, atomicReference)) {
                    return;
                }
                if (z2) {
                    break;
                }
                itlVar.onNext(andSet);
                j++;
            }
            if (j == atomicLong.get()) {
                if (zzb(this.zzc, atomicReference.get() == null, itlVar, atomicReference)) {
                    return;
                }
            }
            if (j != 0) {
                zzjwu.zzc(atomicLong, j);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    public final boolean zzb(boolean z, boolean z2, itl itlVar, AtomicReference atomicReference) {
        if (this.zze) {
            atomicReference.lazySet(null);
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.zzd;
        if (th != null) {
            atomicReference.lazySet(null);
            itlVar.onError(th);
            return true;
        }
        if (!z2) {
            return false;
        }
        itlVar.onComplete();
        return true;
    }
}
