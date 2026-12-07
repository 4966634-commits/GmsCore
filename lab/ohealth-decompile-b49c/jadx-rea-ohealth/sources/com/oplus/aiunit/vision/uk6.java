package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.resource.gif.GifDrawable;

/* loaded from: classes9.dex */
public final class uk6 implements t0h<Drawable, byte[]> {
    public final cn1 a;
    public final t0h<Bitmap, byte[]> b;
    public final t0h<GifDrawable, byte[]> c;

    public uk6(@NonNull cn1 cn1Var, @NonNull t0h<Bitmap, byte[]> t0hVar, @NonNull t0h<GifDrawable, byte[]> t0hVar2) {
        this.a = cn1Var;
        this.b = t0hVar;
        this.c = t0hVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static d0h<GifDrawable> b(@NonNull d0h<Drawable> d0hVar) {
        return d0hVar;
    }

    @Override // com.oplus.aiunit.vision.t0h
    @Nullable
    public d0h<byte[]> a(@NonNull d0h<Drawable> d0hVar, @NonNull npd npdVar) {
        Drawable drawable = d0hVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.b.a(en1.c(((BitmapDrawable) drawable).getBitmap(), this.a), npdVar);
        }
        if (drawable instanceof GifDrawable) {
            return this.c.a(b(d0hVar), npdVar);
        }
        return null;
    }
}
