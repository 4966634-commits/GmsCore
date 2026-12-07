package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.image.ImageFormat;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/f3a;", "", "<init>", "()V", "", "filePath", "Lcom/oplus/aiunit/vision/ujb;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/ujb;", "b", "c", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class f3a {
    @Nullable
    public final ujb a(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(filePath, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            if (i > 0 && i2 > 0) {
                return StringsKt.equals(options.outMimeType, MimeTypes.IMAGE_JPEG, true) ? new ujb(i, i2, ImageFormat.JPG.getValue(), FilesKt.readBytes(new File(filePath)), false, 16, null) : c(filePath);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Nullable
    public final ujb b(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        try {
            return c(filePath);
        } catch (Exception unused) {
            return null;
        }
    }

    public final ujb c(String filePath) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        options.inPreferredConfig = config;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(filePath, options);
        if (bitmapDecodeFile == null) {
            return null;
        }
        if (bitmapDecodeFile.getConfig() != config) {
            Bitmap bitmapCopy = bitmapDecodeFile.copy(config, false);
            bitmapDecodeFile.recycle();
            bitmapDecodeFile = bitmapCopy;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapDecodeFile.getByteCount());
        bitmapDecodeFile.copyPixelsToBuffer(byteBufferAllocate);
        byte[] rgbaBytes = byteBufferAllocate.array();
        int width = bitmapDecodeFile.getWidth();
        int height = bitmapDecodeFile.getHeight();
        int value = ImageFormat.RGBA8888.getValue();
        Intrinsics.checkNotNullExpressionValue(rgbaBytes, "rgbaBytes");
        ujb ujbVar = new ujb(width, height, value, rgbaBytes, false, 16, null);
        bitmapDecodeFile.recycle();
        return ujbVar;
    }
}
