package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzafu extends zzjji implements zzjlh {
    private zzafu() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzafv) this.zza).zza());
    }

    public final zzafu zzb(Iterable iterable) {
        zzM();
        ((zzafv) this.zza).zzc(iterable);
        return this;
    }

    public /* synthetic */ zzafu(byte[] bArr) {
        super(zzafv.zze);
    }
}
