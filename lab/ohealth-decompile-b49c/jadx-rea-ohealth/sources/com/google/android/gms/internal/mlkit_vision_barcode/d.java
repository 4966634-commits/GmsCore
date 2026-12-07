package com.google.android.gms.internal.mlkit_vision_barcode;

import com.oplus.aiunit.vision.b6r;
import com.oplus.aiunit.vision.h6r;
import com.oplus.aiunit.vision.s3r;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public final class d extends b6r {
    public final transient Map k;
    public final /* synthetic */ zzbr l;

    public d(zzbr zzbrVar, Map map) {
        this.l = zzbrVar;
        this.k = map;
    }

    @Override // com.oplus.aiunit.vision.b6r
    public final Set a() {
        return new b(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Collection get(Object obj) {
        Collection collection = (Collection) h6r.a(this.k, obj);
        if (collection == null) {
            return null;
        }
        return this.l.zzd(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzbr zzbrVar = this.l;
        if (this.k == zzbrVar.zza) {
            zzbrVar.zzs();
        } else {
            s3r.a(new c(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return h6r.b(this.k, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.k.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.k.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.l.zzw();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.k.remove(obj);
        if (collection == null) {
            return null;
        }
        Collection collectionZza = this.l.zza();
        collectionZza.addAll(collection);
        this.l.zzb -= collection.size();
        collection.clear();
        return collectionZza;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.k.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.k.toString();
    }
}
