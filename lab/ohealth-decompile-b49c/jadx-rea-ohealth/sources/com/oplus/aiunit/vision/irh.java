package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;
import androidx.camera.video.AudioStats;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.Variant;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public class irh extends dn6 {
    public irh(dp8 dp8Var, boolean z, double d) {
        super(dp8Var, Variant.RAINBOW, z, d, min.c(dp8Var.d(), 48.0d), min.c(dp8Var.d(), 16.0d), min.c(pib.f(dp8Var.d() + 60.0d), 24.0d), min.c(dp8Var.d(), AudioStats.AUDIO_AMPLITUDE_NONE), min.c(dp8Var.d(), AudioStats.AUDIO_AMPLITUDE_NONE));
    }
}
