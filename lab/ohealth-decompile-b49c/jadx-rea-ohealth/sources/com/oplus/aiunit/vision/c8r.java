package com.oplus.aiunit.vision;

import com.google.android.gms.internal.location.zzds;

/* loaded from: classes3.dex */
public final class c8r extends v7r {
    public final zzds k;

    public c8r(zzds zzdsVar, int i) {
        super(zzdsVar.size(), i);
        this.k = zzdsVar;
    }

    @Override // com.oplus.aiunit.vision.v7r
    public final Object a(int i) {
        return this.k.get(i);
    }
}
