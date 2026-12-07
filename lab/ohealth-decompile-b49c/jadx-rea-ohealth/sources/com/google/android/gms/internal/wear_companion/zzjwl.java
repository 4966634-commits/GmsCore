package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.ktl;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class zzjwl extends AtomicReference implements zzjtf, zzjtj, ktl {
    final zzjtz zza;
    final zzjtz zzb;
    final zzjtv zzc;
    final zzjtz zzd;

    public zzjwl(zzjtz zzjtzVar, zzjtz zzjtzVar2, zzjtv zzjtvVar, zzjtz zzjtzVar3) {
        this.zza = zzjtzVar;
        this.zzb = zzjtzVar2;
        this.zzc = zzjtvVar;
        this.zzd = zzjtzVar3;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void cancel() {
        zzjwq.zze(this);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onComplete() {
        Object obj = get();
        zzjwq zzjwqVar = zzjwq.CANCELLED;
        if (obj != zzjwqVar) {
            lazySet(zzjwqVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onError(Throwable th) {
        Object obj = get();
        zzjwq zzjwqVar = zzjwq.CANCELLED;
        if (obj == zzjwqVar) {
            zzjwz.zza(th);
            return;
        }
        lazySet(zzjwqVar);
        try {
            this.zzb.zza(th);
        } catch (Throwable th2) {
            zzjtp.zza(th2);
            zzjwz.zza(new zzjto(Arrays.asList(th, th2)));
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onNext(Object obj) {
        if (zze()) {
            return;
        }
        try {
            this.zza.zza(obj);
        } catch (Throwable th) {
            zzjtp.zza(th);
            ((ktl) get()).cancel();
            onError(th);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onSubscribe(ktl ktlVar) {
        if (zzjwq.zzd(this, ktlVar)) {
            try {
                request(Long.MAX_VALUE);
            } catch (Throwable th) {
                zzjtp.zza(th);
                ktlVar.cancel();
                onError(th);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void request(long j) {
        ((ktl) get()).request(j);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtj
    public final void zzd() {
        zzjwq.zze(this);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtj
    public final boolean zze() {
        return get() == zzjwq.CANCELLED;
    }
}
