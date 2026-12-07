package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/fen;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "time", "", "viewportW", "viewportH", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;II)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeOverlayBitmapComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeOverlayBitmapComposer.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/widget/TimeOverlayBitmapComposer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,52:1\n1#2:53\n*E\n"})
/* loaded from: classes2.dex */
public final class fen {

    @NotNull
    public static final fen a = new fen();

    @Nullable
    public final Bitmap a(@NotNull TemplateTimeState time, int viewportW, int viewportH) {
        Intrinsics.checkNotNullParameter(time, "time");
        if (viewportW <= 0 || viewportH <= 0) {
            return null;
        }
        Bitmap timeBgBp = time.getTimeBgBp();
        if (timeBgBp == null || timeBgBp.isRecycled()) {
            timeBgBp = null;
        }
        Bitmap timeBp = time.getTimeBp();
        if (timeBp == null || timeBp.isRecycled()) {
            timeBp = null;
        }
        boolean z = false;
        boolean z2 = (timeBgBp == null || time.getTimeBgStartX() == null || time.getTimeBgStartY() == null || time.getTimeBgWidth() == null || time.getTimeBgHeight() == null || time.getTimeBgWidth().floatValue() <= 0.0f || time.getTimeBgHeight().floatValue() <= 0.0f) ? false : true;
        if (timeBp != null && time.getStartX() != null && time.getStartY() != null && time.getWidth() != null && time.getHeight() != null && time.getWidth().floatValue() > 0.0f && time.getHeight().floatValue() > 0.0f) {
            z = true;
        }
        if (!z2 && !z) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(viewportW, viewportH, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        if (z2) {
            Float timeBgStartX = time.getTimeBgStartX();
            Intrinsics.checkNotNull(timeBgStartX);
            float fFloatValue = timeBgStartX.floatValue();
            Float timeBgStartY = time.getTimeBgStartY();
            Intrinsics.checkNotNull(timeBgStartY);
            float fFloatValue2 = timeBgStartY.floatValue();
            float fFloatValue3 = time.getTimeBgStartX().floatValue();
            Float timeBgWidth = time.getTimeBgWidth();
            Intrinsics.checkNotNull(timeBgWidth);
            float fFloatValue4 = fFloatValue3 + timeBgWidth.floatValue();
            float fFloatValue5 = time.getTimeBgStartY().floatValue();
            Float timeBgHeight = time.getTimeBgHeight();
            Intrinsics.checkNotNull(timeBgHeight);
            RectF rectF = new RectF(fFloatValue, fFloatValue2, fFloatValue4, fFloatValue5 + timeBgHeight.floatValue());
            Intrinsics.checkNotNull(timeBgBp);
            canvas.drawBitmap(timeBgBp, (Rect) null, rectF, paint);
        }
        if (z) {
            Float startX = time.getStartX();
            Intrinsics.checkNotNull(startX);
            float fFloatValue6 = startX.floatValue();
            Float startY = time.getStartY();
            Intrinsics.checkNotNull(startY);
            float fFloatValue7 = startY.floatValue();
            float fFloatValue8 = time.getStartX().floatValue();
            Float width = time.getWidth();
            Intrinsics.checkNotNull(width);
            float fFloatValue9 = fFloatValue8 + width.floatValue();
            float fFloatValue10 = time.getStartY().floatValue();
            Float height = time.getHeight();
            Intrinsics.checkNotNull(height);
            RectF rectF2 = new RectF(fFloatValue6, fFloatValue7, fFloatValue9, fFloatValue10 + height.floatValue());
            Intrinsics.checkNotNull(timeBp);
            canvas.drawBitmap(timeBp, (Rect) null, rectF2, paint);
        }
        return bitmapCreateBitmap;
    }
}
