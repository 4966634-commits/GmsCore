package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjjh implements zzjle {
    private static final zzjjh zza = new zzjjh();

    private zzjjh() {
    }

    public static zzjjh zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjle
    public final boolean zzb(Class cls) {
        return zzjjo.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjle
    public final zzjld zzc(Class cls) {
        if (!zzjjo.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (zzjld) zzjjo.zzav(cls.asSubclass(zzjjo.class)).zzaP(zzjjn.zzc, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }
}
