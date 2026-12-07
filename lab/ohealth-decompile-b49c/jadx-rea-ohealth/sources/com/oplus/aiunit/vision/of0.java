package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "filePath", "", "rgba", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;[BII)V", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class of0 {
    public static final void a(@NotNull String filePath, @NotNull byte[] rgba, int i, int i2) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(rgba, "rgba");
        int i3 = i * i2;
        int i4 = i3 * 4;
        if (rgba.length < i4) {
            throw new IllegalArgumentException("RGBA 长度不足: " + rgba.length + " < " + i4);
        }
        int[] iArr = new int[i3];
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            iArr[i6] = ((rgba[i5] & 255) << 16) | ((rgba[i5 + 3] & 255) << 24) | ((rgba[i5 + 1] & 255) << 8) | (rgba[i5 + 2] & 255);
            i5 += 4;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, heig… Bitmap.Config.ARGB_8888)");
        bitmapCreateBitmap.setPixels(iArr, 0, i, 0, 0, i, i2);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            if (!bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)) {
                bitmapCreateBitmap.recycle();
                throw new IllegalStateException("AOD mask PNG 压缩失败: " + filePath);
            }
            byte[] pngBytes = byteArrayOutputStream.toByteArray();
            CloseableKt.closeFinally(byteArrayOutputStream, null);
            bitmapCreateBitmap.recycle();
            Intrinsics.checkNotNullExpressionValue(pngBytes, "pngBytes");
            PlatformFileIO_androidKt.j(filePath, pngBytes);
        } finally {
        }
    }
}
