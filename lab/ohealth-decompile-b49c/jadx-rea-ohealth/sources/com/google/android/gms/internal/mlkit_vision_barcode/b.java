package com.google.android.gms.internal.mlkit_vision_barcode;

import com.oplus.aiunit.vision.r5r;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes3.dex */
public final class b extends r5r {
    public final /* synthetic */ d i;

    public b(d dVar) {
        this.i = dVar;
    }

    @Override // com.oplus.aiunit.vision.r5r
    public final Map a() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.r5r, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Set setEntrySet = this.i.k.entrySet();
        setEntrySet.getClass();
        try {
            return setEntrySet.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new c(this.i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        d dVar = this.i;
        zzbr.zzr(dVar.l, entry.getKey());
        return true;
    }
}
