package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
final class zzipd extends zziqe {
    private static final zzipt zza = new zzipc();
    private final AtomicLong zzb = new AtomicLong(2147483647L);

    public static zziqe zza(zzirf zzirfVar, zzipr zziprVar) {
        Integer num = (Integer) zzirfVar.zzd(zzipl.zzb);
        if (num == null) {
            return null;
        }
        zzipd zzipdVar = (zzipd) zza.zzb(zziprVar, zzirfVar);
        return zzipdVar.zzb.incrementAndGet() >= ((long) num.intValue()) ? zzipdVar : zziqe.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zziqe
    public final void zzb() {
        this.zzb.set(0L);
    }
}
