package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzcig extends zzjji implements zzjlh {
    private zzcig() {
        throw null;
    }

    public final Map zza() {
        return Collections.unmodifiableMap(((zzcii) this.zza).zza());
    }

    public final zzcig zzb(String str, zzcic zzcicVar) {
        str.getClass();
        zzcicVar.getClass();
        zzM();
        ((zzcii) this.zza).zzd().put(str, zzcicVar);
        return this;
    }

    public /* synthetic */ zzcig(byte[] bArr) {
        super(zzcii.zze);
    }
}
