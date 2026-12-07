package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjsn implements zzjsg, zzjsm {
    private static final zzjsn zza = new zzjsn(null);
    private final Object zzb;

    private zzjsn(Object obj) {
        this.zzb = obj;
    }

    public static zzjsm zza(Object obj) {
        zzjsr.zza(obj, "instance cannot be null");
        return new zzjsn(obj);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjsg, com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final Object zzb() {
        return this.zzb;
    }
}
