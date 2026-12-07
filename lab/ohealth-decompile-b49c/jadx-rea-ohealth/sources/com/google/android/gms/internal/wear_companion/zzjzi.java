package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjzi extends zzjzu {
    private final String zza;
    private final zzjyc zzb;

    public zzjzi(String str, zzjyc zzjycVar) {
        Objects.requireNonNull(str, "name == null");
        this.zza = str;
        this.zzb = zzjycVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjzu
    public final void zza(zzjzz zzjzzVar, Object obj) throws IOException {
        String string;
        if (obj == null || (string = obj.toString()) == null) {
            return;
        }
        zzjzzVar.zzb(this.zza, string);
    }
}
