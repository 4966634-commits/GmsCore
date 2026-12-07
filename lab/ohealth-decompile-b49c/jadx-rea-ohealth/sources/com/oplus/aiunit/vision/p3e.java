package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/p3e;", "", "<init>", "()V", "", "c", "()Z", "Landroid/graphics/Bitmap;", "bitmap", "", "quality", "Ljava/io/OutputStream;", "out", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;ILjava/io/OutputStream;)Z", "b", "(Landroid/graphics/Bitmap;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class p3e {

    @NotNull
    public static final p3e a = new p3e();

    @JvmStatic
    public static final boolean a(@NotNull Bitmap bitmap, int quality, @NotNull OutputStream out) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(out, "out");
        if (bitmap.isRecycled()) {
            hnp.b("PackJpeg422Encoder", "compress recycled bitmap");
            return false;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            hnp.b("PackJpeg422Encoder", "compress invalid size " + width + "x" + height);
            return false;
        }
        boolean zB = a.b(bitmap);
        byte[] bArrA = zB ? s3e.a.a() : null;
        Bitmap.Config config = bitmap.getConfig();
        ColorSpace colorSpace = bitmap.getColorSpace();
        String name = colorSpace != null ? colorSpace.getName() : null;
        String string = Integer.toString(bitmap.getPixel(10, 20), CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        hnp.d("PackJpeg422Encoder", "compress422 cfg=" + config + " cs=" + name + " px(10,20)=#" + string + " p3=" + zB + " icc=" + (bArrA != null ? bArrA.length : 0) + " size=" + width + "x" + height);
        try {
            cia.a.d(bitmap, RangesKt.coerceIn(quality, 1, 100), out, bArrA);
            return true;
        } catch (Exception e) {
            hnp.b("PackJpeg422Encoder", "compress standard JPEG422 failed: " + e.getMessage());
            return false;
        }
    }

    @JvmStatic
    public static final boolean c() {
        String strD = rc8.a.d();
        if (strD == null) {
            return false;
        }
        return tkp.a(strD).e2();
    }

    public final boolean b(Bitmap bitmap) {
        try {
            return Intrinsics.areEqual(ColorSpace.get(ColorSpace.Named.DISPLAY_P3), bitmap.getColorSpace());
        } catch (Throwable unused) {
            return false;
        }
    }
}
