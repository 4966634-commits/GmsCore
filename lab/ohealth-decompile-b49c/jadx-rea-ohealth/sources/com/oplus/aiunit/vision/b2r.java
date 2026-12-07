package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;

/* loaded from: classes3.dex */
public final class b2r extends dtq {
    public final zzcs k;

    public b2r(zzcs zzcsVar, int i) {
        super(zzcsVar.size(), i);
        this.k = zzcsVar;
    }

    @Override // com.oplus.aiunit.vision.dtq
    public final Object a(int i) {
        return this.k.get(i);
    }
}
