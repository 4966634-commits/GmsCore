package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/z1n;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", TtmlNode.ATTR_TTS_ORIGIN, "stroke", "b", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "source", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateStrokeExportHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateStrokeExportHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStrokeExportHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
/* loaded from: classes2.dex */
public final class z1n {

    @NotNull
    public static final z1n a = new z1n();

    public final Bitmap a(Bitmap source) {
        Bitmap bitmapCopy;
        return (source.isRecycled() || source.getConfig() != Bitmap.Config.HARDWARE || (bitmapCopy = source.copy(Bitmap.Config.ARGB_8888, false)) == null) ? source : bitmapCopy;
    }

    @Nullable
    public final Bitmap b(@Nullable Bitmap origin, @Nullable Bitmap stroke) {
        if (origin == null || origin.isRecycled()) {
            return null;
        }
        if (stroke != null && !stroke.isRecycled()) {
            int width = origin.getWidth();
            int height = origin.getHeight();
            if (width > 0 && height > 0) {
                Bitmap bitmapA = a(origin);
                Bitmap bitmapA2 = a(stroke);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint(3);
                Rect rect = new Rect(0, 0, width, height);
                canvas.drawBitmap(bitmapA, (Rect) null, rect, paint);
                canvas.drawBitmap(bitmapA2, (Rect) null, rect, paint);
                if (bitmapA != origin) {
                    bitmapA.recycle();
                }
                if (bitmapA2 != stroke) {
                    bitmapA2.recycle();
                }
                return bitmapCreateBitmap;
            }
        }
        return origin;
    }
}
