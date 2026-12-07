package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzchv extends zzjji implements zzjlh {
    private zzchv() {
        throw null;
    }

    public final zzchv zza(String str) {
        str.getClass();
        zzM();
        ((zzchx) this.zza).zzc().remove(str);
        return this;
    }

    public final Map zzb() {
        return Collections.unmodifiableMap(((zzchx) this.zza).zza());
    }

    public final zzchv zzc(String str, zzcht zzchtVar) {
        str.getClass();
        zzchtVar.getClass();
        zzM();
        ((zzchx) this.zza).zzc().put(str, zzchtVar);
        return this;
    }

    public /* synthetic */ zzchv(byte[] bArr) {
        super(zzchx.zze);
    }
}
