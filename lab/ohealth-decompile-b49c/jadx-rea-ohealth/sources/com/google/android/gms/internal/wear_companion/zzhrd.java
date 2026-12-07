package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.steps.watchorientation.WatchOrientationSetupStep;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzhrd {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[WatchOrientationSetupStep.Side.values().length];
        try {
            iArr[WatchOrientationSetupStep.Side.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WatchOrientationSetupStep.Side.RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        zza = iArr;
    }
}
