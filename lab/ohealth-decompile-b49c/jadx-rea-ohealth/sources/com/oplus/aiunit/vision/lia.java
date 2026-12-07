package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroid/graphics/Bitmap;", "bmp", "", "b", "(Landroid/graphics/Bitmap;)[B", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class lia {
    public static final byte[] b(Bitmap bitmap) {
        Bitmap bitmapCopy;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            throw new IllegalStateException("无法解码 JPEG");
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config == config2) {
            bitmapCopy = bitmap;
        } else {
            bitmapCopy = bitmap.copy(config2, false);
            if (bitmapCopy == null) {
                throw new IllegalStateException("无法解码 JPEG");
            }
        }
        boolean z = bitmapCopy != bitmap;
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapCopy.getByteCount());
            bitmapCopy.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            int i = width * height;
            byte[] bArr = new byte[i * 3];
            Ref.IntRef intRef = new Ref.IntRef();
            Ref.IntRef intRef2 = new Ref.IntRef();
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = intRef2.element;
                int i4 = intRef.element;
                bArr[i3] = bArrArray[i4];
                bArr[i3 + 1] = bArrArray[i4 + 1];
                bArr[i3 + 2] = bArrArray[i4 + 2];
                intRef.element = i4 + 4;
                intRef2.element += 3;
            }
            return bArr;
        } finally {
            if (z) {
                bitmapCopy.recycle();
            }
        }
    }
}
