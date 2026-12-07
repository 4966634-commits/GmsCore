package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzyr extends zzjji implements zzjlh {
    private zzyr() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzys) this.zza).zza());
    }

    public final zzyr zzb(Iterable iterable) {
        zzM();
        ((zzys) this.zza).zzc(iterable);
        return this;
    }

    public /* synthetic */ zzyr(byte[] bArr) {
        super(zzys.zze);
    }
}
