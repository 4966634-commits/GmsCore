package com.google.android.gms.internal.smartdevice;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
final class zzcz implements Iterator {
    private final Iterator zza;

    public zzcz(Iterator it) {
        this.zza = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.zza.next();
        return entry.getValue() instanceof zzdb ? new zzcy(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zza.remove();
    }
}
