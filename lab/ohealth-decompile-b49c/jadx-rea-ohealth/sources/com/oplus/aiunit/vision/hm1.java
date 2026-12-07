package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import java.io.IOException;

/* loaded from: classes9.dex */
public class hm1<DataType> implements l0h<DataType, BitmapDrawable> {
    public final l0h<DataType, Bitmap> a;
    public final Resources b;

    public hm1(@NonNull Resources resources, @NonNull l0h<DataType, Bitmap> l0hVar) {
        this.b = (Resources) pse.d(resources);
        this.a = (l0h) pse.d(l0hVar);
    }

    @Override // com.oplus.aiunit.vision.l0h
    public d0h<BitmapDrawable> a(@NonNull DataType datatype, int i, int i2, @NonNull npd npdVar) throws IOException {
        return rsa.c(this.b, this.a.a(datatype, i, i2, npdVar));
    }

    @Override // com.oplus.aiunit.vision.l0h
    public boolean b(@NonNull DataType datatype, @NonNull npd npdVar) throws IOException {
        return this.a.b(datatype, npdVar);
    }
}
