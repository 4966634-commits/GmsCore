package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingAvailability;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzfqe {
    public static final /* synthetic */ int[] zza;
    public static final /* synthetic */ int[] zzb;
    public static final /* synthetic */ int[] zzc;

    static {
        int[] iArr = new int[PhoneSwitchingAvailability.values().length];
        try {
            iArr[PhoneSwitchingAvailability.AVAILABLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PhoneSwitchingAvailability.NO_GOOGLE_ACCOUNT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        zza = iArr;
        int[] iArr2 = new int[zzahf.values().length];
        try {
            iArr2[zzahf.COMPLETE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[zzahf.PENDING.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[zzahf.LOW_BATTERY.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[zzahf.WATCH_LOCKED.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[zzahf.WATCH_FRP_LOCKED.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[zzahf.USER_DECLINED.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[zzahf.UNKNOWN.ordinal()] = 7;
        } catch (NoSuchFieldError unused9) {
        }
        zzb = iArr2;
        int[] iArr3 = new int[zzcyq.values().length];
        try {
            iArr3[zzcyq.zzb.ordinal()] = 1;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[zzcyq.zzd.ordinal()] = 2;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[zzcyq.zze.ordinal()] = 3;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[zzcyq.zzc.ordinal()] = 4;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[zzcyq.zza.ordinal()] = 5;
        } catch (NoSuchFieldError unused14) {
        }
        zzc = iArr3;
    }
}
