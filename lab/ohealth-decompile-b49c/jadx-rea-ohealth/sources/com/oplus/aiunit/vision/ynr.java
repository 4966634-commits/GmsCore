package com.oplus.aiunit.vision;

import com.google.android.gms.internal.wear_companion.zzfjs;
import java.util.Map;

/* loaded from: classes3.dex */
public final class ynr implements Map.Entry, Comparable {
    public final Comparable i;
    public Object j;
    public final /* synthetic */ fpr k;

    public ynr(fpr fprVar, Comparable comparable, Object obj) {
        this.k = fprVar;
        this.i = comparable;
        this.j = obj;
    }

    public static final boolean c(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public final Comparable a() {
        return this.i;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.i.compareTo(((ynr) obj).i);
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
        return c(this.i, entry.getKey()) && c(this.j, entry.getValue());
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
        this.k.o();
        Object obj2 = this.j;
        this.j = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.i) + zzfjs.zzaO + String.valueOf(this.j);
    }
}
