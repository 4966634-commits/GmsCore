package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes9.dex */
public class jm1 implements t0h<Bitmap, BitmapDrawable> {
    public final Resources a;

    public jm1(@NonNull Resources resources) {
        this.a = (Resources) pse.d(resources);
    }

    @Override // com.oplus.aiunit.vision.t0h
    @Nullable
    public d0h<BitmapDrawable> a(@NonNull d0h<Bitmap> d0hVar, @NonNull npd npdVar) {
        return rsa.c(this.a, d0hVar);
    }
}
