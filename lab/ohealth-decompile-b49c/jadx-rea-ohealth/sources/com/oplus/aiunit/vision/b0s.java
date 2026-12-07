package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzjt;

/* loaded from: classes3.dex */
public final class b0s extends pzr {
    public final byte[] c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    @Override // com.oplus.aiunit.vision.pzr
    public final int d(int i) throws zzjt {
        if (i < 0) {
            throw zzjt.zzf();
        }
        int iE = i + e();
        if (iE < 0) {
            throw zzjt.zzg();
        }
        int i2 = this.h;
        if (iE > i2) {
            throw zzjt.zzh();
        }
        this.h = iE;
        f();
        return i2;
    }

    @Override // com.oplus.aiunit.vision.pzr
    public final int e() {
        return this.f - this.g;
    }

    public final void f() {
        int i = this.d + this.e;
        this.d = i;
        int i2 = i - this.g;
        int i3 = this.h;
        if (i2 <= i3) {
            this.e = 0;
            return;
        }
        int i4 = i2 - i3;
        this.e = i4;
        this.d = i - i4;
    }

    public b0s(byte[] bArr, int i, int i2, boolean z) {
        super();
        this.h = Integer.MAX_VALUE;
        this.c = bArr;
        this.d = i2 + i;
        this.f = i;
        this.g = i;
    }
}
