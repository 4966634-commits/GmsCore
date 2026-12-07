package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.IOException;

@RequiresApi(api = 28)
/* loaded from: classes9.dex */
public final class vm1 implements l0h<ImageDecoder.Source, Bitmap> {
    public final cn1 a = new dn1();

    @Override // com.oplus.aiunit.vision.l0h
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public d0h<Bitmap> a(@NonNull ImageDecoder.Source source, int i, int i2, @NonNull npd npdVar) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new ee5(i, i2, npdVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i + "x" + i2 + "]");
        }
        return new en1(bitmapDecodeBitmap, this.a);
    }

    @Override // com.oplus.aiunit.vision.l0h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull ImageDecoder.Source source, @NonNull npd npdVar) throws IOException {
        return true;
    }
}
