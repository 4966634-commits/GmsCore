package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzm implements zzjjy {
    APP_UNKNOWN(0),
    APP_HOME(1),
    APP_ANDROID_COMPANION(2),
    APP_IOS_COMPANION(3),
    APP_SAFETY(4),
    APP_ANDROID_SETUP_WIZARD(5),
    APP_PDMS(6),
    APP_MEDIA_SESSIONS(7);

    private static final zzjjz zzi = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzl
    };
    private final int zzj;

    zzm(int i) {
        this.zzj = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzj);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzj;
    }
}
