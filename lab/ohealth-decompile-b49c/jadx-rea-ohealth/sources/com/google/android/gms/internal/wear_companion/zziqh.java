package com.google.android.gms.internal.wear_companion;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
final class zziqh extends zziqe {
    private static final zzipt zzb = new zziqf();
    private static final ThreadLocal zze = new zziqg();
    final AtomicInteger zza = new AtomicInteger();

    public static zziqe zza(zzirf zzirfVar, zzipr zziprVar) {
        Integer num = (Integer) zzirfVar.zzd(zzipl.zzc);
        if (num == null || num.intValue() <= 0) {
            return null;
        }
        zziqh zziqhVar = (zziqh) zzb.zzb(zziprVar, zzirfVar);
        return (((Random) zze.get()).nextInt(num.intValue()) == 0 ? zziqhVar.zza.incrementAndGet() : zziqhVar.zza.get()) > 0 ? zziqhVar : zziqe.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zziqe
    public final void zzb() {
        this.zza.decrementAndGet();
    }
}
