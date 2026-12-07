package com.google.android.gms.internal.mlkit_vision_barcode;

import com.oplus.aiunit.vision.kqq;
import com.oplus.aiunit.vision.w0r;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class p extends AbstractSet {
    public final /* synthetic */ zzci i;

    public p(zzci zzciVar) {
        this.i = zzciVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.i.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map mapZzl = this.i.zzl();
        if (mapZzl != null) {
            return mapZzl.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            int iZzw = this.i.zzw(entry.getKey());
            if (iZzw != -1 && kqq.a(zzci.zzj(this.i, iZzw), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        zzci zzciVar = this.i;
        Map mapZzl = zzciVar.zzl();
        return mapZzl != null ? mapZzl.entrySet().iterator() : new n(zzciVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map mapZzl = this.i.zzl();
        if (mapZzl != null) {
            return mapZzl.entrySet().remove(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        zzci zzciVar = this.i;
        if (zzciVar.zzr()) {
            return false;
        }
        int iZzv = zzciVar.zzv();
        Object key = entry.getKey();
        Object value = entry.getValue();
        zzci zzciVar2 = this.i;
        int iB = w0r.b(key, value, iZzv, zzci.zzi(zzciVar2), zzciVar2.zzA(), zzciVar2.zzB(), zzciVar2.zzC());
        if (iB == -1) {
            return false;
        }
        this.i.zzq(iB, iZzv);
        zzci zzciVar3 = this.i;
        zzciVar3.zzg--;
        this.i.zzo();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.i.size();
    }
}
