package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.ByteArrayOutputStream;

/* loaded from: classes9.dex */
public class bm1 implements t0h<Bitmap, byte[]> {
    public final Bitmap.CompressFormat a;
    public final int b;

    public bm1() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // com.oplus.aiunit.vision.t0h
    @Nullable
    public d0h<byte[]> a(@NonNull d0h<Bitmap> d0hVar, @NonNull npd npdVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        d0hVar.get().compress(this.a, this.b, byteArrayOutputStream);
        d0hVar.recycle();
        return new u52(byteArrayOutputStream.toByteArray());
    }

    public bm1(@NonNull Bitmap.CompressFormat compressFormat, int i) {
        this.a = compressFormat;
        this.b = i;
    }
}
