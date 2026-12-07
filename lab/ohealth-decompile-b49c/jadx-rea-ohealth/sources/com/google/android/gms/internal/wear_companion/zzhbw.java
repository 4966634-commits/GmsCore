package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzhbw {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[zzalh.values().length];
        try {
            iArr[zzalh.FINISHED_SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[zzalh.STARTED_NON_BLOCKING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[zzalh.FINISHED_FAILURE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[zzalh.STARTED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        zza = iArr;
    }
}
