package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.d4r;
import com.oplus.aiunit.vision.o5r;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class u extends d4r {
    public final w i;
    public o5r j = a();
    public final /* synthetic */ zzgd k;

    public u(zzgd zzgdVar) {
        this.k = zzgdVar;
        this.i = new w(zzgdVar, null);
    }

    public final o5r a() {
        w wVar = this.i;
        if (wVar.hasNext()) {
            return wVar.next().iterator();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.j != null;
    }

    @Override // com.oplus.aiunit.vision.o5r
    public final byte zza() {
        o5r o5rVar = this.j;
        if (o5rVar == null) {
            throw new NoSuchElementException();
        }
        byte bZza = o5rVar.zza();
        if (!this.j.hasNext()) {
            this.j = a();
        }
        return bZza;
    }
}
