package com.google.android.gms.internal.mlkit_vision_barcode;

import com.oplus.aiunit.vision.s3r;
import com.oplus.aiunit.vision.t5r;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class g extends t5r {
    public final /* synthetic */ zzbr j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(zzbr zzbrVar, Map map) {
        super(map);
        this.j = zzbrVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        s3r.a(iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.i.keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return this == obj || this.i.keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.i.keySet().hashCode();
    }

    @Override // com.oplus.aiunit.vision.t5r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new f(this, this.i.entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Collection collection = (Collection) this.i.remove(obj);
        if (collection == null) {
            return false;
        }
        int size = collection.size();
        collection.clear();
        this.j.zzb -= size;
        return size > 0;
    }
}
