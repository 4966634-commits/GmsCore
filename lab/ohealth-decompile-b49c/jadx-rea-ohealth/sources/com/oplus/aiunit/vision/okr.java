package com.oplus.aiunit.vision;

import com.google.android.gms.internal.fitness.zzfx;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class okr extends ykr {
    public int i = 0;
    public final int j;
    public final /* synthetic */ zzfx k;

    public okr(zzfx zzfxVar) {
        this.k = zzfxVar;
        this.j = zzfxVar.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i < this.j;
    }

    @Override // com.oplus.aiunit.vision.wmr
    public final byte nextByte() {
        int i = this.i;
        if (i >= this.j) {
            throw new NoSuchElementException();
        }
        this.i = i + 1;
        return this.k.zzk(i);
    }
}
