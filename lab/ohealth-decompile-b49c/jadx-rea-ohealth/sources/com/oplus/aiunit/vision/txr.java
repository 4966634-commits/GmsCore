package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzhx;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class txr extends byr {
    public int i = 0;
    public final int j;
    public final /* synthetic */ zzhx k;

    public txr(zzhx zzhxVar) {
        this.k = zzhxVar;
        this.j = zzhxVar.zzb();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i < this.j;
    }

    @Override // com.oplus.aiunit.vision.gyr
    public final byte zza() {
        int i = this.i;
        if (i >= this.j) {
            throw new NoSuchElementException();
        }
        this.i = i + 1;
        return this.k.zzb(i);
    }
}
