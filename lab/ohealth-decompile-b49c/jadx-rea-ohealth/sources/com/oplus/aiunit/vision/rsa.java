package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes9.dex */
public final class rsa implements d0h<BitmapDrawable>, x6a {
    public final Resources i;
    public final d0h<Bitmap> j;

    public rsa(@NonNull Resources resources, @NonNull d0h<Bitmap> d0hVar) {
        this.i = (Resources) pse.d(resources);
        this.j = (d0h) pse.d(d0hVar);
    }

    @Nullable
    public static d0h<BitmapDrawable> c(@NonNull Resources resources, @Nullable d0h<Bitmap> d0hVar) {
        if (d0hVar == null) {
            return null;
        }
        return new rsa(resources, d0hVar);
    }

    @Override // com.oplus.aiunit.vision.d0h
    @NonNull
    public Class<BitmapDrawable> a() {
        return BitmapDrawable.class;
    }

    @Override // com.oplus.aiunit.vision.d0h
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.i, this.j.get());
    }

    @Override // com.oplus.aiunit.vision.d0h
    public int getSize() {
        return this.j.getSize();
    }

    @Override // com.oplus.aiunit.vision.x6a
    public void initialize() {
        d0h<Bitmap> d0hVar = this.j;
        if (d0hVar instanceof x6a) {
            ((x6a) d0hVar).initialize();
        }
    }

    @Override // com.oplus.aiunit.vision.d0h
    public void recycle() {
        this.j.recycle();
    }
}
