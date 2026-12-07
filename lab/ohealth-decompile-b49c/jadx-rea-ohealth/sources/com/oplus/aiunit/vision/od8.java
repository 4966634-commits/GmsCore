package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.security.MessageDigest;

/* loaded from: classes9.dex */
public class od8 implements gtn<GifDrawable> {
    public final gtn<Bitmap> b;

    public od8(gtn<Bitmap> gtnVar) {
        this.b = (gtn) pse.d(gtnVar);
    }

    @Override // com.oplus.aiunit.vision.nka
    public void a(@NonNull MessageDigest messageDigest) {
        this.b.a(messageDigest);
    }

    @Override // com.oplus.aiunit.vision.gtn
    @NonNull
    public d0h<GifDrawable> b(@NonNull Context context, @NonNull d0h<GifDrawable> d0hVar, int i, int i2) {
        GifDrawable gifDrawable = d0hVar.get();
        d0h<Bitmap> en1Var = new en1(gifDrawable.e(), com.bumptech.glide.a.c(context).f());
        d0h<Bitmap> d0hVarB = this.b.b(context, en1Var, i, i2);
        if (!en1Var.equals(d0hVarB)) {
            en1Var.recycle();
        }
        gifDrawable.m(this.b, d0hVarB.get());
        return d0hVar;
    }

    @Override // com.oplus.aiunit.vision.nka
    public boolean equals(Object obj) {
        if (obj instanceof od8) {
            return this.b.equals(((od8) obj).b);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.nka
    public int hashCode() {
        return this.b.hashCode();
    }
}
