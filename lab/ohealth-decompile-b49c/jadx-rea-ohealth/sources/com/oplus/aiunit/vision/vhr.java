package com.oplus.aiunit.vision;

import com.google.android.gms.internal.fitness.zzfc;

/* loaded from: classes3.dex */
public final class vhr<E> extends fhr<E> {
    public final zzfc<E> k;

    public vhr(zzfc<E> zzfcVar, int i) {
        super(zzfcVar.size(), i);
        this.k = zzfcVar;
    }

    @Override // com.oplus.aiunit.vision.fhr
    public final E a(int i) {
        return this.k.get(i);
    }
}
