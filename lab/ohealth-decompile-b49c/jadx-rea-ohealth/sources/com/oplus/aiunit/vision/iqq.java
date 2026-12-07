package com.oplus.aiunit.vision;

import com.google.android.gms.internal.maps.zzaz;

/* loaded from: classes3.dex */
public final class iqq extends mpq {
    public final zzaz k;

    public iqq(zzaz zzazVar, int i) {
        super(zzazVar.size(), i);
        this.k = zzazVar;
    }

    @Override // com.oplus.aiunit.vision.mpq
    public final Object a(int i) {
        return this.k.get(i);
    }
}
