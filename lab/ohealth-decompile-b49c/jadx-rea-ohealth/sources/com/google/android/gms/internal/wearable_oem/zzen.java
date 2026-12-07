package com.google.android.gms.internal.wearable_oem;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzen implements Iterator {
    final /* synthetic */ zzep zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    public /* synthetic */ zzen(zzep zzepVar, byte[] bArr) {
        Objects.requireNonNull(zzepVar);
        this.zza = zzepVar;
        this.zzb = -1;
    }

    private final Iterator zza() {
        if (this.zzd == null) {
            this.zzd = this.zza.zzk().entrySet().iterator();
        }
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.zzb + 1;
        zzep zzepVar = this.zza;
        if (i >= zzepVar.zzj()) {
            return !zzepVar.zzk().isEmpty() && zza().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int i = this.zzb + 1;
        this.zzb = i;
        zzep zzepVar = this.zza;
        return i < zzepVar.zzj() ? (zzem) zzepVar.zzi()[i] : (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzc) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzc = false;
        zzep zzepVar = this.zza;
        zzepVar.zzh();
        int i = this.zzb;
        if (i >= zzepVar.zzj()) {
            zza().remove();
        } else {
            this.zzb = i - 1;
            zzepVar.zzg(i);
        }
    }
}
