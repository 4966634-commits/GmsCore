package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzchl extends zzjji implements zzjlh {
    private zzchl() {
        throw null;
    }

    public final zzchl zza(String str) {
        str.getClass();
        zzM();
        ((zzchn) this.zza).zzd().remove(str);
        return this;
    }

    public final Map zzb() {
        return Collections.unmodifiableMap(((zzchn) this.zza).zza());
    }

    public final zzchl zzc(String str, zzchj zzchjVar) {
        str.getClass();
        zzchjVar.getClass();
        zzM();
        ((zzchn) this.zza).zzd().put(str, zzchjVar);
        return this;
    }

    public /* synthetic */ zzchl(byte[] bArr) {
        super(zzchn.zze);
    }
}
