package com.oplus.aiunit.vision;

import android.animation.TypeEvaluator;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/py7;", "Landroid/animation/TypeEvaluator;", "", "<init>", "()V", "", "fraction", "startValue", "endValue", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(F[F[F)[F", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class py7 implements TypeEvaluator<float[]> {
    @Override // android.animation.TypeEvaluator
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public float[] evaluate(float fraction, @NotNull float[] startValue, @NotNull float[] endValue) {
        Intrinsics.checkNotNullParameter(startValue, "startValue");
        Intrinsics.checkNotNullParameter(endValue, "endValue");
        float[] fArr = new float[startValue.length];
        int length = startValue.length;
        for (int i = 0; i < length; i++) {
            float f = startValue[i];
            fArr[i] = f + ((endValue[i] - f) * fraction);
        }
        return fArr;
    }
}
