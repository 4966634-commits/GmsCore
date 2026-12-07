package com.google.android.libraries.wear.companion.process;

import androidx.exifinterface.media.ExifInterface;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzb {
    public static final String zza(SdkProcess sdkProcess) {
        Intrinsics.checkNotNullParameter(sdkProcess, "<this>");
        int i = zza.zza[sdkProcess.ordinal()];
        if (i == 1) {
            return ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;
        }
        if (i == 2) {
            return "P";
        }
        throw new NoWhenBranchMatchedException();
    }
}
