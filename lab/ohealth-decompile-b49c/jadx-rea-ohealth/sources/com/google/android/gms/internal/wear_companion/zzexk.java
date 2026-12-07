package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzexk implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzexk(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzexk zza(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzexk(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzexi(((zzexp) this.zza).zzb(), (zzbjj) this.zzb.zzb());
    }
}
