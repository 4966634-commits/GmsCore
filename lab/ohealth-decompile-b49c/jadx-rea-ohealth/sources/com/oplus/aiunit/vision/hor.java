package com.oplus.aiunit.vision;

import com.google.android.gms.internal.fitness.zzhk;

/* loaded from: classes3.dex */
public abstract class hor {
    public int a;
    public int b;
    public boolean c;

    public hor() {
        this.a = 100;
        this.b = Integer.MAX_VALUE;
        this.c = false;
    }

    public static hor a(byte[] bArr, int i, int i2, boolean z) {
        sor sorVar = new sor(bArr, i2);
        try {
            sorVar.c(i2);
            return sorVar;
        } catch (zzhk e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract int b();

    public abstract int c(int i) throws zzhk;
}
