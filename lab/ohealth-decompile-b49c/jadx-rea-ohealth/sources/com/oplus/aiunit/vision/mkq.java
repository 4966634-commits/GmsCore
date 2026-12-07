package com.oplus.aiunit.vision;

import com.google.android.gms.internal.common.zzah;

/* loaded from: classes3.dex */
public final class mkq extends h7t {
    public final zzah k;

    public mkq(zzah zzahVar, int i) {
        super(zzahVar.size(), i);
        this.k = zzahVar;
    }

    @Override // com.oplus.aiunit.vision.h7t
    public final Object a(int i) {
        return this.k.get(i);
    }
}
