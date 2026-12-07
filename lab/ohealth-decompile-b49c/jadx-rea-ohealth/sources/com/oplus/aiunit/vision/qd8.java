package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* loaded from: classes9.dex */
public final class qd8 implements l0h<kd8, Bitmap> {
    public final cn1 a;

    public qd8(cn1 cn1Var) {
        this.a = cn1Var;
    }

    @Override // com.oplus.aiunit.vision.l0h
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public d0h<Bitmap> a(@NonNull kd8 kd8Var, int i, int i2, @NonNull npd npdVar) {
        return en1.c(kd8Var.e(), this.a);
    }

    @Override // com.oplus.aiunit.vision.l0h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull kd8 kd8Var, @NonNull npd npdVar) {
        return true;
    }
}
