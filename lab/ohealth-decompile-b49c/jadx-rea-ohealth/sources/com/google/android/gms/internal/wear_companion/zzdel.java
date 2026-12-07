package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzdel {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[zzpe.values().length];
        try {
            iArr[zzpe.OK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[zzpe.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[zzpe.RESOLVABLE_ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[zzpe.PROFILE_ALREADY_INSTALLED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[zzpe.NO_DEFAULT_PROFILE_READY.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[zzpe.CONFIRMATION_CODE_NEEDED.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[zzpe.PREVIOUS_REQUEST_NOT_FINISHED.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        zza = iArr;
    }
}
