package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzwr implements zzjjy {
    STATE_UNSPECIFIED(0),
    STATE_IDLE(1),
    STATE_BUFFERING(2),
    STATE_READY(3),
    STATE_ENDED(4);

    private static final zzjjz zzf = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzwp
    };
    private final int zzg;

    zzwr(int i) {
        this.zzg = i;
    }

    public static zzwr zzb(int i) {
        if (i == 0) {
            return STATE_UNSPECIFIED;
        }
        if (i == 1) {
            return STATE_IDLE;
        }
        if (i == 2) {
            return STATE_BUFFERING;
        }
        if (i == 3) {
            return STATE_READY;
        }
        if (i != 4) {
            return null;
        }
        return STATE_ENDED;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzg);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzg;
    }
}
