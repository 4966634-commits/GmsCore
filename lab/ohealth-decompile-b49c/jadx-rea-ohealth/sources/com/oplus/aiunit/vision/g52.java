package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes9.dex */
public class g52 implements l0h<ByteBuffer, Bitmap> {
    public final com.bumptech.glide.load.resource.bitmap.a a;

    public g52(com.bumptech.glide.load.resource.bitmap.a aVar) {
        this.a = aVar;
    }

    @Override // com.oplus.aiunit.vision.l0h
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public d0h<Bitmap> a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull npd npdVar) throws IOException {
        return this.a.g(byteBuffer, i, i2, npdVar);
    }

    @Override // com.oplus.aiunit.vision.l0h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull ByteBuffer byteBuffer, @NonNull npd npdVar) {
        return this.a.q(byteBuffer);
    }
}
