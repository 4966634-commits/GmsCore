package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class lfs implements Iterator {
    public int i;
    public boolean j;
    public Iterator k;
    public final /* synthetic */ res l;

    public final Iterator a() {
        if (this.k == null) {
            this.k = this.l.k.entrySet().iterator();
        }
        return this.k;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i + 1 < this.l.j.size() || (!this.l.k.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.j = true;
        int i = this.i + 1;
        this.i = i;
        return i < this.l.j.size() ? (Map.Entry) this.l.j.get(this.i) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.j) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.j = false;
        this.l.q();
        if (this.i >= this.l.j.size()) {
            a().remove();
            return;
        }
        res resVar = this.l;
        int i = this.i;
        this.i = i - 1;
        resVar.k(i);
    }

    public lfs(res resVar) {
        this.l = resVar;
        this.i = -1;
    }
}
