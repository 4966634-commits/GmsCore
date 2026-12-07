package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zztj extends zzjji implements zzjlh {
    private zztj() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zztk) this.zza).zza());
    }

    public final zztj zzb(Iterable iterable) {
        zzM();
        ((zztk) this.zza).zzc(iterable);
        return this;
    }

    public /* synthetic */ zztj(byte[] bArr) {
        super(zztk.zze);
    }
}
