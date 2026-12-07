package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.file.model.Constant;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.facekit.converter.image.ImageFormat;
import com.heytap.facekit.platform.JpegYuv422;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0014\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010!¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/owe;", "", "<init>", "()V", "", Constant.SOURCE_PATH, "Lcom/oplus/aiunit/vision/kxe;", "previewSpec", "watchName", "", "e", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/kxe;Ljava/lang/String;)[B", "pngBytes", "spec", "f", "([BLcom/oplus/aiunit/vision/kxe;)[B", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "cornerRadius", "d", "(Ljava/lang/String;IIILjava/lang/String;)[B", "rgb", "quality", "b", "([BIII)[B", "bytes", "", "g", "([B)Z", "payload", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([B)[B", "[B", "pngSignature", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreviewBinBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewBinBuilder.kt\ncom/heytap/facekit/packageBin/image/preview/PreviewBinBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,236:1\n1#2:237\n*E\n"})
/* loaded from: classes8.dex */
public final class owe {

    @NotNull
    public static final owe a = new owe();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final byte[] pngSignature = {-119, 80, 78, 71, 13, 10, 26, 10};

    public static /* synthetic */ byte[] c(owe oweVar, byte[] bArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            i3 = 85;
        }
        return oweVar.b(bArr, i, i2, i3);
    }

    public final byte[] a(byte[] payload) {
        int iA = ya4.a.a(payload);
        byte[] bArrCopyOf = Arrays.copyOf(payload, payload.length + 4);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, newSize)");
        bArrCopyOf[payload.length] = (byte) (iA & 255);
        bArrCopyOf[payload.length + 1] = (byte) ((iA >>> 8) & 255);
        bArrCopyOf[payload.length + 2] = (byte) ((iA >>> 16) & 255);
        bArrCopyOf[payload.length + 3] = (byte) ((iA >>> 24) & 255);
        return bArrCopyOf;
    }

    @NotNull
    public final byte[] b(@NotNull byte[] rgb, int width, int height, int quality) {
        Intrinsics.checkNotNullParameter(rgb, "rgb");
        JpegYuv422 jpegYuv422 = JpegYuv422.a;
        byte[] bArrA = jpegYuv422.a(rgb, width, height, quality);
        JpegSamplingInfo jpegSamplingInfoC = jpegYuv422.c(bArrA);
        if (jpegSamplingInfoC.getIsYuv422() && !jpegSamplingInfoC.getIsProgressive()) {
            return new ujb(width, height, ImageFormat.JPG.getValue(), a(bArrA), false).f();
        }
        throw new IllegalStateException("view_img JPEG 编码结果非 YUV422 baseline: " + jpegSamplingInfoC.getFormatName());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0062  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] d(@NotNull String sourcePath, int width, int height, int cornerRadius, @NotNull String watchName) {
        String str;
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(watchName, "watchName");
        ImageSize imageSizeA = new o3a().a(sourcePath);
        ud7 ud7Var = new ud7("McuResourceGenerator", "buildNativeJpg422PreviewBin", "watch=" + watchName + " path=" + sourcePath);
        if (imageSizeA != null) {
            str = imageSizeA.getWidth() + "x" + imageSizeA.getHeight();
            if (str == null) {
                str = "unknown";
            }
        }
        String str2 = str;
        String str3 = width + "x" + height;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(new ppc().e(sourcePath, width, height, cornerRadius));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            ud7Var.c("Native preview rgb888 process failed: source=" + str2 + " target=" + str3 + " radius=" + cornerRadius, thM4892exceptionOrNullimpl);
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        byte[] bArr = (byte[]) objM4889constructorimpl;
        if (bArr == null) {
            ud7.d(ud7Var, "Native preview rgb888 process returned null, skip view_img.bin: source=" + str2 + " target=" + str3 + " radius=" + cornerRadius, null, 2, null);
            return null;
        }
        try {
            objM4889constructorimpl2 = Result.m4889constructorimpl(c(this, bArr, width, height, 0, 8, null));
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
        if (thM4892exceptionOrNullimpl2 != null) {
            ud7Var.c("view_img JPG422 bin build failed: source=" + str2 + " target=" + str3 + " radius=" + cornerRadius, thM4892exceptionOrNullimpl2);
        }
        return (byte[]) (Result.m4895isFailureimpl(objM4889constructorimpl2) ? null : objM4889constructorimpl2);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x005a  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] e(@NotNull String sourcePath, @NotNull PreviewResourceSpec previewSpec, @NotNull String watchName) {
        String str;
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(previewSpec, "previewSpec");
        Intrinsics.checkNotNullParameter(watchName, "watchName");
        ImageSize imageSizeA = new o3a().a(sourcePath);
        ud7 ud7Var = new ud7("McuResourceGenerator", "buildNativePngPreviewBin", "watch=" + watchName + " path=" + sourcePath);
        if (imageSizeA != null) {
            str = imageSizeA.getWidth() + "x" + imageSizeA.getHeight();
            if (str == null) {
                str = "unknown";
            }
        }
        String str2 = previewSpec.getWidth() + "x" + previewSpec.getHeight();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(new ppc().d(sourcePath, previewSpec.getWidth(), previewSpec.getHeight(), previewSpec.getCornerRadius()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            ud7Var.c("Native preview process failed: source=" + str + " target=" + str2 + " radius=" + previewSpec.getCornerRadius() + " format=" + previewSpec.getFormat(), thM4892exceptionOrNullimpl);
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        byte[] bArr = (byte[]) objM4889constructorimpl;
        if (bArr == null) {
            ud7.d(ud7Var, "Native preview process returned null, skip preview.bin: source=" + str + " target=" + str2 + " radius=" + previewSpec.getCornerRadius() + " format=" + previewSpec.getFormat(), null, 2, null);
            return null;
        }
        try {
            objM4889constructorimpl2 = Result.m4889constructorimpl(f(bArr, previewSpec));
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
        if (thM4892exceptionOrNullimpl2 != null) {
            ud7Var.c("Native preview PNG bin build failed: source=" + str + " target=" + str2 + " radius=" + previewSpec.getCornerRadius() + " format=" + previewSpec.getFormat(), thM4892exceptionOrNullimpl2);
        }
        return (byte[]) (Result.m4895isFailureimpl(objM4889constructorimpl2) ? null : objM4889constructorimpl2);
    }

    @NotNull
    public final byte[] f(@NotNull byte[] pngBytes, @NotNull PreviewResourceSpec spec) {
        Intrinsics.checkNotNullParameter(pngBytes, "pngBytes");
        Intrinsics.checkNotNullParameter(spec, "spec");
        if (!g(pngBytes)) {
            throw new IllegalArgumentException("preview PNG 数据缺少 PNG 签名");
        }
        return new ujb(spec.getWidth(), spec.getHeight(), ImageFormat.PNG.getValue(), a(pngBytes), false).f();
    }

    public final boolean g(byte[] bytes) {
        int length = bytes.length;
        byte[] bArr = pngSignature;
        if (length < bArr.length) {
            return false;
        }
        int length2 = bArr.length;
        for (int i = 0; i < length2; i++) {
            if (bytes[i] != pngSignature[i]) {
                return false;
            }
        }
        return true;
    }
}
