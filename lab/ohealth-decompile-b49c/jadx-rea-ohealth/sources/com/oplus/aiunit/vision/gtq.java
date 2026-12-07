package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzba;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class gtq implements Iterator<String> {
    public Iterator<String> i;
    public final /* synthetic */ zzba j;

    public gtq(zzba zzbaVar) {
        this.j = zzbaVar;
        this.i = zzbaVar.zza.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.i.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
