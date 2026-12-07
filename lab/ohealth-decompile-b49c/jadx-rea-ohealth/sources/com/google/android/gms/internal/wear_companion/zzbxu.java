package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzbxu {
    public static final /* synthetic */ int[] zza;
    public static final /* synthetic */ int[] zzb;
    public static final /* synthetic */ int[] zzc;
    public static final /* synthetic */ int[] zzd;
    public static final /* synthetic */ int[] zze;
    public static final /* synthetic */ int[] zzf;

    static {
        int[] iArr = new int[zzdo.values().length];
        try {
            iArr[zzdo.CHARGING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[zzdo.DISCHARGING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[zzdo.NOT_CHARGING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[zzdo.FULL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[zzdo.UNKNOWN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        zza = iArr;
        int[] iArr2 = new int[zzdm.values().length];
        try {
            iArr2[zzdm.PLUGGED_A_C.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[zzdm.PLUGGED_U_S_B.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[zzdm.PLUGGED_WIRELESS.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[zzdm.NOT_PLUGGED.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        zzb = iArr2;
        int[] iArr3 = new int[zzdn.values().length];
        try {
            iArr3[zzdn.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[zzdn.LIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[zzdn.TRADITIONAL_WATCH.ordinal()] = 3;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[zzdn.TIME_ONLY.ordinal()] = 4;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[zzdn.CUSTOM.ordinal()] = 5;
        } catch (NoSuchFieldError unused14) {
        }
        zzc = iArr3;
        int[] iArr4 = new int[zzdt.values().length];
        try {
            iArr4[zzdt.BATTERY_SAVER_MODE_NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr4[zzdt.BATTERY_SAVER_MODE_LIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr4[zzdt.BATTERY_SAVER_MODE_TRADITIONAL_WATCH.ordinal()] = 3;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr4[zzdt.BATTERY_SAVER_MODE_TIME_ONLY.ordinal()] = 4;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr4[zzdt.BATTERY_SAVER_MODE_CUSTOM.ordinal()] = 5;
        } catch (NoSuchFieldError unused19) {
        }
        zzd = iArr4;
        int[] iArr5 = new int[zzeh.values().length];
        try {
            iArr5[zzeh.CHARGING_STATUS_CHARGING.ordinal()] = 1;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr5[zzeh.CHARGING_STATUS_DISCHARGING.ordinal()] = 2;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr5[zzeh.CHARGING_STATUS_NOT_CHARGING.ordinal()] = 3;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr5[zzeh.CHARGING_STATUS_FULL.ordinal()] = 4;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr5[zzeh.UNRECOGNIZED.ordinal()] = 5;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr5[zzeh.CHARGING_STATUS_UNKNOWN.ordinal()] = 6;
        } catch (NoSuchFieldError unused25) {
        }
        zze = iArr5;
        int[] iArr6 = new int[zzej.values().length];
        try {
            iArr6[zzej.POWER_SOURCE_TYPE_AC.ordinal()] = 1;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr6[zzej.POWER_SOURCE_TYPE_USB.ordinal()] = 2;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            iArr6[zzej.POWER_SOURCE_TYPE_DOCK.ordinal()] = 3;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr6[zzej.POWER_SOURCE_TYPE_WIRELESS.ordinal()] = 4;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr6[zzej.POWER_SOURCE_TYPE_NONE.ordinal()] = 5;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr6[zzej.UNRECOGNIZED.ordinal()] = 6;
        } catch (NoSuchFieldError unused31) {
        }
        zzf = iArr6;
    }
}
