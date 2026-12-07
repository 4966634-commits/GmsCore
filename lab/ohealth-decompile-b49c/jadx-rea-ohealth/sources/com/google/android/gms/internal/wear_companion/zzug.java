package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzug extends zzjji implements zzjlh {
    private zzug() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzuh) this.zza).zza());
    }

    public final zzug zzb(Iterable iterable) {
        zzM();
        ((zzuh) this.zza).zzd(iterable);
        return this;
    }

    public /* synthetic */ zzug(byte[] bArr) {
        super(zzuh.zze);
    }
}
