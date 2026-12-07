package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjmg implements Iterator {
    final /* synthetic */ zzjmi zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    public /* synthetic */ zzjmg(zzjmi zzjmiVar, byte[] bArr) {
        Objects.requireNonNull(zzjmiVar);
        this.zza = zzjmiVar;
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
        zzjmi zzjmiVar = this.zza;
        if (i >= zzjmiVar.zzj()) {
            return !zzjmiVar.zzk().isEmpty() && zza().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.zzc = true;
        int i = this.zzb + 1;
        this.zzb = i;
        zzjmi zzjmiVar = this.zza;
        return i < zzjmiVar.zzj() ? (zzjmf) zzjmiVar.zzi()[i] : (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzc) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzc = false;
        zzjmi zzjmiVar = this.zza;
        zzjmiVar.zzh();
        int i = this.zzb;
        if (i >= zzjmiVar.zzj()) {
            zza().remove();
        } else {
            this.zzb = i - 1;
            zzjmiVar.zzg(i);
        }
    }
}
