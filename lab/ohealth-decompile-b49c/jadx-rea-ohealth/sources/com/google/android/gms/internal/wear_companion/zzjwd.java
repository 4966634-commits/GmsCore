package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.qxe;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class zzjwd extends zzjtu implements zzjuf {
    static final Callable zzg = new zzjvu();
    final zzjtc zzc;
    final AtomicReference zzd;
    final Callable zze;
    final j4f zzf;

    private zzjwd(j4f j4fVar, zzjtc zzjtcVar, AtomicReference atomicReference, Callable callable) {
        this.zzf = j4fVar;
        this.zzc = zzjtcVar;
        this.zzd = atomicReference;
        this.zze = callable;
    }

    public static zzjtu zzd(zzjtc zzjtcVar, int i) {
        zzjvy zzjvyVar = new zzjvy(1);
        AtomicReference atomicReference = new AtomicReference();
        zzjwd zzjwdVar = new zzjwd(new zzjvz(atomicReference, zzjvyVar), zzjtcVar, atomicReference, zzjvyVar);
        zzjwz.zze(zzjwdVar);
        return zzjwdVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjuf
    public final void zza(zzjtj zzjtjVar) {
        qxe.a(this.zzd, (zzjwa) zzjtjVar, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtc
    public final void zzc(itl itlVar) {
        this.zzf.subscribe(itlVar);
    }
}
