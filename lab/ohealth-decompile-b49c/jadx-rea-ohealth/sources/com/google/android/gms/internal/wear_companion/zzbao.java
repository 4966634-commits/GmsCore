package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzbao extends zzjji implements zzjlh {
    private zzbao() {
        throw null;
    }

    public final Map zza() {
        return Collections.unmodifiableMap(((zzbaq) this.zza).zza());
    }

    public final zzbao zzb(Map map) {
        zzM();
        ((zzbaq) this.zza).zzd().putAll(map);
        return this;
    }

    public /* synthetic */ zzbao(byte[] bArr) {
        super(zzbaq.zze);
    }
}
