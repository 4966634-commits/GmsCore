package com.google.android.gms.internal.wear_companion;

import java.util.function.Function;

/* loaded from: classes3.dex */
final /* synthetic */ class zzjqc implements Function {
    static final /* synthetic */ zzjqc zza = new zzjqc();

    private /* synthetic */ zzjqc() {
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        zzjqz zzjqzVar = (zzjqz) obj;
        boolean z = zzjqzVar.zzb;
        int i = zzjqzVar.zzl;
        if (i == zzjre.zzb) {
            return Double.valueOf(2.5d);
        }
        if (i == zzjre.zzc) {
            return Double.valueOf(1.7d);
        }
        if (i == zzjre.zze) {
            return Double.valueOf(true != zzjrg.zzh(zzjqzVar.zzg.zze()) ? 1.75d : 2.7d);
        }
        return i == zzjre.zzd ? Double.valueOf(1.36d) : Double.valueOf(1.0d);
    }
}
