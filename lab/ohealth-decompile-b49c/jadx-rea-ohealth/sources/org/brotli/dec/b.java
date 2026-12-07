package org.brotli.dec;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes12.dex */
public class b extends InputStream implements AutoCloseable {
    public byte[] i;
    public int j;
    public int k;
    public final d l;

    public b(InputStream inputStream, int i) throws IOException {
        this(inputStream, i, null);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        d.a(this.l);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.k >= this.j) {
            byte[] bArr = this.i;
            int i = read(bArr, 0, bArr.length);
            this.j = i;
            this.k = 0;
            if (i == -1) {
                return -1;
            }
        }
        byte[] bArr2 = this.i;
        int i2 = this.k;
        this.k = i2 + 1;
        return bArr2[i2] & 255;
    }

    public b(InputStream inputStream, int i, byte[] bArr) throws IOException {
        d dVar = new d();
        this.l = dVar;
        if (i <= 0) {
            throw new IllegalArgumentException("Bad buffer size:" + i);
        }
        if (inputStream == null) {
            throw new IllegalArgumentException("source is null");
        }
        this.i = new byte[i];
        this.j = 0;
        this.k = 0;
        try {
            d.c(dVar, inputStream);
            if (bArr != null) {
                c.s(dVar, bArr);
            }
        } catch (BrotliRuntimeException e) {
            throw new IOException("Brotli decoder initialization failed", e);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i < 0) {
            throw new IllegalArgumentException("Bad offset: " + i);
        }
        if (i2 >= 0) {
            int i3 = i + i2;
            if (i3 > bArr.length) {
                throw new IllegalArgumentException("Buffer overflow: " + i3 + " > " + bArr.length);
            }
            if (i2 == 0) {
                return 0;
            }
            int iMax = Math.max(this.j - this.k, 0);
            if (iMax != 0) {
                iMax = Math.min(iMax, i2);
                System.arraycopy(this.i, this.k, bArr, i, iMax);
                this.k += iMax;
                i += iMax;
                i2 -= iMax;
                if (i2 == 0) {
                    return iMax;
                }
            }
            try {
                d dVar = this.l;
                dVar.Z = bArr;
                dVar.U = i;
                dVar.V = i2;
                dVar.W = 0;
                c.i(dVar);
                int i4 = this.l.W;
                if (i4 == 0) {
                    return -1;
                }
                return i4 + iMax;
            } catch (BrotliRuntimeException e) {
                throw new IOException("Brotli stream decoding failed", e);
            }
        }
        throw new IllegalArgumentException("Bad length: " + i2);
    }
}
