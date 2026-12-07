package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.ActivationServiceStatus;

/* loaded from: classes3.dex */
final /* synthetic */ class zzfip {
    static final /* synthetic */ int[] zza;
    static final /* synthetic */ int[] zzb;

    static {
        int[] iArr = new int[ActivationServiceStatus.values().length];
        zzb = iArr;
        try {
            iArr[ActivationServiceStatus.ACTIVATED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            zzb[ActivationServiceStatus.ACTIVATING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            zzb[ActivationServiceStatus.DEACTIVATED_NO_REUSE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            zzb[ActivationServiceStatus.DEACTIVATED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr2 = new int[zzfij.values().length];
        zza = iArr2;
        try {
            iArr2[zzfij.CHECK_ELIGIBILITY.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            zza[zzfij.ACQUIRE_CONFIGURATION.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            zza[zzfij.MANAGE_SUBSCRIPTION.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
