package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;

/* loaded from: classes3.dex */
public class zzjwo extends zzjwn {
    protected final itl zzb;
    protected Object zzc;

    public zzjwo(itl itlVar) {
        this.zzb = itlVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjwn, com.google.android.gms.internal.wear_companion.zzjuy, com.oplus.aiunit.vision.ktl
    public void cancel() {
        set(4);
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjwn, com.google.android.gms.internal.wear_companion.zzjuy, com.oplus.aiunit.vision.ktl
    public final void request(long j) {
        Object obj;
        if (zzjwq.zzc(j)) {
            do {
                int i = get();
                if ((i & (-2)) != 0) {
                    return;
                }
                if (i == 1) {
                    if (!compareAndSet(1, 3) || (obj = this.zzc) == null) {
                        return;
                    }
                    this.zzc = null;
                    itl itlVar = this.zzb;
                    itlVar.onNext(obj);
                    if (get() != 4) {
                        itlVar.onComplete();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }
}
