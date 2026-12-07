package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zes implements Iterator {
    public int i;
    public Iterator j;
    public final /* synthetic */ res k;

    public final Iterator a() {
        if (this.j == null) {
            this.j = this.k.n.entrySet().iterator();
        }
        return this.j;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.i;
        return (i > 0 && i <= this.k.j.size()) || a().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        if (a().hasNext()) {
            return (Map.Entry) a().next();
        }
        List list = this.k.j;
        int i = this.i - 1;
        this.i = i;
        return (Map.Entry) list.get(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public zes(res resVar) {
        this.k = resVar;
        this.i = resVar.j.size();
    }
}
