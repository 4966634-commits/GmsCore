package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzdta {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[com.google.android.clockwork.api.common.settings.zzn.values().length];
        try {
            iArr[com.google.android.clockwork.api.common.settings.zzn.SUCCESS_CONFIGURATION_SCREEN_DISPLAYED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[com.google.android.clockwork.api.common.settings.zzn.SUCCESS_VERIFICATION_SCREEN_DISPLAYED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[com.google.android.clockwork.api.common.settings.zzn.UNKNOWN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[com.google.android.clockwork.api.common.settings.zzn.ERROR_LOCK_SCREEN_CONFIGURATION_NOT_SUPPORTED_FOR_TYPE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        zza = iArr;
    }
}
