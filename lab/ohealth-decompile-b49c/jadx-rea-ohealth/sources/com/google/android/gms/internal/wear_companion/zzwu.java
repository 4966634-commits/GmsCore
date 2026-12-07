package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzwu implements zzjjy {
    PLAYBACK_TYPE_UNSPECIFIED(0),
    PLAYBACK_TYPE_LOCAL(1),
    PLAYBACK_TYPE_REMOTE(2);

    private static final zzjjz zzd = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzws
    };
    private final int zze;

    zzwu(int i) {
        this.zze = i;
    }

    public static zzwu zzb(int i) {
        if (i == 0) {
            return PLAYBACK_TYPE_UNSPECIFIED;
        }
        if (i == 1) {
            return PLAYBACK_TYPE_LOCAL;
        }
        if (i != 2) {
            return null;
        }
        return PLAYBACK_TYPE_REMOTE;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zze);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zze;
    }
}
