package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzvf extends zzjji implements zzjlh {
    private zzvf() {
        throw null;
    }

    public final Map zza() {
        return Collections.unmodifiableMap(((zzvh) this.zza).zza());
    }

    public final zzvf zzb(String str, zzte zzteVar) {
        str.getClass();
        zzteVar.getClass();
        zzM();
        ((zzvh) this.zza).zzd().put(str, zzteVar);
        return this;
    }

    public /* synthetic */ zzvf(byte[] bArr) {
        super(zzvh.zze);
    }
}
