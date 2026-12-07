package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class npq implements Iterator<ioq> {
    public int i = 0;
    public final /* synthetic */ woq j;

    public npq(woq woqVar) {
        this.j = woqVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i < this.j.i.length();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ ioq next() {
        if (this.i >= this.j.i.length()) {
            throw new NoSuchElementException();
        }
        String str = this.j.i;
        int i = this.i;
        this.i = i + 1;
        return new woq(String.valueOf(str.charAt(i)));
    }
}
