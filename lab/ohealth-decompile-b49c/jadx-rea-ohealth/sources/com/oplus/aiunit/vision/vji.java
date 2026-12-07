package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;

@Deprecated
/* loaded from: classes9.dex */
public abstract class vji<Z> extends ff1<Z> {
    public final int j;
    public final int k;

    public vji() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.oplus.aiunit.vision.ikm
    public void d(@NonNull bqi bqiVar) {
    }

    @Override // com.oplus.aiunit.vision.ikm
    public final void i(@NonNull bqi bqiVar) {
        if (e9o.v(this.j, this.k)) {
            bqiVar.d(this.j, this.k);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.j + " and height: " + this.k + ", either provide dimensions in the constructor or call override()");
    }

    public vji(int i, int i2) {
        this.j = i;
        this.k = i2;
    }
}
