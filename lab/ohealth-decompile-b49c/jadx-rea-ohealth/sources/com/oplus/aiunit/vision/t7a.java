package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.io.InputStream;

@RequiresApi(api = 28)
/* loaded from: classes9.dex */
public final class t7a implements l0h<InputStream, Bitmap> {
    public final vm1 a = new vm1();

    @Override // com.oplus.aiunit.vision.l0h
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public d0h<Bitmap> a(@NonNull InputStream inputStream, int i, int i2, @NonNull npd npdVar) throws IOException {
        return this.a.a(ImageDecoder.createSource(m52.b(inputStream)), i, i2, npdVar);
    }

    @Override // com.oplus.aiunit.vision.l0h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull InputStream inputStream, @NonNull npd npdVar) throws IOException {
        return true;
    }
}
