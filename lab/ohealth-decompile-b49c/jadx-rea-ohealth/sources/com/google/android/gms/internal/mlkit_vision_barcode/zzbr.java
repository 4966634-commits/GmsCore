package com.google.android.gms.internal.mlkit_vision_barcode;

import com.oplus.aiunit.vision.iwq;
import com.oplus.aiunit.vision.qwq;
import com.oplus.aiunit.vision.wqq;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class zzbr extends qwq implements Serializable {
    private final transient Map zza;
    private transient int zzb;

    public zzbr(Map map) {
        wqq.c(map.isEmpty());
        this.zza = map;
    }

    public static /* bridge */ /* synthetic */ void zzr(zzbr zzbrVar, Object obj) {
        Object objRemove;
        try {
            objRemove = zzbrVar.zza.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            zzbrVar.zzb -= size;
        }
    }

    public abstract Collection zza();

    public Collection zzb() {
        throw null;
    }

    public Collection zzc(Collection collection) {
        throw null;
    }

    public Collection zzd(Object obj, Collection collection) {
        throw null;
    }

    @Override // com.oplus.aiunit.vision.i6r
    public final int zzh() {
        return this.zzb;
    }

    @Override // com.oplus.aiunit.vision.qwq
    public final Collection zzi() {
        return new iwq(this);
    }

    public final Collection zzj(Object obj) {
        Collection collectionZza = (Collection) this.zza.get(obj);
        if (collectionZza == null) {
            collectionZza = zza();
        }
        return zzd(obj, collectionZza);
    }

    public final Collection zzk(Object obj) {
        Collection collection = (Collection) this.zza.remove(obj);
        if (collection == null) {
            return zzb();
        }
        Collection collectionZza = zza();
        collectionZza.addAll(collection);
        this.zzb -= collection.size();
        collection.clear();
        return zzc(collectionZza);
    }

    @Override // com.oplus.aiunit.vision.qwq
    public final Iterator zzl() {
        return new a(this);
    }

    public final List zzm(Object obj, List list, j jVar) {
        return list instanceof RandomAccess ? new h(this, obj, list, jVar) : new l(this, obj, list, jVar);
    }

    @Override // com.oplus.aiunit.vision.qwq
    public final Map zzo() {
        return new d(this, this.zza);
    }

    @Override // com.oplus.aiunit.vision.qwq
    public final Set zzp() {
        return new g(this, this.zza);
    }

    @Override // com.oplus.aiunit.vision.i6r
    public final void zzs() {
        Iterator it = this.zza.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.zza.clear();
        this.zzb = 0;
    }

    @Override // com.oplus.aiunit.vision.qwq, com.oplus.aiunit.vision.i6r
    public final boolean zzt(Object obj, Object obj2) {
        Collection collection = (Collection) this.zza.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.zzb++;
            return true;
        }
        Collection collectionZza = zza();
        if (!collectionZza.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.zzb++;
        this.zza.put(obj, collectionZza);
        return true;
    }
}
