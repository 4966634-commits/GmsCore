package com.google.android.gms.internal.wear_companion;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzirs extends AbstractSet {
    final /* synthetic */ zziru zza;

    public zzirs(zziru zziruVar) {
        Objects.requireNonNull(zziruVar);
        this.zza = zziruVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzirr(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.zzg();
    }
}
