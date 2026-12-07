package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes9.dex */
public class g0h implements l0h<Uri, Bitmap> {
    public final n0h a;
    public final cn1 b;

    public g0h(n0h n0hVar, cn1 cn1Var) {
        this.a = n0hVar;
        this.b = cn1Var;
    }

    @Override // com.oplus.aiunit.vision.l0h
    @Nullable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public d0h<Bitmap> a(@NonNull Uri uri, int i, int i2, @NonNull npd npdVar) {
        d0h<Drawable> d0hVarA = this.a.a(uri, i, i2, npdVar);
        if (d0hVarA == null) {
            return null;
        }
        return cl6.a(this.b, d0hVarA.get(), i, i2);
    }

    @Override // com.oplus.aiunit.vision.l0h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull Uri uri, @NonNull npd npdVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
