package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class t extends AbstractCollection {
    public final /* synthetic */ zzci i;

    public t(zzci zzciVar) {
        this.i = zzciVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.i.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        zzci zzciVar = this.i;
        Map mapZzl = zzciVar.zzl();
        return mapZzl != null ? mapZzl.values().iterator() : new o(zzciVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.i.size();
    }
}
