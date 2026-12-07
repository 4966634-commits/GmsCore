package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjbl extends zzjbm {
    final /* synthetic */ zzjbm zza;

    public /* synthetic */ zzjbl(zzjbm zzjbmVar, byte[] bArr) {
        Objects.requireNonNull(zzjbmVar);
        this.zza = zzjbmVar;
    }

    public final String toString() {
        String string = this.zza.toString();
        StringBuilder sb = new StringBuilder(string.length() + 21);
        sb.append("NullSafeTypeAdapter[");
        sb.append(string);
        sb.append("]");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final Object zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() != zzjgx.zzi) {
            return this.zza.zza(zzjgwVar);
        }
        zzjgwVar.zzl();
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        if (obj == null) {
            zzjgyVar.zzs();
        } else {
            this.zza.zzb(zzjgyVar, obj);
        }
    }
}
