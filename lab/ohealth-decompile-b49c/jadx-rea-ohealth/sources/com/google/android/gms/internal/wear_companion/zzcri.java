package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzcri implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzcri(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzcri zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzcri(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcrg zzb() {
        return new zzcrg(((zzjsv) this.zza).zzb(), ((zzbmr) this.zzb).zzb());
    }
}
