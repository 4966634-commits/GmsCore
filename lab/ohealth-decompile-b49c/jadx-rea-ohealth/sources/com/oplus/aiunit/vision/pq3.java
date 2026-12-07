package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.image.ImageFormat;
import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\rB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/pq3;", "Lcom/oplus/aiunit/vision/n0a;", "Lcom/oplus/aiunit/vision/o3a;", "imageSizeReader", "<init>", "(Lcom/oplus/aiunit/vision/o3a;)V", "Lcom/oplus/aiunit/vision/l3a;", "record", "Lcom/oplus/aiunit/vision/ix6;", "context", "Lcom/oplus/aiunit/vision/w74;", "convertedImageFileWriter", "Lkotlin/UInt;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/l3a;Lcom/oplus/aiunit/vision/ix6;Lcom/oplus/aiunit/vision/w74;)I", "", "payload", "b", "([B)[B", "Lcom/oplus/aiunit/vision/o3a;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class pq3 implements n0a {

    @Deprecated
    @NotNull
    public static final ud7 c = new ud7("CompressedImageBridge", "convert", null, 4, null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final o3a imageSizeReader;

    public pq3(@NotNull o3a imageSizeReader) {
        Intrinsics.checkNotNullParameter(imageSizeReader, "imageSizeReader");
        this.imageSizeReader = imageSizeReader;
    }

    @Override // com.oplus.aiunit.vision.n0a
    public int a(@NotNull ImageResourceRecord record, @NotNull EncodingContext context, @NotNull w74 convertedImageFileWriter) {
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(convertedImageFileWriter, "convertedImageFileWriter");
        if (StringsKt.isBlank(record.getKey().getName())) {
            return 0;
        }
        ImageFormat imageFormatA = ImageFormat.INSTANCE.a(record.getKey().getImgFormat());
        if (imageFormatA == null) {
            throw new IllegalArgumentException("不支持的目标图片格式 value: " + record.getKey().getImgFormat());
        }
        if (imageFormatA != ImageFormat.PNG && imageFormatA != ImageFormat.JPG) {
            throw new IllegalArgumentException(imageFormatA + " 不属于压缩格式，请通过 RasterImageDataConvertBridge 走像素转换");
        }
        String strE = r0h.a.e(context.getPackageResourceRoot(), record.getKey().getName());
        ImageSize imageSizeA = this.imageSizeReader.a(strE);
        if (imageSizeA == null) {
            throw new IllegalArgumentException("图片源尺寸读取失败（文件缺失 / 损坏 / 路径为目录）: name=" + record.getKey().getName() + " path=" + strE);
        }
        int screenWidth = context.getDeviceProfile().getScreenWidth();
        int screenHeight = context.getDeviceProfile().getScreenHeight();
        if (imageSizeA.getWidth() > screenWidth || imageSizeA.getHeight() > screenHeight) {
            ud7.d(c, "compressed passthrough exceeds device bounds, crop not applied: name=" + record.getKey().getName() + " src=" + imageSizeA.getWidth() + "x" + imageSizeA.getHeight() + " device=" + screenWidth + "x" + screenHeight, null, 2, null);
        }
        byte[] bArrB = b(PlatformFileIO_androidKt.h(strE));
        convertedImageFileWriter.a(context.getPackageResourceRoot(), new ConvertedImageFileItem(record.getKey().getName(), new ujb(imageSizeA.getWidth(), imageSizeA.getHeight(), imageFormatA.getValue(), bArrB, false, 16, null).f()));
        return UInt.m4984constructorimpl(bArrB.length);
    }

    public final byte[] b(byte[] payload) {
        int iA = ya4.a.a(payload);
        byte[] bArrCopyOf = Arrays.copyOf(payload, payload.length + 4);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, newSize)");
        bArrCopyOf[payload.length] = (byte) (iA & 255);
        bArrCopyOf[payload.length + 1] = (byte) ((iA >>> 8) & 255);
        bArrCopyOf[payload.length + 2] = (byte) ((iA >>> 16) & 255);
        bArrCopyOf[payload.length + 3] = (byte) ((iA >>> 24) & 255);
        return bArrCopyOf;
    }

    public /* synthetic */ pq3(o3a o3aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new o3a() : o3aVar);
    }
}
