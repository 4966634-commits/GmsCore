package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class y3r extends d4r {
    public int i = 0;
    public final int j;
    public final /* synthetic */ zzdf k;

    public y3r(zzdf zzdfVar) {
        this.k = zzdfVar;
        this.j = zzdfVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i < this.j;
    }

    @Override // com.oplus.aiunit.vision.o5r
    public final byte zza() {
        int i = this.i;
        if (i >= this.j) {
            throw new NoSuchElementException();
        }
        this.i = i + 1;
        return this.k.zzb(i);
    }
}
