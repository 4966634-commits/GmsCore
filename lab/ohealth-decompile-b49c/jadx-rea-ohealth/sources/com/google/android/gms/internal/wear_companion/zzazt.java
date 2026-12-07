package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzazt extends zzjji implements zzjlh {
    private zzazt() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzazu) this.zza).zzb());
    }

    public final zzazt zzb(Iterable iterable) {
        zzM();
        ((zzazu) this.zza).zze(iterable);
        return this;
    }

    public final zzazt zzc() {
        zzM();
        ((zzazu) this.zza).zzg();
        return this;
    }

    public final zzjhx zzd() {
        return ((zzazu) this.zza).zzc();
    }

    public final zzazt zze(zzjhx zzjhxVar) {
        zzM();
        ((zzazu) this.zza).zzh(zzjhxVar);
        return this;
    }

    public /* synthetic */ zzazt(byte[] bArr) {
        super(zzazu.zzh);
    }
}
