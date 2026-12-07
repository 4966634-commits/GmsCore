package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
final class zzipg extends zziqe {
    private static final zzipt zza = new zzipe();
    private final AtomicLong zzb = new AtomicLong(-1);

    public static zziqe zza(zzirf zzirfVar, zzipr zziprVar, long j) {
        if (((zzipf) zzirfVar.zzd(zzipl.zzd)) == null) {
            return null;
        }
        zzipg zzipgVar = (zzipg) zza.zzb(zziprVar, zzirfVar);
        zzitq.zzb(j >= 0, "timestamp cannot be negative");
        AtomicLong atomicLong = zzipgVar.zzb;
        long j2 = atomicLong.get();
        if (j2 >= 0) {
            throw null;
        }
        atomicLong.compareAndSet(j2, -j);
        return zzipgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zziqe
    public final void zzb() {
        AtomicLong atomicLong = this.zzb;
        atomicLong.set(Math.max(-atomicLong.get(), 0L));
    }
}
