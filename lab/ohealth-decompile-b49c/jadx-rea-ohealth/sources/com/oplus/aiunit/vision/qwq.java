package com.oplus.aiunit.vision;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public abstract class qwq implements i6r {
    private transient Collection zza;
    private transient Set zzb;
    private transient Map zzc;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i6r) {
            return zzv().equals(((i6r) obj).zzv());
        }
        return false;
    }

    public final int hashCode() {
        return zzv().hashCode();
    }

    public final String toString() {
        return zzv().toString();
    }

    public abstract Collection zzi();

    public abstract Iterator zzl();

    public abstract Map zzo();

    public abstract Set zzp();

    @Override // com.oplus.aiunit.vision.i6r
    public boolean zzt(Object obj, Object obj2) {
        throw null;
    }

    public final Collection zzu() {
        Collection collection = this.zza;
        if (collection != null) {
            return collection;
        }
        Collection collectionZzi = zzi();
        this.zza = collectionZzi;
        return collectionZzi;
    }

    @Override // com.oplus.aiunit.vision.i6r
    public final Map zzv() {
        Map map = this.zzc;
        if (map != null) {
            return map;
        }
        Map mapZzo = zzo();
        this.zzc = mapZzo;
        return mapZzo;
    }

    @Override // com.oplus.aiunit.vision.i6r
    public final Set zzw() {
        Set set = this.zzb;
        if (set != null) {
            return set;
        }
        Set setZzp = zzp();
        this.zzb = setZzp;
        return setZzp;
    }

    @Override // com.oplus.aiunit.vision.i6r
    public final boolean zzx(Object obj, Object obj2) {
        Collection collection = ((com.google.android.gms.internal.mlkit_vision_barcode.d) zzv()).get(obj);
        return collection != null && collection.contains(obj2);
    }

    @Override // com.oplus.aiunit.vision.i6r
    public final boolean zzy(Object obj, Object obj2) {
        Collection collection = ((com.google.android.gms.internal.mlkit_vision_barcode.d) zzv()).get(obj);
        return collection != null && collection.remove(obj2);
    }
}
