package com.oplus.aiunit.vision;

import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes12.dex */
public final class eo1 extends InputStream implements yla, AutoCloseable {
    public byte[][] i;
    public byte[] j;
    public int k;
    public int l;
    public int m;
    public boolean n;

    public eo1(byte[] bArr) {
        this.i = null;
        this.j = bArr.length > 0 ? bArr : null;
        this.m = bArr.length;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.m;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.n) {
            return;
        }
        this.n = true;
        byte[][] bArr = this.i;
        if (bArr != null) {
            for (byte[] bArr2 : bArr) {
                ho1.c(bArr2);
            }
        } else {
            byte[] bArr3 = this.j;
            if (bArr3 != null) {
                ho1.c(bArr3);
            }
        }
        this.j = null;
        this.i = null;
    }

    public final void h() {
        int i = this.k + 1;
        this.k = i;
        this.l = 0;
        byte[][] bArr = this.i;
        if (bArr == null || i >= bArr.length) {
            this.j = null;
        } else {
            this.j = bArr[i];
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = this.j;
        if (bArr == null) {
            return -1;
        }
        int i = this.l;
        int i2 = i + 1;
        this.l = i2;
        byte b = bArr[i];
        this.m--;
        if (i2 == bArr.length) {
            h();
        }
        return b;
    }

    public eo1(byte[][] bArr, int i) {
        this.i = bArr;
        this.m = i;
        if (bArr.length > 0) {
            this.j = bArr[0];
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = i2;
        while (true) {
            byte[] bArr2 = this.j;
            if (bArr2 == null) {
                break;
            }
            int iL = Ints.l(i3, bArr2.length - this.l, this.m);
            System.arraycopy(this.j, this.l, bArr, i, iL);
            i += iL;
            i3 -= iL;
            this.m -= iL;
            if (i3 == 0) {
                int i4 = this.l + iL;
                this.l = i4;
                if (i4 == this.j.length) {
                    h();
                }
            } else {
                h();
            }
        }
        int i5 = i2 - i3;
        if (i5 > 0 || this.m > 0) {
            return i5;
        }
        return -1;
    }
}
