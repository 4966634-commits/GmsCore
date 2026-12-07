package com.oplus.aiunit.vision;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* loaded from: classes3.dex */
public abstract class b6r extends AbstractMap {
    public transient Set i;
    public transient Collection j;

    public abstract Set a();

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.i;
        if (set != null) {
            return set;
        }
        Set setA = a();
        this.i = setA;
        return setA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.j;
        if (collection != null) {
            return collection;
        }
        a6r a6rVar = new a6r(this);
        this.j = a6rVar;
        return a6rVar;
    }
}
