package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.qxe;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class zzjuz extends AtomicReference implements zzjth, zzjtj {
    final zzjtz zza;
    final zzjtz zzb;

    public zzjuz(zzjtz zzjtzVar, zzjtz zzjtzVar2) {
        this.zza = zzjtzVar;
        this.zzb = zzjtzVar2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjth
    public final void zza(zzjtj zzjtjVar) {
        zzjue zzjueVar = zzjue.DISPOSED;
        if (qxe.a(this, null, zzjtjVar)) {
            return;
        }
        zzjtjVar.zzd();
        if (get() != zzjue.DISPOSED) {
            zzjue.zzb();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjth
    public final void zzb(Object obj) {
        lazySet(zzjue.DISPOSED);
        try {
            this.zza.zza(obj);
        } catch (Throwable th) {
            zzjtp.zza(th);
            zzjwz.zza(th);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjth
    public final void zzc(Throwable th) {
        lazySet(zzjue.DISPOSED);
        try {
            this.zzb.zza(th);
        } catch (Throwable th2) {
            zzjtp.zza(th2);
            zzjwz.zza(new zzjto(Arrays.asList(th, th2)));
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtj
    public final void zzd() {
        zzjue.zza(this);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtj
    public final boolean zze() {
        return get() == zzjue.DISPOSED;
    }
}
