package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.image.ImageFormat;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \b2\u00020\u0001:\u0001\u0011B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ0\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0011\u0010\u0012J@\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/llf;", "Lcom/oplus/aiunit/vision/n0a;", "Lcom/oplus/aiunit/vision/f3a;", "decoder", "<init>", "(Lcom/oplus/aiunit/vision/f3a;)V", "", "payload", "b", "([B)[B", "Lcom/oplus/aiunit/vision/l3a;", "record", "Lcom/oplus/aiunit/vision/ix6;", "context", "Lcom/oplus/aiunit/vision/w74;", "convertedImageFileWriter", "Lkotlin/UInt;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/l3a;Lcom/oplus/aiunit/vision/ix6;Lcom/oplus/aiunit/vision/w74;)I", "Lcom/oplus/aiunit/vision/ujb;", "decoded", "Lcom/heytap/facekit/converter/image/ImageFormat;", "targetFormat", "c", "(Lcom/oplus/aiunit/vision/l3a;Lcom/oplus/aiunit/vision/ix6;Lcom/oplus/aiunit/vision/w74;Lcom/oplus/aiunit/vision/ujb;Lcom/heytap/facekit/converter/image/ImageFormat;)I", "Lcom/oplus/aiunit/vision/f3a;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class llf implements n0a {

    @Deprecated
    @NotNull
    public static final ud7 c = new ud7("RasterImageBridge", "convert", null, 4, null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final f3a decoder;

    public llf(@NotNull f3a decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        this.decoder = decoder;
    }

    private final byte[] b(byte[] payload) {
        int iA = ya4.a.a(payload);
        byte[] bArrCopyOf = Arrays.copyOf(payload, payload.length + 4);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, newSize)");
        bArrCopyOf[payload.length] = (byte) (iA & 255);
        bArrCopyOf[payload.length + 1] = (byte) ((iA >>> 8) & 255);
        bArrCopyOf[payload.length + 2] = (byte) ((iA >>> 16) & 255);
        bArrCopyOf[payload.length + 3] = (byte) ((iA >>> 24) & 255);
        return bArrCopyOf;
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
        if (imageFormatA != ImageFormat.RGB565 && imageFormatA != ImageFormat.RGBA8888 && imageFormatA != ImageFormat.RGBA4444) {
            throw new IllegalArgumentException(imageFormatA + " 不属于光栅格式，请通过 CompressedImageDataConvertBridge 透传");
        }
        f1a.a.c(record.getKey().getName(), "Raster 桥仅允许 png 源");
        String strE = r0h.a.e(context.getPackageResourceRoot(), record.getKey().getName());
        ujb ujbVarB = this.decoder.b(strE);
        if (ujbVarB != null) {
            return c(record, context, convertedImageFileWriter, ujbVarB, imageFormatA);
        }
        throw new IllegalArgumentException("图片源解码失败（文件缺失 / 损坏 / 路径为目录）: name=" + record.getKey().getName() + " path=" + strE);
    }

    public final int c(ImageResourceRecord record, EncodingContext context, w74 convertedImageFileWriter, ujb decoded, ImageFormat targetFormat) {
        int screenWidth = context.getDeviceProfile().getScreenWidth();
        int screenHeight = context.getDeviceProfile().getScreenHeight();
        ujb ujbVarA = e3a.a.a(decoded, screenWidth, screenHeight);
        if (ujbVarA != decoded) {
            ud7.d(c, "crop oversized image: name=" + record.getKey().getName() + " src=" + decoded.getWidth() + "x" + decoded.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String() + " → cropped=" + ujbVarA.getWidth() + "x" + ujbVarA.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String() + " device=" + screenWidth + "x" + screenHeight, null, 2, null);
        }
        int tintColor = record.getKey().getTintColor();
        boolean z = tintColor != 0 && zop.a.a(ujbVarA.getPixelData()) && targetFormat == ImageFormat.RGB565;
        ujb ujbVar = (z || tintColor == 0) ? ujbVarA : new ujb(ujbVarA.getWidth(), ujbVarA.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String(), ujbVarA.getFormat(), ooe.a.a(ujbVarA.getPixelData(), tintColor), false, 16, null);
        byte[] bArrB = b(z ? noe.a.a(ujbVar, targetFormat, tintColor) : noe.b(noe.a, ujbVar, targetFormat, 0, 4, null));
        convertedImageFileWriter.a(context.getPackageResourceRoot(), new ConvertedImageFileItem(h3a.a(record.getKey()), new ujb(ujbVarA.getWidth(), ujbVarA.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String(), targetFormat.getValue(), bArrB, false, 16, null).f()));
        return UInt.m4984constructorimpl(bArrB.length);
    }

    public /* synthetic */ llf(f3a f3aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new f3a() : f3aVar);
    }
}
