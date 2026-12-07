package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;
import androidx.camera.video.AudioStats;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.Variant;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public class arh extends dn6 {
    public static final double[] l = {AudioStats.AUDIO_AMPLITUDE_NONE, 21.0d, 51.0d, 121.0d, 151.0d, 191.0d, 271.0d, 321.0d, 360.0d};
    public static final double[] m = {45.0d, 95.0d, 45.0d, 20.0d, 45.0d, 90.0d, 45.0d, 45.0d, 45.0d};
    public static final double[] n = {120.0d, 120.0d, 20.0d, 45.0d, 20.0d, 15.0d, 20.0d, 120.0d, 120.0d};

    /* JADX WARN: Illegal instructions before constructor call */
    public arh(dp8 dp8Var, boolean z, double d) {
        Variant variant = Variant.EXPRESSIVE;
        min minVarC = min.c(pib.f(dp8Var.d() + 240.0d), 40.0d);
        double[] dArr = l;
        super(dp8Var, variant, z, d, minVarC, min.c(dn6.a(dp8Var, dArr, m), 24.0d), min.c(dn6.a(dp8Var, dArr, n), 32.0d), min.c(pib.f(dp8Var.d() + 15.0d), 8.0d), min.c(pib.f(dp8Var.d() + 15.0d), 12.0d));
    }
}
