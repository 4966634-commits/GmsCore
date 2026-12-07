package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjmd implements Iterator {
    final /* synthetic */ zzjmi zza;
    private int zzb;
    private Iterator zzc;

    public /* synthetic */ zzjmd(zzjmi zzjmiVar, byte[] bArr) {
        Objects.requireNonNull(zzjmiVar);
        this.zza = zzjmiVar;
        this.zzb = zzjmiVar.zzj();
    }

    private final Iterator zza() {
        if (this.zzc == null) {
            this.zzc = this.zza.zzl().entrySet().iterator();
        }
        return this.zzc;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.zzb;
        return (i > 0 && i <= this.zza.zzj()) || zza().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        if (zza().hasNext()) {
            return (Map.Entry) zza().next();
        }
        zzjmi zzjmiVar = this.zza;
        int i = this.zzb - 1;
        this.zzb = i;
        return (zzjmf) zzjmiVar.zzi()[i];
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
