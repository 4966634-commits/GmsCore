package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzsg extends zzjji implements zzjlh {
    private zzsg() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzsh) this.zza).zza());
    }

    public final zzsg zzb(Iterable iterable) {
        zzM();
        ((zzsh) this.zza).zzc(iterable);
        return this;
    }

    public /* synthetic */ zzsg(byte[] bArr) {
        super(zzsh.zze);
    }
}
