package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/rf3;", "", "<init>", "()V", "", "r", "g", "b", "Lkotlin/Triple;", "d", "(III)Lkotlin/Triple;", "argb", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)I", "c8", "", "(I)D", "linear", "c", "(D)I", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class rf3 {

    @NotNull
    public static final rf3 a = new rf3();

    public final int a(int argb) {
        int i = (argb >>> 24) & 255;
        Triple<Integer, Integer, Integer> tripleD = d((argb >>> 16) & 255, (argb >>> 8) & 255, argb & 255);
        int iIntValue = tripleD.component1().intValue();
        return tripleD.component3().intValue() | (iIntValue << 16) | (i << 24) | (tripleD.component2().intValue() << 8);
    }

    public final double b(int c8) {
        double dCoerceIn = RangesKt.coerceIn(c8, 0, 255) / 255.0d;
        return dCoerceIn <= 0.04045d ? dCoerceIn / 12.92d : Math.pow((dCoerceIn + 0.055d) / 1.055d, 2.4d);
    }

    public final int c(double linear) {
        double dCoerceIn = RangesKt.coerceIn(linear, AudioStats.AUDIO_AMPLITUDE_NONE, 1.0d);
        return RangesKt.coerceIn(MathKt.roundToInt((dCoerceIn <= 0.0031308d ? dCoerceIn * 12.92d : (Math.pow(dCoerceIn, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d), 0, 255);
    }

    @NotNull
    public final Triple<Integer, Integer, Integer> d(int r, int g, int b) {
        double dB = b(r);
        double dB2 = b(g);
        double dB3 = b(b);
        return new Triple<>(Integer.valueOf(c((0.822592735d * dB) + (0.177533954d * dB2) + (2.7E-8d * dB3))), Integer.valueOf(c((0.0331996d * dB) + (0.966783523d * dB2) + ((-2.0E-9d) * dB3))), Integer.valueOf(c((dB * 0.017085349d) + (dB2 * 0.072395741d) + (dB3 * 0.910301476d))));
    }
}
