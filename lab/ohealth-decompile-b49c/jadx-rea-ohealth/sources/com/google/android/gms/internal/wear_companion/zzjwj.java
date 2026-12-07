package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.ktl;

/* loaded from: classes3.dex */
public abstract class zzjwj implements zzjuw, zzjuy {
    protected final zzjuw zzb;
    protected ktl zzc;
    protected zzjuy zzd;
    protected boolean zze;

    public zzjwj(zzjuw zzjuwVar) {
        this.zzb = zzjuwVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjuy, com.oplus.aiunit.vision.ktl
    public final void cancel() {
        this.zzc.cancel();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjuw, com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onComplete() {
        if (this.zze) {
            return;
        }
        this.zze = true;
        this.zzb.onComplete();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjuw, com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onError(Throwable th) {
        if (this.zze) {
            zzjwz.zza(th);
        } else {
            this.zze = true;
            this.zzb.onError(th);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjuw, com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public abstract /* synthetic */ void onNext(Object obj);

    @Override // com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onSubscribe(ktl ktlVar) {
        if (zzjwq.zza(this.zzc, ktlVar)) {
            this.zzc = ktlVar;
            if (ktlVar instanceof zzjuy) {
                this.zzd = (zzjuy) ktlVar;
            }
            this.zzb.onSubscribe(this);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjuy, com.oplus.aiunit.vision.ktl
    public final void request(long j) {
        this.zzc.request(j);
    }
}
