package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzsq extends zzjji implements zzjlh {
    private zzsq() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzsr) this.zza).zza());
    }

    public final zzsq zzb(Iterable iterable) {
        zzM();
        ((zzsr) this.zza).zzc(iterable);
        return this;
    }

    public /* synthetic */ zzsq(byte[] bArr) {
        super(zzsr.zze);
    }
}
