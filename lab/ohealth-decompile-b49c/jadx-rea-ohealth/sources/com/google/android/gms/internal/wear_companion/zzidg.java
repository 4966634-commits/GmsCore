package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzidg {
    public static final /* synthetic */ int[] zza;
    public static final /* synthetic */ int[] zzb;
    public static final /* synthetic */ int[] zzc;

    static {
        int[] iArr = new int[zzarb.values().length];
        try {
            iArr[zzarb.START_SESSION_FAILED_OTHER_SESSION_IN_PROGRESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[zzarb.START_SESSION_FAILED_INVALID_ARGUMENTS_PASSED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[zzarb.START_SESSION_FAILED_COULD_NOT_BIND_TO_WATCH_FACE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[zzarb.START_SESSION_FAILED_HEADLESS_WATCH_FACE_NOT_AVAILABLE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        zza = iArr;
        int[] iArr2 = new int[zzaqw.values().length];
        try {
            iArr2[zzaqw.END_STATUS_COMMITTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[zzaqw.END_STATUS_ABORTED_UNKNOWN_ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[zzaqw.END_STATUS_ABORTED_PREEMPTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[zzaqw.END_STATUS_ABORTED_MANUALLY.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        zzb = iArr2;
        int[] iArr3 = new int[zzard.values().length];
        try {
            iArr3[zzard.START_TRANSFERRED_SESSION_FAILED_COULD_NOT_BIND_TO_WATCH_FACE.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[zzard.START_TRANSFERRED_SESSION_FAILED_INVALID_ARGUMENTS_PASSED.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[zzard.START_TRANSFERRED_SESSION_FAILED_HEADLESS_WATCH_FACE_NOT_AVAILABLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        zzc = iArr3;
    }
}
