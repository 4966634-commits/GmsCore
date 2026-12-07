package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzhcf {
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
            iArr[zzalh.UNKNOWN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[zzalh.NOT_STARTED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[zzalh.STARTED.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        zza = iArr;
    }
}
