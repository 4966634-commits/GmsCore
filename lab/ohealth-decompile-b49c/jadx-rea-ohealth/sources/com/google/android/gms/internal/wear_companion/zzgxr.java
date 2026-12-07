package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.ExitSetupStep;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzgxr {
    public static final /* synthetic */ int[] zza;
    public static final /* synthetic */ int[] zzb;

    static {
        int[] iArr = new int[zzcyq.values().length];
        try {
            iArr[zzcyq.zzb.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[zzcyq.zzd.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[zzcyq.zze.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[zzcyq.zzc.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[zzcyq.zza.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        zza = iArr;
        int[] iArr2 = new int[ExitSetupStep.Error.values().length];
        try {
            iArr2[ExitSetupStep.Error.FAILED_TO_DETACH.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[ExitSetupStep.Error.UNKNOWN.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[ExitSetupStep.Error.TIMEOUT.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[ExitSetupStep.Error.TARGET_NODE_NOT_CONNECTED.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[ExitSetupStep.Error.DATASYNC_INVALID_TARGET_NODE.ordinal()] = 5;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[ExitSetupStep.Error.DATASYNC_CANCELLED.ordinal()] = 6;
        } catch (NoSuchFieldError unused11) {
        }
        zzb = iArr2;
    }
}
