package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbth implements zzjsm {
    private final zzjss zza;

    private zzbth(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbth zza(zzjss zzjssVar) {
        return new zzbth(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzbtg(((com.google.android.libraries.wear.companion.init.internal.zzc) this.zza).zza());
    }
}
