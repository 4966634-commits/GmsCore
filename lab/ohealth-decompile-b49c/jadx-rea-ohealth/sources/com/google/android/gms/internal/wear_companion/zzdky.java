package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.carrier.Configuration;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzdky {
    public static final /* synthetic */ int[] zza;
    public static final /* synthetic */ int[] zzb;
    public static final /* synthetic */ int[] zzc;
    public static final /* synthetic */ int[] zzd;

    static {
        int[] iArr = new int[Configuration.AuthenticationMechanism.values().length];
        try {
            iArr[Configuration.AuthenticationMechanism.EAP_AKA.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Configuration.AuthenticationMechanism.OIDC.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        zza = iArr;
        int[] iArr2 = new int[com.google.android.libraries.wear.companion.esim.carrier.zzg.values().length];
        try {
            iArr2[com.google.android.libraries.wear.companion.esim.carrier.zzg.zzb.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[com.google.android.libraries.wear.companion.esim.carrier.zzg.zzc.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[com.google.android.libraries.wear.companion.esim.carrier.zzg.zzd.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[com.google.android.libraries.wear.companion.esim.carrier.zzg.zze.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        zzb = iArr2;
        int[] iArr3 = new int[zzfet.values().length];
        try {
            iArr3[zzfet.ACTIVATED.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[zzfet.ACTIVATING.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[zzfet.DEACTIVATED.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        zzc = iArr3;
        int[] iArr4 = new int[Configuration.CompanionService.values().length];
        try {
            iArr4[Configuration.CompanionService.SHARED_NUMBER.ordinal()] = 1;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr4[Configuration.CompanionService.DIFF_NUMBER.ordinal()] = 2;
        } catch (NoSuchFieldError unused11) {
        }
        zzd = iArr4;
    }
}
