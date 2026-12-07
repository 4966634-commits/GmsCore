package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
final class zziqd {
    private static final zzipt zza = new zziqc();
    private final AtomicBoolean zzb = new AtomicBoolean();
    private final AtomicInteger zzc = new AtomicInteger();

    private zziqd() {
    }

    public static int zza(zziqe zziqeVar, zzipr zziprVar, zzirf zzirfVar) {
        zziqd zziqdVar = (zziqd) zza.zzb(zziprVar, zzirfVar);
        int iIncrementAndGet = zziqdVar.zzc.incrementAndGet();
        if (zziqeVar == zziqe.zzc || !zziqdVar.zzb.compareAndSet(false, true)) {
            return -1;
        }
        try {
            zziqeVar.zzb();
            zziqdVar.zzb.set(false);
            zziqdVar.zzc.addAndGet(-iIncrementAndGet);
            return iIncrementAndGet - 1;
        } catch (Throwable th) {
            zziqdVar.zzb.set(false);
            throw th;
        }
    }

    public /* synthetic */ zziqd(byte[] bArr) {
    }
}
