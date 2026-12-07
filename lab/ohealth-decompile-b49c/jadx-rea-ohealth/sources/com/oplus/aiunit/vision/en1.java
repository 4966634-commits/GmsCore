package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes9.dex */
public class en1 implements d0h<Bitmap>, x6a {
    public final Bitmap i;
    public final cn1 j;

    public en1(@NonNull Bitmap bitmap, @NonNull cn1 cn1Var) {
        this.i = (Bitmap) pse.e(bitmap, "Bitmap must not be null");
        this.j = (cn1) pse.e(cn1Var, "BitmapPool must not be null");
    }

    @Nullable
    public static en1 c(@Nullable Bitmap bitmap, @NonNull cn1 cn1Var) {
        if (bitmap == null) {
            return null;
        }
        return new en1(bitmap, cn1Var);
    }

    @Override // com.oplus.aiunit.vision.d0h
    @NonNull
    public Class<Bitmap> a() {
        return Bitmap.class;
    }

    @Override // com.oplus.aiunit.vision.d0h
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.d0h
    public int getSize() {
        return e9o.i(this.i);
    }

    @Override // com.oplus.aiunit.vision.x6a
    public void initialize() {
        this.i.prepareToDraw();
    }

    @Override // com.oplus.aiunit.vision.d0h
    public void recycle() {
        this.j.c(this.i);
    }
}
