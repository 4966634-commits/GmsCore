package com.google.android.gms.internal.smartdevice;

/* loaded from: classes3.dex */
final class zzcj implements zzdp {
    private static final zzcj zza = new zzcj();

    private zzcj() {
    }

    public static zzcj zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzdp
    public final zzdo zzb(Class cls) {
        if (!zzcp.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (zzdo) zzcp.zzj(cls.asSubclass(zzcp.class)).dynamicMethod(zzco.BUILD_MESSAGE_INFO, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }

    @Override // com.google.android.gms.internal.smartdevice.zzdp
    public final boolean zzc(Class cls) {
        return zzcp.class.isAssignableFrom(cls);
    }
}
