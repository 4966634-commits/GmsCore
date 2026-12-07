package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/da7;", "", "<init>", "()V", "", "fboId", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", "flipVertically", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IIIZ)Landroid/graphics/Bitmap;", "", "bytes", "b", "([BIIZ)Landroid/graphics/Bitmap;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class da7 {

    @NotNull
    public static final da7 a = new da7();

    @NotNull
    public final Bitmap a(int fboId, int width, int height, boolean flipVertically) {
        int i = width * height * 4;
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        GLES20.glBindFramebuffer(36160, fboId);
        GLES20.glReadPixels(0, 0, width, height, 6408, 5121, byteBufferOrder);
        GLES20.glBindFramebuffer(36160, 0);
        byte[] bArr = new byte[i];
        byteBufferOrder.position(0);
        byteBufferOrder.get(bArr);
        return b(bArr, width, height, flipVertically);
    }

    @NotNull
    public final Bitmap b(@NotNull byte[] bytes, int width, int height, boolean flipVertically) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int[] iArr = new int[width * height];
        int i = 0;
        for (int i2 = 0; i2 < height; i2++) {
            int i3 = (flipVertically ? ((height - 1) - i2) * width : i2 * width) * 4;
            int i4 = 0;
            while (i4 < width) {
                int i5 = (i4 * 4) + i3;
                iArr[i] = ((bytes[i5 + 3] & 255) << 24) | ((bytes[i5] & 255) << 16) | ((bytes[i5 + 1] & 255) << 8) | (bytes[i5 + 2] & 255);
                i4++;
                i++;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }
}
