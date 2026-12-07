package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;

/* loaded from: classes4.dex */
public final class vlr {
    public final exr a;
    public final o27 b;
    public final hac c;

    public vlr(exr exrVar, o27 o27Var, hac hacVar) {
        this.a = exrVar;
        this.b = o27Var;
        this.c = hacVar;
    }

    public final com.google.mlkit.vision.barcode.internal.zzh a(@NonNull b31 b31Var) {
        return new com.google.mlkit.vision.barcode.internal.zzh(b31Var, (dcs) this.a.b(b31Var), this.b.a(b31Var.c()), t5t.b(asq.d()), this.c);
    }
}
