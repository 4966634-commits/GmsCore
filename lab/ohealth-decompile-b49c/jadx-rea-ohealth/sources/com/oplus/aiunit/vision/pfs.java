package com.oplus.aiunit.vision;

import com.google.android.gms.internal.wear_companion.zzfjs;
import java.util.Map;

/* loaded from: classes3.dex */
public final class pfs implements Comparable, Map.Entry {
    public final Comparable i;
    public Object j;
    public final /* synthetic */ res k;

    public pfs(res resVar, Map.Entry entry) {
        this(resVar, (Comparable) entry.getKey(), entry.getValue());
    }

    public static boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return ((Comparable) getKey()).compareTo((Comparable) ((pfs) obj).getKey());
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return a(this.i, entry.getKey()) && a(this.j, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.i;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.j;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.i;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.j;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.k.q();
        Object obj2 = this.j;
        this.j = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.i) + zzfjs.zzaO + String.valueOf(this.j);
    }

    public pfs(res resVar, Comparable comparable, Object obj) {
        this.k = resVar;
        this.i = comparable;
        this.j = obj;
    }
}
