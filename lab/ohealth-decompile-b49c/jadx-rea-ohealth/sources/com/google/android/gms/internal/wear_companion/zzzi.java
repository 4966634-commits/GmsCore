package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzzi extends zzjji implements zzjlh {
    private zzzi() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzzj) this.zza).zza());
    }

    public final zzzi zzb(Iterable iterable) {
        zzM();
        ((zzzj) this.zza).zzd(iterable);
        return this;
    }

    public /* synthetic */ zzzi(byte[] bArr) {
        super(zzzj.zze);
    }
}
