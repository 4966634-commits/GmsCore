package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzud extends zzjji implements zzjlh {
    private zzud() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzue) this.zza).zza());
    }

    public final zzud zzb(Iterable iterable) {
        zzM();
        ((zzue) this.zza).zzd(iterable);
        return this;
    }

    public /* synthetic */ zzud(byte[] bArr) {
        super(zzue.zze);
    }
}
