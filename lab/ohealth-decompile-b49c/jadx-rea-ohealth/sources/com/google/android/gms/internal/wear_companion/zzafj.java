package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzafj extends zzjji implements zzjlh {
    private zzafj() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzafk) this.zza).zza());
    }

    public final zzafj zzb(Iterable iterable) {
        zzM();
        ((zzafk) this.zza).zzc(iterable);
        return this;
    }

    public /* synthetic */ zzafj(byte[] bArr) {
        super(zzafk.zzf);
    }
}
