package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzvc extends zzjji implements zzjlh {
    private zzvc() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzvd) this.zza).zza());
    }

    public final zzvc zzb(Iterable iterable) {
        zzM();
        ((zzvd) this.zza).zzd(iterable);
        return this;
    }

    public /* synthetic */ zzvc(byte[] bArr) {
        super(zzvd.zze);
    }
}
