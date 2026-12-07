package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.file.model.Constant;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\n*\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/ppc;", "", "<init>", "()V", "", Constant.SOURCE_PATH, "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "cornerRadius", "", "d", "(Ljava/lang/String;III)[B", "e", "Landroid/graphics/Bitmap;", "b", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "source", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "output", "", "c", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;III)V", "f", "(Landroid/graphics/Bitmap;)[B", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ppc {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.graphics.ColorSpace] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap a(int width, int height, Bitmap source) {
        ColorSpace.Rgb rgb;
        ColorSpace colorSpace = source.getColorSpace();
        ColorSpace.Rgb rgb2 = colorSpace instanceof ColorSpace.Rgb ? (ColorSpace.Rgb) colorSpace : null;
        if (rgb2 != null) {
            ColorSpace.Rgb.TransferParameters transferParameters = rgb2.getTransferParameters();
            rgb = rgb2;
            if (transferParameters == null) {
                rgb = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Intrinsics.checkNotNullExpressionValue(rgb, "if (sourceRgb != null &&…ace.Named.SRGB)\n        }");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888, true, (ColorSpace) rgb);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(\n          …    colorSpace,\n        )");
        return bitmapCreateBitmap;
    }

    public final Bitmap b(String sourcePath) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        return BitmapFactory.decodeFile(sourcePath, options);
    }

    public final void c(Bitmap source, Bitmap output, int width, int height, int cornerRadius) {
        Canvas canvas = new Canvas(output);
        RectF rectF = new RectF(0.0f, 0.0f, width, height);
        Path path = new Path();
        float f = cornerRadius;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        Paint paint = new Paint(7);
        canvas.save();
        canvas.clipPath(path);
        canvas.drawBitmap(source, (Rect) null, rectF, paint);
        canvas.restore();
    }

    @Nullable
    public final byte[] d(@NotNull String sourcePath, int width, int height, int cornerRadius) {
        Bitmap bitmapB;
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        if (width <= 0 || height <= 0 || cornerRadius < 0 || (bitmapB = b(sourcePath)) == null) {
            return null;
        }
        Bitmap bitmapA = a(width, height, bitmapB);
        try {
            c(bitmapB, bitmapA, width, height, cornerRadius);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                if (!bitmapA.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)) {
                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                    bitmapB.recycle();
                    bitmapA.recycle();
                    return null;
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                CloseableKt.closeFinally(byteArrayOutputStream, null);
                bitmapB.recycle();
                bitmapA.recycle();
                return byteArray;
            } finally {
            }
        } catch (Throwable th) {
            bitmapB.recycle();
            bitmapA.recycle();
            throw th;
        }
    }

    @Nullable
    public final byte[] e(@NotNull String sourcePath, int width, int height, int cornerRadius) {
        Bitmap bitmapB;
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        if (width <= 0 || height <= 0 || cornerRadius < 0 || (bitmapB = b(sourcePath)) == null) {
            return null;
        }
        Bitmap bitmapA = a(width, height, bitmapB);
        try {
            c(bitmapB, bitmapA, width, height, cornerRadius);
            return f(bitmapA);
        } finally {
            bitmapB.recycle();
            bitmapA.recycle();
        }
    }

    public final byte[] f(Bitmap bitmap) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        int width = bitmap.getWidth() * bitmap.getHeight();
        byte[] bArr = new byte[width * 3];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < width; i3++) {
            bArr[i] = bArrArray[i2];
            bArr[i + 1] = bArrArray[i2 + 1];
            bArr[i + 2] = bArrArray[i2 + 2];
            i2 += 4;
            i += 3;
        }
        return bArr;
    }
}
