package com.google.android.gms.internal.wearable_oem;

/* loaded from: classes3.dex */
final class zzcm implements zzdv {
    private static final zzcm zza = new zzcm();

    private zzcm() {
    }

    public static zzcm zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzdv
    public final boolean zzb(Class cls) {
        return zzcr.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzdv
    public final zzdu zzc(Class cls) {
        if (!zzcr.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (zzdu) zzcr.zzU(cls.asSubclass(zzcr.class)).zzG(3, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }
}
