package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzdji {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[zzddy.values().length];
        try {
            iArr[zzddy.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[zzddy.UNKNOWN_FAILURE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[zzddy.UNSUPPORTED_CARRIER_APP_VERSION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[zzddy.UNSUPPORTED_WEAR_COMPANION_APP_VERSION.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[zzddy.UNSUPPORTED_DEVICE_BUILD_VERSION.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[zzddy.TOO_MANY_DEVICES.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[zzddy.PHONE_ALREADY_PAIRED.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[zzddy.PHONE_SERVICE_NOT_ACTIVE.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[zzddy.UNSUPPORTED_PLAN.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        zza = iArr;
    }
}
