package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzddk implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;
    private final zzjss zze;

    private zzddk(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
        this.zze = zzjssVar5;
    }

    public static zzddk zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5) {
        return new zzddk(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzddj(((zzcyn) this.zza).zzb(), (com.google.android.libraries.wear.companion.esim.carrier.zzf) this.zzb.zzb(), (zzdmf) this.zzc.zzb(), zzbmq.zzc(), new zzdql());
    }
}
