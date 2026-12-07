package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjzg extends zzjzu {
    private final String zza;
    private final zzjyc zzb;
    private final boolean zzc;

    public zzjzg(String str, zzjyc zzjycVar, boolean z) {
        Objects.requireNonNull(str, "name == null");
        this.zza = str;
        this.zzb = zzjycVar;
        this.zzc = z;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjzu
    public final void zza(zzjzz zzjzzVar, Object obj) throws IOException {
        String string;
        if (obj == null || (string = obj.toString()) == null) {
            return;
        }
        zzjzzVar.zzf(this.zza, string, this.zzc);
    }
}
