package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzakr implements zzjjy {
    SETUP_CAPABILITY_UNKNOWN(0),
    RESTORE_SUPPORTED(1),
    GMS_CHECKIN(2),
    DAY0_OTA(3),
    FACTORY_RESET_PROTECTION(4),
    TETHER_CONFIG(5),
    SIGNALS_OOBE_DONE(6),
    TALKBACK_MISTRIGGER(7),
    PRELOADED_ASSISTANT(8),
    STANDALONE_CONNECTIVITY(9),
    RESTRICTED_CONNECTIVITY(10),
    ENABLE_BACKUP_IN_SETUP_SUPPORTED(11),
    RESUMABLE_OOBE(12),
    SKIPPABLE_CHARGER_FOR_RESTORE(13),
    BLOCKING_APP_UPDATES(14);

    private static final zzjjz zzp = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzakp
    };
    private final int zzq;

    zzakr(int i) {
        this.zzq = i;
    }

    public static zzakr zzb(int i) {
        switch (i) {
            case 0:
                return SETUP_CAPABILITY_UNKNOWN;
            case 1:
                return RESTORE_SUPPORTED;
            case 2:
                return GMS_CHECKIN;
            case 3:
                return DAY0_OTA;
            case 4:
                return FACTORY_RESET_PROTECTION;
            case 5:
                return TETHER_CONFIG;
            case 6:
                return SIGNALS_OOBE_DONE;
            case 7:
                return TALKBACK_MISTRIGGER;
            case 8:
                return PRELOADED_ASSISTANT;
            case 9:
                return STANDALONE_CONNECTIVITY;
            case 10:
                return RESTRICTED_CONNECTIVITY;
            case 11:
                return ENABLE_BACKUP_IN_SETUP_SUPPORTED;
            case 12:
                return RESUMABLE_OOBE;
            case 13:
                return SKIPPABLE_CHARGER_FOR_RESTORE;
            case 14:
                return BLOCKING_APP_UPDATES;
            default:
                return null;
        }
    }

    public static zzjka zzc() {
        return zzakq.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzq);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzq;
    }
}
