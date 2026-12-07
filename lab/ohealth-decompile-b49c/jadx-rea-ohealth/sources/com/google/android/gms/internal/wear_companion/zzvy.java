package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzvy extends zzjji implements zzjlh {
    private zzvy() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzvz) this.zza).zza());
    }

    public final zzvy zzb(Iterable iterable) {
        zzM();
        ((zzvz) this.zza).zzc(iterable);
        return this;
    }

    public /* synthetic */ zzvy(byte[] bArr) {
        super(zzvz.zze);
    }
}
