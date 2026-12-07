package com.google.android.gms.internal.wear_companion;

import java.util.function.Function;

/* loaded from: classes3.dex */
final /* synthetic */ class zzjqf implements Function {
    static final /* synthetic */ zzjqf zza = new zzjqf();

    private /* synthetic */ zzjqf() {
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        zzjqz zzjqzVar = (zzjqz) obj;
        if (zzjqzVar.zzm == zzjqy.zza) {
            int i = zzjqzVar.zzl;
            if (i == zzjre.zzb) {
                return Double.valueOf(1.9d);
            }
            if (i == zzjre.zzc) {
                return Double.valueOf(1.5d);
            }
            if (i == zzjre.zze) {
                return Double.valueOf(true != zzjrg.zzh(zzjqzVar.zzg.zze()) ? 1.45d : 1.95d);
            }
            if (i == zzjre.zzd) {
                return Double.valueOf(1.22d);
            }
        }
        return Double.valueOf(1.0d);
    }
}
