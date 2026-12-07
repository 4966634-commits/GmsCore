package com.google.android.gms.internal.mlkit_vision_barcode;

import com.oplus.aiunit.vision.wqq;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
enum zzcw implements Iterator {
    INSTANCE;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        wqq.e(false, "no calls to next() since the last call to remove()");
    }
}
