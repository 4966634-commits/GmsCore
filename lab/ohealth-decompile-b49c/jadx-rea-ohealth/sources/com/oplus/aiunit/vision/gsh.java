package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;
import androidx.camera.video.AudioStats;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.Variant;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public class gsh extends dn6 {
    public static final double[] l = {AudioStats.AUDIO_AMPLITUDE_NONE, 41.0d, 61.0d, 101.0d, 131.0d, 181.0d, 251.0d, 301.0d, 360.0d};
    public static final double[] m = {18.0d, 15.0d, 10.0d, 12.0d, 15.0d, 18.0d, 15.0d, 12.0d, 12.0d};
    public static final double[] n = {35.0d, 30.0d, 20.0d, 25.0d, 30.0d, 35.0d, 30.0d, 25.0d, 25.0d};

    /* JADX WARN: Illegal instructions before constructor call */
    public gsh(dp8 dp8Var, boolean z, double d) {
        Variant variant = Variant.VIBRANT;
        min minVarC = min.c(dp8Var.d(), 200.0d);
        double[] dArr = l;
        super(dp8Var, variant, z, d, minVarC, min.c(dn6.a(dp8Var, dArr, m), 24.0d), min.c(dn6.a(dp8Var, dArr, n), 32.0d), min.c(dp8Var.d(), 10.0d), min.c(dp8Var.d(), 12.0d));
    }
}
