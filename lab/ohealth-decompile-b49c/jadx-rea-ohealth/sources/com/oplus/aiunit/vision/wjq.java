package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_common.zzaf;

/* loaded from: classes3.dex */
public final class wjq extends i2t {
    public final zzaf k;

    public wjq(zzaf zzafVar, int i) {
        super(zzafVar.size(), i);
        this.k = zzafVar;
    }

    @Override // com.oplus.aiunit.vision.i2t
    public final Object a(int i) {
        return this.k.get(i);
    }
}
