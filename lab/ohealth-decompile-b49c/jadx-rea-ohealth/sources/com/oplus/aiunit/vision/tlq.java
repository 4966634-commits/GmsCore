package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class tlq implements Iterator<ioq> {
    public int i = 0;
    public final /* synthetic */ tkq j;

    public tlq(tkq tkqVar) {
        this.j = tkqVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i < this.j.g();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ ioq next() {
        if (this.i < this.j.g()) {
            tkq tkqVar = this.j;
            int i = this.i;
            this.i = i + 1;
            return tkqVar.d(i);
        }
        throw new NoSuchElementException("Out of bounds index: " + this.i);
    }
}
