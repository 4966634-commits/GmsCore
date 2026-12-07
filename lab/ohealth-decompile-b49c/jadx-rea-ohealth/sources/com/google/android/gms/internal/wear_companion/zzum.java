package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzum extends zzjji implements zzjlh {
    private zzum() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzun) this.zza).zza());
    }

    public final zzum zzb(Iterable iterable) {
        zzM();
        ((zzun) this.zza).zzd(iterable);
        return this;
    }

    public /* synthetic */ zzum(byte[] bArr) {
        super(zzun.zze);
    }
}
