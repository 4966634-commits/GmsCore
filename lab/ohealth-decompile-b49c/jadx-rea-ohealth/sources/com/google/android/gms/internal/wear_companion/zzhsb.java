package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;

/* loaded from: classes3.dex */
final /* synthetic */ class zzhsb {
    static final /* synthetic */ int[] zza;
    static final /* synthetic */ int[] zzb;

    static {
        int[] iArr = new int[zzakd.values().length];
        zzb = iArr;
        try {
            iArr[zzakd.STATE_UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            zzb[zzakd.READY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            zzb[zzakd.COMPLETE_PENDING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            zzb[zzakd.COMPLETE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            zzb[zzakd.UPDATING.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            zzb[zzakd.OOBE_DONE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            zzb[zzakd.STATUS_READY_RESUMABLE_OOBE.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            zzb[zzakd.STATUS_START_RESUMABLE_OOBE.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            zzb[zzakd.STATUS_CRITICAL_PHASE_COMPLETE.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            zzb[zzakd.STATUS_EXITING_TO_WATCHFACE.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            zzb[zzakd.STATUS_WATCH_FAILURE.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            zzb[zzakd.STATUS_PHONE_FAILURE.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        int[] iArr2 = new int[WatchSetupStatus.values().length];
        zza = iArr2;
        try {
            iArr2[WatchSetupStatus.STARTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            zza[WatchSetupStatus.FINISHED.ordinal()] = 2;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            zza[WatchSetupStatus.ABORTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused15) {
        }
    }
}
