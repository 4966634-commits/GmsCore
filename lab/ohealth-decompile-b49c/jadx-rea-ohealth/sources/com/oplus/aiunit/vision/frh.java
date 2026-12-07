package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;
import androidx.camera.video.AudioStats;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.Variant;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public class frh extends dn6 {
    public frh(dp8 dp8Var, boolean z, double d) {
        super(dp8Var, Variant.MONOCHROME, z, d, min.c(dp8Var.d(), AudioStats.AUDIO_AMPLITUDE_NONE), min.c(dp8Var.d(), AudioStats.AUDIO_AMPLITUDE_NONE), min.c(dp8Var.d(), AudioStats.AUDIO_AMPLITUDE_NONE), min.c(dp8Var.d(), AudioStats.AUDIO_AMPLITUDE_NONE), min.c(dp8Var.d(), AudioStats.AUDIO_AMPLITUDE_NONE));
    }
}
