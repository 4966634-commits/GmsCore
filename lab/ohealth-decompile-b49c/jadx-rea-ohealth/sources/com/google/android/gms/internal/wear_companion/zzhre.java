package com.google.android.gms.internal.wear_companion;

import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.wear.companion.setup.steps.watchorientation.WatchOrientationSetupStep;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhre {
    private zzhre() {
        throw null;
    }

    @VisibleForTesting
    public final zzajj zza(WatchOrientationSetupStep.Side side) {
        Intrinsics.checkNotNullParameter(side, "<this>");
        int i = zzhrd.zza[side.ordinal()];
        if (i == 1) {
            return zzajj.SIDE_LEFT;
        }
        if (i == 2) {
            return zzajj.SIDE_RIGHT;
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ zzhre(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
