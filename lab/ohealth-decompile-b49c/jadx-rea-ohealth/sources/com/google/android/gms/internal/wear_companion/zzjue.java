package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public enum zzjue implements zzjtj {
    DISPOSED;

    public static boolean zza(AtomicReference atomicReference) {
        zzjtj zzjtjVar;
        zzjtj zzjtjVar2 = (zzjtj) atomicReference.get();
        zzjue zzjueVar = DISPOSED;
        if (zzjtjVar2 == zzjueVar || (zzjtjVar = (zzjtj) atomicReference.getAndSet(zzjueVar)) == zzjueVar) {
            return false;
        }
        if (zzjtjVar == null) {
            return true;
        }
        zzjtjVar.zzd();
        return true;
    }

    public static void zzb() {
        zzjwz.zza(new zzjts("Disposable already set!"));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtj
    public final void zzd() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtj
    public final boolean zze() {
        return true;
    }
}
