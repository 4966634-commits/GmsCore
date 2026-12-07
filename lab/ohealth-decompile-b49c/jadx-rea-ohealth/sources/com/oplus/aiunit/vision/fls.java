package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class fls extends nrr {
    public final com.google.android.gms.internal.mlkit_vision_common.zzp k;

    public fls(com.google.android.gms.internal.mlkit_vision_common.zzp zzpVar, int i) {
        super(zzpVar.size(), i);
        this.k = zzpVar;
    }

    @Override // com.oplus.aiunit.vision.nrr
    public final Object a(int i) {
        return this.k.get(i);
    }
}
