package com.google.android.gms.internal.wear_companion;

import java.util.NoSuchElementException;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjlv extends zzjhp {
    final zzjlx zza;
    zzjhr zzb;
    final /* synthetic */ zzjly zzc;

    public zzjlv(zzjly zzjlyVar) {
        Objects.requireNonNull(zzjlyVar);
        this.zzc = zzjlyVar;
        this.zza = new zzjlx(zzjlyVar, null);
        this.zzb = zzb();
    }

    private final zzjhr zzb() {
        zzjlx zzjlxVar = this.zza;
        if (zzjlxVar.hasNext()) {
            return zzjlxVar.next().iterator();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb != null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhr
    public final byte zza() {
        zzjhr zzjhrVar = this.zzb;
        if (zzjhrVar == null) {
            throw new NoSuchElementException();
        }
        byte bZza = zzjhrVar.zza();
        if (!this.zzb.hasNext()) {
            this.zzb = zzb();
        }
        return bZza;
    }
}
