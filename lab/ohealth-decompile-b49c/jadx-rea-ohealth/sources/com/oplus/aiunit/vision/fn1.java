package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* loaded from: classes9.dex */
public abstract class fn1 implements gtn<Bitmap> {
    @Override // com.oplus.aiunit.vision.gtn
    @NonNull
    public final d0h<Bitmap> b(@NonNull Context context, @NonNull d0h<Bitmap> d0hVar, int i, int i2) {
        if (!e9o.v(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        cn1 cn1VarF = com.bumptech.glide.a.c(context).f();
        Bitmap bitmap = d0hVar.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(cn1VarF, bitmap, i, i2);
        return bitmap.equals(bitmapC) ? d0hVar : en1.c(bitmapC, cn1VarF);
    }

    public abstract Bitmap c(@NonNull cn1 cn1Var, @NonNull Bitmap bitmap, int i, int i2);
}
