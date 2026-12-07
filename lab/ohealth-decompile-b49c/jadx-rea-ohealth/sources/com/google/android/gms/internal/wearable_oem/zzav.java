package com.google.android.gms.internal.wearable_oem;

/* loaded from: classes3.dex */
final class zzav extends zzap {
    private final zzax zza;

    public zzav(zzax zzaxVar, int i) {
        super(zzaxVar.size(), i);
        this.zza = zzaxVar;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzap
    public final Object zza(int i) {
        return this.zza.get(i);
    }
}
