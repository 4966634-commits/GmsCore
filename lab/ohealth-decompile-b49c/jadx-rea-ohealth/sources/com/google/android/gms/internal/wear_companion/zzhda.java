package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.lockscreen.LockScreenConfigurationState;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzhda {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[LockScreenConfigurationState.values().length];
        try {
            iArr[LockScreenConfigurationState.CONFIGURING_NEW_LOCK_ON_WATCH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LockScreenConfigurationState.CONFIGURED_NEW_LOCK_ON_WATCH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[LockScreenConfigurationState.CANCELLED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[LockScreenConfigurationState.ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        zza = iArr;
    }
}
