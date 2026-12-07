package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
final class zzjvv extends AtomicLong implements zzjtj, ktl {
    final zzjwa zza;
    final itl zzb;
    Object zzc;
    final AtomicLong zzd = new AtomicLong();
    boolean zze;
    boolean zzf;

    public zzjvv(zzjwa zzjwaVar, itl itlVar) {
        this.zza = zzjwaVar;
        this.zzb = itlVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void cancel() {
        zzd();
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void request(long j) {
        long j2;
        if (zzjwq.zzc(j)) {
            while (true) {
                j2 = get();
                if (j2 == Long.MIN_VALUE) {
                    j2 = Long.MIN_VALUE;
                    break;
                } else if (j2 == Long.MAX_VALUE) {
                    j2 = Long.MAX_VALUE;
                    break;
                } else if (compareAndSet(j2, zzjwu.zza(j2, j))) {
                    break;
                }
            }
            if (j2 != Long.MIN_VALUE) {
                zzjwu.zzb(this.zzd, j);
                zzjwa zzjwaVar = this.zza;
                zzjwaVar.zzb();
                zzjwaVar.zza.zzf(this);
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtj
    public final void zzd() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            zzjwa zzjwaVar = this.zza;
            zzjwaVar.zza(this);
            zzjwaVar.zzb();
            this.zzc = null;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtj
    public final boolean zze() {
        return get() == Long.MIN_VALUE;
    }
}
