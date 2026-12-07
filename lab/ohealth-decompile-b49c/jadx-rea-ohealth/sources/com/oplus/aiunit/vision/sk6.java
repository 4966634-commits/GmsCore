package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u000b\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "radius", "", "number", "", "b", "(FI)[F", "pointX", "pointY", "c", "(FIFF)[F", "halfWidth", "halfHeight", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FF)[F", "gdx_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class sk6 {
    @NotNull
    public static final float[] a(float f, float f2) {
        float f3 = -f;
        float f4 = -f2;
        return new float[]{f3, f4, f, f4, f, f2, f3, f2};
    }

    @NotNull
    public static final float[] b(float f, int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            double d = ((i2 * 2) * 3.141592653589793d) / i;
            float fSin = ((float) Math.sin(d)) * f;
            float fCos = ((float) Math.cos(d)) * f;
            arrayList.add(Float.valueOf(fSin));
            arrayList.add(Float.valueOf(fCos));
        }
        return CollectionsKt.toFloatArray(arrayList);
    }

    @NotNull
    public static final float[] c(float f, int i, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            double d = ((i2 * 2) * 3.141592653589793d) / i;
            float fSin = (((float) Math.sin(d)) * f) + f2;
            float fCos = (((float) Math.cos(d)) * f) + f3;
            arrayList.add(Float.valueOf(fSin));
            arrayList.add(Float.valueOf(fCos));
        }
        return CollectionsKt.toFloatArray(arrayList);
    }
}
