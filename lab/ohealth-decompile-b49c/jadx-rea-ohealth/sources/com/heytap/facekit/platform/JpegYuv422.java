package com.heytap.facekit.platform;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.JpegEnsureResult;
import com.oplus.aiunit.vision.JpegSamplingInfo;
import com.oplus.aiunit.vision.jia;
import com.oplus.aiunit.vision.lia;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/heytap/facekit/platform/JpegYuv422;", "", "<init>", "()V", "", "rgb", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "quality", "nativeEncodeRgb888ToYuv422Jpeg", "([BIII)[B", "jpeg", "Lcom/oplus/aiunit/vision/fia;", "c", "([B)Lcom/oplus/aiunit/vision/fia;", "jpegIn", "Lcom/oplus/aiunit/vision/dia;", "b", "([BI)Lcom/oplus/aiunit/vision/dia;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class JpegYuv422 {

    @NotNull
    public static final JpegYuv422 a = new JpegYuv422();

    static {
        System.loadLibrary("facekit_jpge");
    }

    private final native byte[] nativeEncodeRgb888ToYuv422Jpeg(byte[] rgb, int width, int height, int quality);

    @NotNull
    public final byte[] a(@NotNull byte[] rgb, int width, int height, int quality) {
        Intrinsics.checkNotNullParameter(rgb, "rgb");
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("encodeRgb888ToYuv422: 尺寸非法 " + width + "x" + height);
        }
        int i = width * height * 3;
        if (rgb.length >= i) {
            byte[] bArrNativeEncodeRgb888ToYuv422Jpeg = nativeEncodeRgb888ToYuv422Jpeg(rgb, width, height, RangesKt.coerceIn(quality, 1, 100));
            if (bArrNativeEncodeRgb888ToYuv422Jpeg != null) {
                return bArrNativeEncodeRgb888ToYuv422Jpeg;
            }
            throw new IllegalStateException("jpge 返回 null");
        }
        throw new IllegalArgumentException("encodeRgb888ToYuv422: rgb.size=" + rgb.length + " < " + i);
    }

    @NotNull
    public final JpegEnsureResult b(@NotNull byte[] jpegIn, int quality) {
        Intrinsics.checkNotNullParameter(jpegIn, "jpegIn");
        if (jpegIn.length == 0) {
            throw new IllegalArgumentException("jpegIn empty");
        }
        int iCoerceIn = RangesKt.coerceIn(quality, 1, 100);
        jia jiaVar = jia.a;
        JpegSamplingInfo jpegSamplingInfoC = jiaVar.c(jpegIn);
        if (jpegSamplingInfoC.getIsYuv422() && jpegSamplingInfoC.b()) {
            return new JpegEnsureResult(jpegIn, false, "");
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(jpegIn, 0, jpegIn.length);
        if (bitmapDecodeByteArray == null) {
            throw new IllegalStateException("无法解码 JPEG");
        }
        try {
            byte[] bArrNativeEncodeRgb888ToYuv422Jpeg = nativeEncodeRgb888ToYuv422Jpeg(lia.b(bitmapDecodeByteArray), bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), iCoerceIn);
            if (bArrNativeEncodeRgb888ToYuv422Jpeg == null) {
                throw new IllegalStateException("jpge 返回 null");
            }
            JpegSamplingInfo jpegSamplingInfoC2 = jiaVar.c(bArrNativeEncodeRgb888ToYuv422Jpeg);
            if (jpegSamplingInfoC2.getIsYuv422() && !jpegSamplingInfoC2.getIsProgressive()) {
                return new JpegEnsureResult(bArrNativeEncodeRgb888ToYuv422Jpeg, true, jpegSamplingInfoC.getFormatName() + " -> YUV422");
            }
            throw new IllegalStateException("编码结果仍为 " + jpegSamplingInfoC2.getFormatName() + "，转 YUV422 失败");
        } finally {
            bitmapDecodeByteArray.recycle();
        }
    }

    @NotNull
    public final JpegSamplingInfo c(@NotNull byte[] jpeg) {
        Intrinsics.checkNotNullParameter(jpeg, "jpeg");
        return jia.a.c(jpeg);
    }
}
