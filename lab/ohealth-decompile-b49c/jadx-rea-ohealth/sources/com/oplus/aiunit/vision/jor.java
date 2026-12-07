package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class jor implements Iterator {
    public int i = -1;
    public boolean j;
    public Iterator k;
    public final /* synthetic */ fpr l;

    public /* synthetic */ jor(fpr fprVar, eor eorVar) {
        this.l = fprVar;
    }

    public final Iterator a() {
        if (this.k == null) {
            this.k = this.l.k.entrySet().iterator();
        }
        return this.k;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.i + 1;
        fpr fprVar = this.l;
        if (i >= fprVar.j) {
            return !fprVar.k.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.j = true;
        int i = this.i + 1;
        this.i = i;
        fpr fprVar = this.l;
        return i < fprVar.j ? (ynr) fprVar.i[i] : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.j) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.j = false;
        this.l.o();
        int i = this.i;
        fpr fprVar = this.l;
        if (i >= fprVar.j) {
            a().remove();
        } else {
            this.i = i - 1;
            fprVar.m(i);
        }
    }
}
