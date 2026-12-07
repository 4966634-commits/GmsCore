package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.image.ImageFormat;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0010\u0016\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JW\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010%J'\u0010&\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010'JW\u0010+\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010\u000fJ\u001f\u0010.\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\u0012¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/noe;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ujb;", "source", "Lcom/heytap/facekit/converter/image/ImageFormat;", "targetFormat", "", "tintArgb", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ujb;Lcom/heytap/facekit/converter/image/ImageFormat;I)[B", "rgba", "c", "([B)[B", "width", "f", "([BI)[B", "src", "srcRowStart", "dst", "dstRowStart", "", "errA", "errR", "errG", "errB", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "([BI[BII[J[J[J[J)V", "", "want", "j", "(J)I", "r", "k", "(I)J", "g", "([BII)[B", "tintR", "tintG", "tintB", CmcdData.STREAMING_FORMAT_HLS, "([BI[BII[JIII)V", "d", "e", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPixelFormatConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PixelFormatConverter.kt\ncom/heytap/facekit/packageBin/image/pixel/PixelFormatConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,419:1\n1#2:420\n*E\n"})
/* loaded from: classes8.dex */
public final class noe {

    @NotNull
    public static final noe a = new noe();

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageFormat.values().length];
            try {
                iArr[ImageFormat.RGBA8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageFormat.RGB565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageFormat.RGBA4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageFormat.PNG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ImageFormat.JPG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ byte[] b(noe noeVar, ujb ujbVar, ImageFormat imageFormat, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return noeVar.a(ujbVar, imageFormat, i);
    }

    @NotNull
    public final byte[] a(@NotNull ujb source, @NotNull ImageFormat targetFormat, int tintArgb) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(targetFormat, "targetFormat");
        if (source.getPixelData().length % 4 != 0) {
            throw new IllegalArgumentException("RGBA8888 像素数据长度必须是 4 的倍数，当前: " + source.getPixelData().length);
        }
        boolean z = tintArgb != 0 && zop.a.a(source.getPixelData());
        if (z && targetFormat == ImageFormat.RGBA8888) {
            throw new IllegalArgumentException("RGBA8888 不支持 mask tint；请先在 RGBA8888 中间像素上调用 PixelTint.applyRgbKeepAlpha");
        }
        int i = a.$EnumSwitchMapping$0[targetFormat.ordinal()];
        if (i == 1) {
            return c(source.getPixelData());
        }
        if (i == 2) {
            return z ? e(source.getPixelData(), tintArgb) : d(source.getPixelData());
        }
        if (i == 3) {
            return z ? g(source.getPixelData(), source.getWidth(), tintArgb) : f(source.getPixelData(), source.getWidth());
        }
        if (i != 4 && i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalArgumentException("压缩格式 " + targetFormat + " 不参与像素转换，请走 CompressedImageDataConvertBridge 透传路径");
    }

    public final byte[] c(byte[] rgba) {
        byte[] bArrCopyOf = Arrays.copyOf(rgba, rgba.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
        moe.a.a(bArrCopyOf);
        return bArrCopyOf;
    }

    public final byte[] d(byte[] rgba) {
        byte[] bArr = new byte[rgba.length / 2];
        int i = 0;
        int i2 = 0;
        while (i < rgba.length) {
            int i3 = rgba[i + 3] & 255;
            int i4 = (((((rgba[i] & 255) * i3) / 255) & 248) << 8) | (((((rgba[i + 1] & 255) * i3) / 255) & 252) << 3) | ((((rgba[i + 2] & 255) * i3) / 255) >> 3);
            bArr[i2] = (byte) (i4 & 255);
            bArr[i2 + 1] = (byte) (i4 >> 8);
            i += 4;
            i2 += 2;
        }
        return bArr;
    }

    public final byte[] e(byte[] rgba, int tintArgb) {
        int i;
        int i2;
        int i3;
        int i4 = (tintArgb >>> 16) & 255;
        int i5 = (tintArgb >>> 8) & 255;
        int i6 = tintArgb & 255;
        byte[] bArr = new byte[rgba.length / 2];
        int i7 = 0;
        int i8 = 0;
        while (i7 < rgba.length) {
            int i9 = rgba[i7 + 3] & 255;
            if (i9 > 0 && (rgba[i7] & 255) == 255 && (rgba[i7 + 1] & 255) == 255 && (rgba[i7 + 2] & 255) == 255) {
                i = (i4 * i9) / 255;
                i2 = (i5 * i9) / 255;
                i3 = (i9 * i6) / 255;
            } else {
                i = ((rgba[i7] & 255) * i9) / 255;
                i2 = ((rgba[i7 + 1] & 255) * i9) / 255;
                i3 = ((rgba[i7 + 2] & 255) * i9) / 255;
            }
            int i10 = (i3 >> 3) | ((i & 248) << 8) | ((i2 & 252) << 3);
            bArr[i8] = (byte) (i10 & 255);
            bArr[i8 + 1] = (byte) (i10 >> 8);
            i7 += 4;
            i8 += 2;
        }
        return bArr;
    }

    public final byte[] f(byte[] rgba, int width) {
        if (width <= 0) {
            throw new IllegalArgumentException(("RGBA4444 转换要求 width > 0，当前: " + width).toString());
        }
        int length = rgba.length / 4;
        if (length % width != 0) {
            throw new IllegalArgumentException(("RGBA4444 转换要求 pixelCount % width == 0，pixelCount=" + length + " width=" + width).toString());
        }
        int i = length / width;
        int i2 = width + 2;
        long[] jArr = new long[i2];
        long[] jArr2 = new long[i2];
        long[] jArr3 = new long[i2];
        long[] jArr4 = new long[i2];
        int length2 = rgba.length / 2;
        byte[] bArr = new byte[length2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < i) {
            int i6 = width;
            i(rgba, i3, bArr, i4, i6, jArr, jArr2, jArr3, jArr4);
            i3 += i6 * 4;
            i4 += i6 * 2;
            i5++;
            width = i6;
        }
        if (length2 == rgba.length / 2) {
            return bArr;
        }
        throw new IllegalStateException(("RGBA4444 输出长度异常，expect=" + (rgba.length / 2) + " actual=" + length2).toString());
    }

    public final byte[] g(byte[] rgba, int width, int tintArgb) {
        if (width <= 0) {
            throw new IllegalArgumentException("RGBA4444 转换要求 width > 0，当前: " + width);
        }
        int length = rgba.length / 4;
        if (length % width != 0) {
            throw new IllegalArgumentException("RGBA4444 转换要求 pixelCount % width == 0，pixelCount=" + length + " width=" + width);
        }
        int i = length / width;
        int iJ = j((tintArgb >>> 16) & 255);
        int iJ2 = j((tintArgb >>> 8) & 255);
        int iJ3 = j(tintArgb & 255);
        long[] jArr = new long[width + 2];
        byte[] bArr = new byte[rgba.length / 2];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            h(rgba, i2, bArr, i3, width, jArr, iJ, iJ2, iJ3);
            i2 += width * 4;
            i3 += width * 2;
        }
        return bArr;
    }

    public final void h(byte[] src, int srcRowStart, byte[] dst, int dstRowStart, int width, long[] errA, int tintR, int tintG, int tintB) {
        long jK = 0;
        errA[0] = 0;
        for (int i = 0; i < width; i++) {
            int i2 = src[(i * 4) + srcRowStart + 3] & 255;
            int i3 = dstRowStart + (i * 2);
            if (i2 == 0) {
                dst[i3] = 0;
                dst[i3 + 1] = 0;
                int i4 = i + 1;
                long j = ((jK * 2) / 4) + errA[i4];
                jK = j - k(j(j));
                long j2 = jK / 4;
                errA[i] = errA[i] + j2;
                errA[i4] = j2;
            } else {
                long j3 = i2 + ((jK * 2) / 4);
                int i5 = i + 1;
                long j4 = j3 + errA[i5];
                int iJ = j(j4);
                if (iJ == 0) {
                    dst[i3] = 0;
                    dst[i3 + 1] = 0;
                } else {
                    int i6 = (tintB << 4) | iJ | (tintG << 8) | (tintR << 12);
                    dst[i3] = (byte) (i6 & 255);
                    dst[i3 + 1] = (byte) ((i6 >> 8) & 255);
                }
                long jK2 = j4 - k(iJ);
                long j5 = jK2 / 4;
                errA[i] = errA[i] + j5;
                errA[i5] = j5;
                jK = jK2;
            }
        }
    }

    public final void i(byte[] src, int srcRowStart, byte[] dst, int dstRowStart, int width, long[] errA, long[] errR, long[] errG, long[] errB) {
        int i = 0;
        long j = 0;
        errA[0] = 0;
        errR[0] = 0;
        errG[0] = 0;
        errB[0] = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (i < width) {
            int i2 = srcRowStart + (i * 4);
            int i3 = src[i2] & 255;
            int i4 = src[i2 + 1] & 255;
            int i5 = src[i2 + 2] & 255;
            int i6 = i;
            int i7 = i6 + 1;
            long j5 = (src[i2 + 3] & 255) + ((j * 2) / 4) + errA[i7];
            long j6 = i3 + ((j2 * 2) / 4) + errR[i7];
            long j7 = i4 + ((j3 * 2) / 4) + errG[i7];
            long j8 = i5 + ((j4 * 2) / 4) + errB[i7];
            int iJ = j(j5);
            int iJ2 = j(j6);
            int iJ3 = j(j7);
            int iJ4 = j(j8);
            int i8 = iJ | (iJ4 << 4) | (iJ3 << 8) | (iJ2 << 12);
            int i9 = dstRowStart + (i6 * 2);
            dst[i9] = (byte) (i8 & 255);
            dst[i9 + 1] = (byte) ((i8 >> 8) & 255);
            long jK = j5 - k(iJ);
            long jK2 = j6 - k(iJ2);
            long jK3 = j7 - k(iJ3);
            long jK4 = j8 - k(iJ4);
            long j9 = jK / 4;
            errA[i6] = errA[i6] + j9;
            long j10 = jK2 / 4;
            errR[i6] = errR[i6] + j10;
            long j11 = jK3 / 4;
            errG[i6] = errG[i6] + j11;
            long j12 = jK4 / 4;
            errB[i6] = errB[i6] + j12;
            errA[i7] = j9;
            errR[i7] = j10;
            errG[i7] = j11;
            errB[i7] = j12;
            i = i7;
            j = jK;
            j3 = jK3;
            j2 = jK2;
            j4 = jK4;
        }
    }

    public final int j(long want) {
        if (want <= 0) {
            return 0;
        }
        if (want >= 240) {
            return 15;
        }
        return (int) (want >> 4);
    }

    public final long k(int r) {
        return r * 17;
    }
}
