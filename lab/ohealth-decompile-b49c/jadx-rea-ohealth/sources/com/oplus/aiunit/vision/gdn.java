package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/gdn;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "time", "", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Ljava/lang/String;", "Landroid/graphics/Bitmap;", TtmlNode.RUBY_BASE, "", "sourceW", "sourceH", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;II)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeBackgroundBaker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeBackgroundBaker.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TimeBackgroundBaker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n1#2:112\n*E\n"})
/* loaded from: classes2.dex */
public final class gdn {

    @NotNull
    public static final gdn a = new gdn();

    @NotNull
    public final Bitmap a(@NotNull Bitmap base, @Nullable TemplateTimeState time, int sourceW, int sourceH) {
        Bitmap timeBgBp;
        Float timeBgWidth;
        Intrinsics.checkNotNullParameter(base, "base");
        if (time != null && (timeBgBp = time.getTimeBgBp()) != null && (timeBgWidth = time.getTimeBgWidth()) != null) {
            if (timeBgWidth.floatValue() <= 0.0f) {
                timeBgWidth = null;
            }
            if (timeBgWidth != null) {
                float fFloatValue = timeBgWidth.floatValue();
                Float timeBgHeight = time.getTimeBgHeight();
                if (timeBgHeight != null) {
                    if (timeBgHeight.floatValue() <= 0.0f) {
                        timeBgHeight = null;
                    }
                    if (timeBgHeight != null) {
                        float fFloatValue2 = timeBgHeight.floatValue();
                        Integer numValueOf = Integer.valueOf(sourceW);
                        if (numValueOf.intValue() <= 0) {
                            numValueOf = null;
                        }
                        int iIntValue = numValueOf != null ? numValueOf.intValue() : base.getWidth();
                        Integer numValueOf2 = Integer.valueOf(sourceH);
                        if (numValueOf2.intValue() <= 0) {
                            numValueOf2 = null;
                        }
                        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : base.getHeight();
                        float width = base.getWidth() / iIntValue;
                        float height = base.getHeight() / iIntValue2;
                        Float timeBgStartX = time.getTimeBgStartX();
                        float fFloatValue3 = (timeBgStartX != null ? timeBgStartX.floatValue() : 0.0f) * width;
                        Float timeBgStartY = time.getTimeBgStartY();
                        float fFloatValue4 = (timeBgStartY != null ? timeBgStartY.floatValue() : 0.0f) * height;
                        Float timeBgStartX2 = time.getTimeBgStartX();
                        float fFloatValue5 = ((timeBgStartX2 != null ? timeBgStartX2.floatValue() : 0.0f) + fFloatValue) * width;
                        Float timeBgStartY2 = time.getTimeBgStartY();
                        RectF rectF = new RectF(fFloatValue3, fFloatValue4, fFloatValue5, ((timeBgStartY2 != null ? timeBgStartY2.floatValue() : 0.0f) + fFloatValue2) * height);
                        if (!base.isMutable()) {
                            Bitmap bitmapCopy = base.copy(Bitmap.Config.ARGB_8888, true);
                            if (bitmapCopy == null) {
                                return base;
                            }
                            base = bitmapCopy;
                        }
                        Canvas canvas = new Canvas(base);
                        Paint paint = new Paint(1);
                        paint.setFilterBitmap(true);
                        canvas.drawBitmap(timeBgBp, (Rect) null, rectF, paint);
                        hnp.d("TimeBackgroundBaker", "bakeBitmap ok src=" + iIntValue + "x" + iIntValue2 + " out=" + base.getWidth() + "x" + base.getHeight() + " dst=" + rectF);
                    }
                }
            }
        }
        return base;
    }

    @Nullable
    public final String b(@Nullable TemplateTimeState time) {
        Bitmap timeBgBp;
        if (time == null || (timeBgBp = time.getTimeBgBp()) == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(System.identityHashCode(timeBgBp));
        sb.append("|");
        Float timeBgStartX = time.getTimeBgStartX();
        sb.append(timeBgStartX != null ? timeBgStartX.floatValue() : 0.0f);
        sb.append("|");
        Float timeBgStartY = time.getTimeBgStartY();
        sb.append(timeBgStartY != null ? timeBgStartY.floatValue() : 0.0f);
        sb.append("|");
        Float timeBgWidth = time.getTimeBgWidth();
        sb.append(timeBgWidth != null ? timeBgWidth.floatValue() : 0.0f);
        sb.append("|");
        Float timeBgHeight = time.getTimeBgHeight();
        sb.append(timeBgHeight != null ? timeBgHeight.floatValue() : 0.0f);
        return sb.toString();
    }
}
