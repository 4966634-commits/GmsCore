package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzfi implements zzjjy {
    ACTION_UNKNOWN(0),
    ACTION_ANSWER(1),
    ACTION_DISCONNECT(2),
    ACTION_HOLD(3),
    ACTION_UNHOLD(4),
    ACTION_MUTE(5),
    ACTION_UNMUTE(6),
    ACTION_SILENCE(7),
    ACTION_ANSWER_FROM_WATCH(8),
    ACTION_ANSWER_FROM_PHONE(9),
    ACTION_ROUTE_AUDIO_TO_WATCH(10);

    private static final zzjjz zzl = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzfg
    };
    private final int zzm;

    zzfi(int i) {
        this.zzm = i;
    }

    public static zzfi zzb(int i) {
        switch (i) {
            case 0:
                return ACTION_UNKNOWN;
            case 1:
                return ACTION_ANSWER;
            case 2:
                return ACTION_DISCONNECT;
            case 3:
                return ACTION_HOLD;
            case 4:
                return ACTION_UNHOLD;
            case 5:
                return ACTION_MUTE;
            case 6:
                return ACTION_UNMUTE;
            case 7:
                return ACTION_SILENCE;
            case 8:
                return ACTION_ANSWER_FROM_WATCH;
            case 9:
                return ACTION_ANSWER_FROM_PHONE;
            case 10:
                return ACTION_ROUTE_AUDIO_TO_WATCH;
            default:
                return null;
        }
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzm);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzm;
    }
}
