package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
final class zzjvr extends AtomicBoolean implements zzjtf, ktl {
    final itl zza;
    final zzjvs zzb;
    final zzjvq zzc;
    ktl zzd;

    public zzjvr(itl itlVar, zzjvs zzjvsVar, zzjvq zzjvqVar) {
        this.zza = itlVar;
        this.zzb = zzjvsVar;
        this.zzc = zzjvqVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void cancel() {
        this.zzd.cancel();
        if (compareAndSet(false, true)) {
            zzjvs zzjvsVar = this.zzb;
            zzjvq zzjvqVar = this.zzc;
            synchronized (zzjvsVar) {
                try {
                    zzjvq zzjvqVar2 = zzjvsVar.zze;
                    if (zzjvqVar2 != null && zzjvqVar2 == zzjvqVar) {
                        long j = zzjvqVar.zzc - 1;
                        zzjvqVar.zzc = j;
                        if (j == 0 && zzjvqVar.zzd) {
                            zzjvsVar.zze(zzjvqVar);
                        }
                    }
                } finally {
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onComplete() {
        if (compareAndSet(false, true)) {
            this.zzb.zzd(this.zzc);
            this.zza.onComplete();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onError(Throwable th) {
        if (!compareAndSet(false, true)) {
            zzjwz.zza(th);
        } else {
            this.zzb.zzd(this.zzc);
            this.zza.onError(th);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onNext(Object obj) {
        this.zza.onNext(obj);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onSubscribe(ktl ktlVar) {
        if (zzjwq.zza(this.zzd, ktlVar)) {
            this.zzd = ktlVar;
            this.zza.onSubscribe(this);
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void request(long j) {
        this.zzd.request(j);
    }
}
