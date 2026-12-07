package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* loaded from: classes9.dex */
public class dl6 implements gtn<Drawable> {
    public final gtn<Bitmap> b;
    public final boolean c;

    public dl6(gtn<Bitmap> gtnVar, boolean z) {
        this.b = gtnVar;
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.nka
    public void a(@NonNull MessageDigest messageDigest) {
        this.b.a(messageDigest);
    }

    @Override // com.oplus.aiunit.vision.gtn
    @NonNull
    public d0h<Drawable> b(@NonNull Context context, @NonNull d0h<Drawable> d0hVar, int i, int i2) {
        cn1 cn1VarF = com.bumptech.glide.a.c(context).f();
        Drawable drawable = d0hVar.get();
        d0h<Bitmap> d0hVarA = cl6.a(cn1VarF, drawable, i, i2);
        if (d0hVarA != null) {
            d0h<Bitmap> d0hVarB = this.b.b(context, d0hVarA, i, i2);
            if (!d0hVarB.equals(d0hVarA)) {
                return d(context, d0hVarB);
            }
            d0hVarB.recycle();
            return d0hVar;
        }
        if (!this.c) {
            return d0hVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    public gtn<BitmapDrawable> c() {
        return this;
    }

    public final d0h<Drawable> d(Context context, d0h<Bitmap> d0hVar) {
        return rsa.c(context.getResources(), d0hVar);
    }

    @Override // com.oplus.aiunit.vision.nka
    public boolean equals(Object obj) {
        if (obj instanceof dl6) {
            return this.b.equals(((dl6) obj).b);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.nka
    public int hashCode() {
        return this.b.hashCode();
    }
}
