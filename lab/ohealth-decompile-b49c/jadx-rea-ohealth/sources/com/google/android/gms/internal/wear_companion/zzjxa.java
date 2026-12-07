package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
final class zzjxa extends AtomicLong implements zzjwr, ktl {
    final itl zza;
    final zzjxb zzb;
    boolean zzc;
    boolean zzd;
    zzjws zze;
    boolean zzf;
    volatile boolean zzg;
    long zzh;

    public zzjxa(itl itlVar, zzjxb zzjxbVar) {
        this.zza = itlVar;
        this.zzb = zzjxbVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void cancel() {
        if (this.zzg) {
            return;
        }
        this.zzg = true;
        this.zzb.zzf(this);
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void request(long j) {
        if (zzjwq.zzc(j)) {
            zzjwu.zzb(this, j);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjwr
    public final boolean zza(Object obj) {
        if (this.zzg) {
            return true;
        }
        if (zzjwy.zzb(obj)) {
            this.zza.onComplete();
            return true;
        }
        if (zzjwy.zzc(obj)) {
            this.zza.onError(zzjwy.zzd(obj));
            return true;
        }
        long j = get();
        if (j == 0) {
            cancel();
            this.zza.onError(new zzjtq("Could not deliver value due to lack of requests"));
            return true;
        }
        this.zza.onNext(obj);
        if (j == Long.MAX_VALUE) {
            return false;
        }
        decrementAndGet();
        return false;
    }

    public final void zzb(Object obj, long j) {
        if (this.zzg) {
            return;
        }
        if (!this.zzf) {
            synchronized (this) {
                try {
                    if (this.zzg) {
                        return;
                    }
                    if (this.zzh == j) {
                        return;
                    }
                    if (this.zzd) {
                        zzjws zzjwsVar = this.zze;
                        if (zzjwsVar == null) {
                            zzjwsVar = new zzjws(4);
                            this.zze = zzjwsVar;
                        }
                        zzjwsVar.zza(obj);
                        return;
                    }
                    this.zzc = true;
                    this.zzf = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        zza(obj);
    }
}
