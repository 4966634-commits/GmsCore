package com.oplus.aiunit.vision;

import com.google.android.gms.internal.fitness.zzhk;

/* loaded from: classes3.dex */
public final class sor extends hor {
    public final byte[] d;
    public final boolean e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;

    public sor(byte[] bArr, int i, int i2, boolean z) {
        super();
        this.j = Integer.MAX_VALUE;
        this.d = bArr;
        this.f = i2 + i;
        this.h = i;
        this.i = i;
        this.e = z;
    }

    @Override // com.oplus.aiunit.vision.hor
    public final int b() {
        return this.h - this.i;
    }

    @Override // com.oplus.aiunit.vision.hor
    public final int c(int i) throws zzhk {
        if (i < 0) {
            throw new zzhk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int iB = i + b();
        int i2 = this.j;
        if (iB > i2) {
            throw new zzhk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.j = iB;
        int i3 = this.f + this.g;
        this.f = i3;
        int i4 = i3 - this.i;
        if (i4 <= iB) {
            this.g = 0;
            return i2;
        }
        int i5 = i4 - iB;
        this.g = i5;
        this.f = i3 - i5;
        return i2;
    }
}
