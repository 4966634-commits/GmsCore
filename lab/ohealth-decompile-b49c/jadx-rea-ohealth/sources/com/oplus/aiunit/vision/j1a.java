package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "filePath", "c", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/graphics/ColorSpace;", "colorSpace", "b", "(Landroid/graphics/ColorSpace;)Ljava/lang/String;", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class j1a {
    public static final String b(ColorSpace colorSpace) {
        if (colorSpace == null) {
            return "unknown";
        }
        String name = colorSpace.getName();
        Intrinsics.checkNotNullExpressionValue(name, "colorSpace.name");
        String string = StringsKt.trim((CharSequence) name).toString();
        return string.length() == 0 ? "unknown" : string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final String c(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        try {
            ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(new File(filePath));
            Intrinsics.checkNotNullExpressionValue(sourceCreateSource, "createSource(File(filePath))");
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(sourceCreateSource, new ImageDecoder.OnHeaderDecodedListener() { // from class: com.oplus.aiunit.vision.i1a
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    j1a.d(objectRef, imageDecoder, imageInfo, source);
                }
            });
            Intrinsics.checkNotNullExpressionValue(bitmapDecodeBitmap, "decodeBitmap(source) { d…nfo.colorSpace)\n        }");
            bitmapDecodeBitmap.recycle();
            return (String) objectRef.element;
        } catch (Throwable th) {
            new ud7("ImageIccProfileProbe", "probeColorSpaceName", null, 4, null).c("native probe failed: path=" + filePath, th);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.String] */
    public static final void d(Ref.ObjectRef name, ImageDecoder decoder, ImageDecoder.ImageInfo info, ImageDecoder.Source source) {
        Intrinsics.checkNotNullParameter(name, "$name");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(source, "<anonymous parameter 2>");
        decoder.setTargetSize(1, 1);
        name.element = b(info.getColorSpace());
    }
}
