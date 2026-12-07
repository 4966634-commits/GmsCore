package com.oplus.aiunit.vision;

import android.graphics.Color;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\f\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/bg3;", "", "<init>", "()V", "", "finalArgb", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)F", "", "tones", "maxHueDeg", "b", "(Ljava/util/List;IF)I", "d", "(Ljava/util/List;I)I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColorPickerFinalColorCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorPickerFinalColorCodec.kt\ncom/heytap/health/watchface/business/colorpicker/ColorPickerFinalColorCodec\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,103:1\n1878#2,3:104\n1878#2,3:107\n*S KotlinDebug\n*F\n+ 1 ColorPickerFinalColorCodec.kt\ncom/heytap/health/watchface/business/colorpicker/ColorPickerFinalColorCodec\n*L\n71#1:104,3\n89#1:107,3\n*E\n"})
/* loaded from: classes2.dex */
public final class bg3 {

    @NotNull
    public static final bg3 a = new bg3();

    public static /* synthetic */ int c(bg3 bg3Var, List list, int i, float f, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            f = 35.0f;
        }
        return bg3Var.b(list, i, f);
    }

    public final float a(int finalArgb) {
        float[] fArr = new float[3];
        Color.colorToHSV(finalArgb | ViewCompat.MEASURED_STATE_MASK, fArr);
        float f = fArr[1];
        float f2 = fArr[2];
        return f >= 0.95f ? RangesKt.coerceIn(RangesKt.coerceIn((f2 - 0.2f) / 0.8f, 0.0f, 1.0f) * 0.5f, 0.0f, 0.5f) : f2 >= 0.95f ? RangesKt.coerceIn((RangesKt.coerceIn((1.0f - f) / 0.8f, 0.0f, 1.0f) * 0.5f) + 0.5f, 0.5f, 1.0f) : RangesKt.coerceIn(((RangesKt.coerceIn((f2 - 0.2f) / 0.8f, 0.0f, 1.0f) * 0.5f) + (RangesKt.coerceIn((1.0f - f) / 0.8f, 0.0f, 1.0f) * 0.5f) + 0.5f) * 0.5f, 0.0f, 1.0f);
    }

    public final int b(@NotNull List<Integer> tones, int finalArgb, float maxHueDeg) {
        Intrinsics.checkNotNullParameter(tones, "tones");
        if (tones.isEmpty()) {
            return -1;
        }
        int i = finalArgb | ViewCompat.MEASURED_STATE_MASK;
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        if (fArr[1] < 0.08f) {
            return d(tones, i);
        }
        float f = fArr[0];
        float[] fArr2 = new float[3];
        float f2 = Float.MAX_VALUE;
        int i2 = 0;
        int i3 = -1;
        for (Object obj : tones) {
            int i4 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Color.colorToHSV(((Number) obj).intValue() | ViewCompat.MEASURED_STATE_MASK, fArr2);
            float fAbs = Math.abs(fArr2[0] - f);
            float fMin = Math.min(fAbs, 360.0f - fAbs);
            if (fMin < f2) {
                i3 = i2;
                f2 = fMin;
            }
            i2 = i4;
        }
        if (i3 < 0 || f2 > maxHueDeg) {
            return -1;
        }
        return i3;
    }

    public final int d(List<Integer> tones, int finalArgb) {
        int iRed = Color.red(finalArgb);
        int iGreen = Color.green(finalArgb);
        int iBlue = Color.blue(finalArgb);
        int i = -1;
        long j = Long.MAX_VALUE;
        int i2 = 0;
        for (Object obj : tones) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int iIntValue = ((Number) obj).intValue() | ViewCompat.MEASURED_STATE_MASK;
            long jRed = Color.red(iIntValue) - iRed;
            long jGreen = Color.green(iIntValue) - iGreen;
            long jBlue = Color.blue(iIntValue) - iBlue;
            long j2 = (jRed * jRed) + (jGreen * jGreen) + (jBlue * jBlue);
            if (j2 < j) {
                i = i2;
                j = j2;
            }
            i2 = i3;
        }
        return i;
    }
}
