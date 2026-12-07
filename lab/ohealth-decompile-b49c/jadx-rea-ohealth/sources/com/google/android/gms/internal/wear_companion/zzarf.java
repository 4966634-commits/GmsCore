package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzarf extends zzjji implements zzjlh {
    private zzarf() {
        throw null;
    }

    public final zzarf zza(zzjml zzjmlVar) {
        zzM();
        ((zzarg) this.zza).zze(zzjmlVar);
        return this;
    }

    public final zzarf zzb(zzaty zzatyVar) {
        zzM();
        ((zzarg) this.zza).zzg(zzatyVar);
        return this;
    }

    public final List zzc() {
        return Collections.unmodifiableList(((zzarg) this.zza).zzb());
    }

    public final zzarf zzd(Iterable iterable) {
        zzM();
        ((zzarg) this.zza).zzh(iterable);
        return this;
    }

    public /* synthetic */ zzarf(byte[] bArr) {
        super(zzarg.zzh);
    }
}
