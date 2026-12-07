package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;

/* loaded from: classes9.dex */
public class im1 implements o0h<BitmapDrawable> {
    public final cn1 a;
    public final o0h<Bitmap> b;

    public im1(cn1 cn1Var, o0h<Bitmap> o0hVar) {
        this.a = cn1Var;
        this.b = o0hVar;
    }

    @Override // com.oplus.aiunit.vision.o0h
    @NonNull
    public EncodeStrategy a(@NonNull npd npdVar) {
        return this.b.a(npdVar);
    }

    @Override // com.oplus.aiunit.vision.mw6
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull d0h<BitmapDrawable> d0hVar, @NonNull File file, @NonNull npd npdVar) {
        return this.b.b(new en1(d0hVar.get().getBitmap(), this.a), file, npdVar);
    }
}
