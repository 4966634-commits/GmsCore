package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzakd implements zzjjy {
    STATE_UNKNOWN(0),
    READY(1),
    COMPLETE_PENDING(2),
    COMPLETE(3),
    UPDATING(4),
    OOBE_DONE(5),
    STATUS_READY_RESUMABLE_OOBE(10),
    STATUS_START_RESUMABLE_OOBE(11),
    STATUS_CRITICAL_PHASE_COMPLETE(12),
    STATUS_EXITING_TO_WATCHFACE(13),
    STATUS_WATCH_FAILURE(14),
    STATUS_PHONE_FAILURE(15);

    private static final zzjjz zzm = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzakb
    };
    private final int zzn;

    zzakd(int i) {
        this.zzn = i;
    }

    public static zzakd zzb(int i) {
        if (i == 0) {
            return STATE_UNKNOWN;
        }
        if (i == 1) {
            return READY;
        }
        if (i == 2) {
            return COMPLETE_PENDING;
        }
        if (i == 3) {
            return COMPLETE;
        }
        if (i == 4) {
            return UPDATING;
        }
        if (i == 5) {
            return OOBE_DONE;
        }
        switch (i) {
            case 10:
                return STATUS_READY_RESUMABLE_OOBE;
            case 11:
                return STATUS_START_RESUMABLE_OOBE;
            case 12:
                return STATUS_CRITICAL_PHASE_COMPLETE;
            case 13:
                return STATUS_EXITING_TO_WATCHFACE;
            case 14:
                return STATUS_WATCH_FAILURE;
            case 15:
                return STATUS_PHONE_FAILURE;
            default:
                return null;
        }
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzn);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzn;
    }
}
