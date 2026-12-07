package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbxp implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzbxp(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzbxp zza(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzbxp(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzbxo((zzbhg) this.zza.zzb(), (zzbla) this.zzb.zzb());
    }
}
