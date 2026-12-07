package com.google.android.gms.internal.wear_companion;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjcw extends AbstractSet {
    final /* synthetic */ zzjdb zza;

    public zzjcw(zzjdb zzjdbVar) {
        Objects.requireNonNull(zzjdbVar);
        this.zza = zzjdbVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.zza.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj instanceof Map.Entry) && this.zza.zzc((Map.Entry) obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzjcv(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        zzjdb zzjdbVar;
        zzjda zzjdaVarZzc;
        if (!(obj instanceof Map.Entry) || (zzjdaVarZzc = (zzjdbVar = this.zza).zzc((Map.Entry) obj)) == null) {
            return false;
        }
        zzjdbVar.zzd(zzjdaVarZzc, true);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.zzb;
    }
}
