package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzebl implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzebl(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzebl zza(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzebl(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzebk((zzedo) this.zza.zzb(), (zzbhg) this.zzb.zzb());
    }
}
