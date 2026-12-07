package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzggk {
    public static final /* synthetic */ int[] zza;
    public static final /* synthetic */ int[] zzb;
    public static final /* synthetic */ int[] zzc;
    public static final /* synthetic */ int[] zzd;

    static {
        int[] iArr = new int[zzagp.values().length];
        try {
            iArr[zzagp.GET_CONNECTION_INFO.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[zzagp.HEARTBEAT_REQUEST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        zza = iArr;
        int[] iArr2 = new int[zzahp.values().length];
        try {
            iArr2[zzahp.HEARTBEAT_RESPONSE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        zzb = iArr2;
        int[] iArr3 = new int[zzajv.values().length];
        try {
            iArr3[zzajv.STATUS.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr3[zzajv.COMMAND.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr3[zzajv.SYSTEM_INFO.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[zzajv.EVENT.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        zzc = iArr3;
        int[] iArr4 = new int[zzakd.values().length];
        try {
            iArr4[zzakd.READY.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr4[zzakd.COMPLETE.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr4[zzakd.OOBE_DONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr4[zzakd.STATUS_READY_RESUMABLE_OOBE.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr4[zzakd.STATUS_CRITICAL_PHASE_COMPLETE.ordinal()] = 5;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr4[zzakd.STATUS_EXITING_TO_WATCHFACE.ordinal()] = 6;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr4[zzakd.STATUS_WATCH_FAILURE.ordinal()] = 7;
        } catch (NoSuchFieldError unused14) {
        }
        zzd = iArr4;
    }
}
