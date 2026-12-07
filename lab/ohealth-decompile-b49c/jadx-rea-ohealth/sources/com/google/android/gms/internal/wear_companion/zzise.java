package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzise implements zzisf {
    private final String zza;
    private final zziqz zzb;

    public zzise() {
        zzira zziraVar = zzira.NO_OP;
        this.zza = "";
        this.zzb = zziraVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzisf
    public final zzirb zza(String str) {
        return new zzisp(this.zza, str, true, this.zzb, true, true);
    }
}
