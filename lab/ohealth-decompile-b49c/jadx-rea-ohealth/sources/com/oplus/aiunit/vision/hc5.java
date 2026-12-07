package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R,\u0010\u001d\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f0\u001b\u0012\u0004\u0012\u00020\u00170\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/hc5;", "Lcom/oplus/aiunit/vision/qm1;", "<init>", "()V", "Lcom/oplus/aiunit/vision/tm1;", "context", "Lcom/oplus/aiunit/vision/mlf;", "b", "(Lcom/oplus/aiunit/vision/tm1;)Lcom/oplus/aiunit/vision/mlf;", "Lcom/oplus/aiunit/vision/um1;", "request", "Lcom/oplus/aiunit/vision/nlf;", "c", "(Lcom/oplus/aiunit/vision/um1;)Lcom/oplus/aiunit/vision/nlf;", "Lcom/oplus/aiunit/vision/rm1;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/rm1;)I", "", "d", "", "fontPath", TtmlNode.ATTR_TTS_FONT_SIZE, "Landroid/graphics/Paint;", "e", "(Ljava/lang/String;I)Landroid/graphics/Paint;", "", "Lkotlin/Pair;", "Ljava/util/Map;", "paintCache", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultBitmapFontGlyphRasterizer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultBitmapFontGlyphRasterizer.android.kt\ncom/heytap/facekit/packageBin/font/DefaultBitmapFontGlyphRasterizer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,127:1\n1#2:128\n361#3,7:129\n*S KotlinDebug\n*F\n+ 1 DefaultBitmapFontGlyphRasterizer.android.kt\ncom/heytap/facekit/packageBin/font/DefaultBitmapFontGlyphRasterizer\n*L\n89#1:129,7\n*E\n"})
/* loaded from: classes8.dex */
public final class hc5 implements qm1 {

    @NotNull
    public static final hc5 a = new hc5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<Pair<String, Integer>, Paint> paintCache = new LinkedHashMap();

    @Override // com.oplus.aiunit.vision.qm1
    public int a(@NotNull BitmapFontKerningRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Paint paintE = e(request.getContext().getFontPath(), request.getContext().getFontSize());
        char[] chars = Character.toChars(request.getLeadingCodePoint());
        Intrinsics.checkNotNullExpressionValue(chars, "toChars(request.leadingCodePoint)");
        String str = new String(chars);
        char[] chars2 = Character.toChars(request.getTrailingCodePoint());
        Intrinsics.checkNotNullExpressionValue(chars2, "toChars(request.trailingCodePoint)");
        String str2 = new String(chars2);
        return MathKt.roundToInt(paintE.measureText(str + str2) - paintE.measureText(str2));
    }

    @Override // com.oplus.aiunit.vision.qm1
    @NotNull
    public RasterizedFontMetrics b(@NotNull BitmapFontRenderContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getBitsPerPixel() != 8) {
            throw new IllegalArgumentException("Only 8bpp bitmap fonts are supported now.");
        }
        Paint paintE = e(context.getFontPath(), context.getFontSize());
        return new RasterizedFontMetrics(MathKt.roundToInt(paintE.getFontSpacing()), -paintE.getFontMetricsInt().ascent);
    }

    @Override // com.oplus.aiunit.vision.qm1
    @NotNull
    public RasterizedGlyph c(@NotNull BitmapGlyphRasterizeRequest request) {
        byte[] bArrB;
        Intrinsics.checkNotNullParameter(request, "request");
        if (request.getContext().getBitsPerPixel() != 8) {
            throw new IllegalArgumentException("Only 8bpp bitmap fonts are supported now.");
        }
        Paint paintE = e(request.getContext().getFontPath(), request.getContext().getFontSize());
        char[] chars = Character.toChars(request.getCodePoint());
        Intrinsics.checkNotNullExpressionValue(chars, "toChars(request.codePoint)");
        String str = new String(chars);
        Rect rect = new Rect();
        paintE.getTextBounds(str, 0, str.length(), rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        int iRoundToInt = MathKt.roundToInt(paintE.getFontSpacing());
        int iCeil = (int) Math.ceil(paintE.measureText(str));
        if (iWidth <= 0 || iHeight <= 0) {
            bArrB = new byte[0];
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iWidth, iHeight, Bitmap.Config.ALPHA_8);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, Bitmap.Config.ALPHA_8)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(0);
            canvas.drawText(str, -rect.left, -rect.top, paintE);
            bArrB = ic5.b(bitmapCreateBitmap, iWidth, iHeight);
        }
        return new RasterizedGlyph(request.getCodePoint(), iCeil, iRoundToInt, iHeight, iWidth, rect.left, rect.top, bArrB);
    }

    @Override // com.oplus.aiunit.vision.qm1
    public void d() {
        paintCache.clear();
    }

    public final Paint e(String fontPath, int fontSize) {
        Map<Pair<String, Integer>, Paint> map = paintCache;
        Pair<String, Integer> pair = TuplesKt.to(fontPath, Integer.valueOf(fontSize));
        Paint paint = map.get(pair);
        if (paint == null) {
            File file = new File(fontPath);
            if (!file.isFile()) {
                throw new IllegalArgumentException(("Font file does not exist: " + fontPath).toString());
            }
            Paint paint2 = new Paint(1);
            paint2.setColor(-1);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setTextSize(fontSize);
            paint2.setTypeface(Typeface.createFromFile(file));
            paint2.setSubpixelText(true);
            paint2.setLinearText(true);
            map.put(pair, paint2);
            paint = paint2;
        }
        return paint;
    }
}
