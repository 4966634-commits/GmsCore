package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;

/* loaded from: classes3.dex */
final class zzjwg extends zzjwo implements zzjth {
    zzjtj zza;

    public zzjwg(itl itlVar) {
        super(itlVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjwo, com.google.android.gms.internal.wear_companion.zzjwn, com.google.android.gms.internal.wear_companion.zzjuy, com.oplus.aiunit.vision.ktl
    public final void cancel() {
        super.cancel();
        this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjth
    public final void zza(zzjtj zzjtjVar) {
        zzjtj zzjtjVar2 = this.zza;
        zzjue zzjueVar = zzjue.DISPOSED;
        if (zzjtjVar2 != null) {
            zzjtjVar.zzd();
            zzjue.zzb();
        } else {
            this.zza = zzjtjVar;
            this.zzb.onSubscribe(this);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjth
    public final void zzb(Object obj) {
        int i = get();
        while (i != 8) {
            if ((i & (-3)) != 0) {
                return;
            }
            if (i == 2) {
                lazySet(3);
                itl itlVar = this.zzb;
                itlVar.onNext(obj);
                if (get() != 4) {
                    itlVar.onComplete();
                    return;
                }
                return;
            }
            this.zzc = obj;
            if (compareAndSet(0, 1)) {
                return;
            }
            i = get();
            if (i == 4) {
                this.zzc = null;
                return;
            }
        }
        this.zzc = obj;
        lazySet(16);
        itl itlVar2 = this.zzb;
        itlVar2.onNext(obj);
        if (get() != 4) {
            itlVar2.onComplete();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjth
    public final void zzc(Throwable th) {
        this.zzb.onError(th);
    }
}
