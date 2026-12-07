package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzqa implements zzjjy {
    TETHER_FEATURE_UNKNOWN(0),
    TETHER_FEATURE_LICENSE_SYNC(1),
    TETHER_FEATURE_CALENDAR_SYNC(2),
    TETHER_FEATURE_CONTACTS_SYNC(3),
    TETHER_FEATURE_LANGUAGE_SYNC(4),
    TETHER_FEATURE_TIME_SYNC(5),
    TETHER_FEATURE_COMPANION_CALL_MODULE(6),
    TETHER_FEATURE_MEDIA_CONTROL(7),
    TETHER_FEATURE_NOTIFICATION_BRIDGING(8),
    TETHER_FEATURE_RE_AUTH(9),
    TETHER_FEATURE_RESTORE(10),
    TETHER_FEATURE_PHONE_SWITCHING(11),
    TETHER_FEATURE_FIND_MY_PHONE(12),
    TETHER_FEATURE_REMOTE_INTENTS(13),
    TETHER_FEATURE_OAUTH(14),
    TETHER_FEATURE_SYSTEM_SETTINGS_SYNC(15),
    DEVICE_POLICY_IS_SUPERVISED(16),
    UNRECOGNIZED(-1);

    private static final zzjjz zzs = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzpz
    };
    private final int zzt;

    zzqa(int i) {
        this.zzt = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzt);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.zzt;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
