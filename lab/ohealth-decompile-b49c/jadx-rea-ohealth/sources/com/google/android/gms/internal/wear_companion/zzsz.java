package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzsz extends zzjji implements zzjlh {
    private zzsz() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzta) this.zza).zza());
    }

    public final zzsz zzb(Iterable iterable) {
        zzM();
        ((zzta) this.zza).zzd(iterable);
        return this;
    }

    public /* synthetic */ zzsz(byte[] bArr) {
        super(zzta.zze);
    }
}
