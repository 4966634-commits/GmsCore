package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.qxe;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public enum zzjwq implements ktl {
    CANCELLED;

    public static boolean zza(ktl ktlVar, ktl ktlVar2) {
        if (ktlVar2 == null) {
            zzjwz.zza(new NullPointerException("next is null"));
            return false;
        }
        if (ktlVar == null) {
            return true;
        }
        ktlVar2.cancel();
        zzb();
        return false;
    }

    public static void zzb() {
        zzjwz.zza(new zzjts("Subscription already set!"));
    }

    public static boolean zzc(long j) {
        if (j > 0) {
            return true;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 26);
        sb.append("n > 0 required but it was ");
        sb.append(j);
        zzjwz.zza(new IllegalArgumentException(sb.toString()));
        return false;
    }

    public static boolean zzd(AtomicReference atomicReference, ktl ktlVar) {
        zzjuv.zza(ktlVar, "s is null");
        if (qxe.a(atomicReference, null, ktlVar)) {
            return true;
        }
        ktlVar.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        zzb();
        return false;
    }

    public static boolean zze(AtomicReference atomicReference) {
        ktl ktlVar;
        ktl ktlVar2 = (ktl) atomicReference.get();
        zzjwq zzjwqVar = CANCELLED;
        if (ktlVar2 == zzjwqVar || (ktlVar = (ktl) atomicReference.getAndSet(zzjwqVar)) == zzjwqVar) {
            return false;
        }
        if (ktlVar == null) {
            return true;
        }
        ktlVar.cancel();
        return true;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void cancel() {
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void request(long j) {
    }
}
