package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.model.TimeSide;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/s80;", "", "<init>", "()V", "", "imageWidth", "imageHeight", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "timeSide", "Landroid/graphics/RectF;", "areaRect", "Landroid/graphics/Rect;", "subjectRect", "clampRect", "Lcom/oplus/aiunit/vision/phj;", "b", "(IILcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;Landroid/graphics/RectF;Landroid/graphics/Rect;Landroid/graphics/RectF;)Lcom/oplus/aiunit/vision/phj;", "", "ideal", "minT", "maxT", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FFF)F", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class s80 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TimeSide.values().length];
            try {
                iArr[TimeSide.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeSide.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeSide.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimeSide.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final float a(float ideal, float minT, float maxT) {
        return minT <= maxT ? RangesKt.coerceIn(ideal, minT, maxT) : (minT + maxT) * 0.5f;
    }

    @NotNull
    public final SmartTransform b(int imageWidth, int imageHeight, @NotNull TimeSide timeSide, @NotNull RectF areaRect, @NotNull Rect subjectRect, @NotNull RectF clampRect) {
        Pair pair;
        Intrinsics.checkNotNullParameter(timeSide, "timeSide");
        Intrinsics.checkNotNullParameter(areaRect, "areaRect");
        Intrinsics.checkNotNullParameter(subjectRect, "subjectRect");
        Intrinsics.checkNotNullParameter(clampRect, "clampRect");
        float f = imageWidth;
        float f2 = imageHeight;
        float fWidth = areaRect.width();
        float fHeight = areaRect.height();
        float fCoerceAtLeast = RangesKt.coerceAtLeast(subjectRect.width(), 1.0f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(subjectRect.height(), 1.0f);
        float fMin = Math.min(fWidth / fCoerceAtLeast, fHeight / fCoerceAtLeast2);
        float fMax = Math.max(clampRect.width() / f, clampRect.height() / f2);
        float fCoerceAtLeast3 = RangesKt.coerceAtLeast(Math.max(fMin, fMax), 0.01f);
        float f3 = f * fCoerceAtLeast3;
        float f4 = f2 * fCoerceAtLeast3;
        float f5 = fCoerceAtLeast * fCoerceAtLeast3;
        float f6 = fCoerceAtLeast2 * fCoerceAtLeast3;
        int i = b.$EnumSwitchMapping$0[timeSide.ordinal()];
        if (i == 1) {
            pair = TuplesKt.to(Float.valueOf(areaRect.left + ((fWidth - f5) / 2.0f)), Float.valueOf(areaRect.top));
        } else if (i == 2) {
            pair = TuplesKt.to(Float.valueOf(areaRect.left + ((fWidth - f5) / 2.0f)), Float.valueOf(areaRect.bottom - f6));
        } else if (i == 3) {
            pair = TuplesKt.to(Float.valueOf(areaRect.left), Float.valueOf(areaRect.top + 40.0f));
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            pair = TuplesKt.to(Float.valueOf(areaRect.right - f5), Float.valueOf(areaRect.top + 40.0f));
        }
        float fFloatValue = ((Number) pair.component1()).floatValue();
        float fFloatValue2 = ((Number) pair.component2()).floatValue();
        float f7 = clampRect.right - f3;
        float f8 = clampRect.left;
        float f9 = clampRect.bottom - f4;
        float f10 = clampRect.top;
        float fA = a(fFloatValue - (subjectRect.left * fCoerceAtLeast3), f7, f8);
        float fA2 = a(fFloatValue2 - (subjectRect.top * fCoerceAtLeast3), f9, f10);
        yr6.a.d("smartAS", "align subject timeSide=" + timeSide + " gravity=(" + fFloatValue + Consistents.CONTACT_DOS + fFloatValue2 + ") subject=" + subjectRect + " area=(" + areaRect.left + Consistents.CONTACT_DOS + areaRect.top + Consistents.CONTACT_DOS + areaRect.right + Consistents.CONTACT_DOS + areaRect.bottom + ") scaleFit=" + fMin + " scaleMinClamp=" + fMax + " scale=" + fCoerceAtLeast3 + " translate=(" + fA + Consistents.CONTACT_DOS + fA2 + ") rangeTx=[" + f7 + Consistents.CONTACT_DOS + f8 + "] rangeTy=[" + f9 + Consistents.CONTACT_DOS + f10 + "]");
        return new SmartTransform(fCoerceAtLeast3, fA, fA2, timeSide, fWidth, fHeight, new RectF(areaRect), null, null, null, null, null, null, 8064, null);
    }
}
