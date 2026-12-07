package com.oplus.aiunit.vision;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* loaded from: classes9.dex */
public class cpl implements Closeable, AutoCloseable {
    public final InputStream i;
    public final Charset j;
    public byte[] k;
    public int l;
    public int m;

    public class a extends ByteArrayOutputStream {
        public a(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i = ((ByteArrayOutputStream) this).count;
            if (i > 0 && ((ByteArrayOutputStream) this).buf[i - 1] == 13) {
                i--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i, cpl.this.j.name());
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        }
    }

    public cpl(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    public boolean B() {
        return this.m == -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String C() throws IOException {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.i) {
            try {
                if (this.k == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.l >= this.m) {
                    v();
                }
                for (int i3 = this.l; i3 != this.m; i3++) {
                    byte[] bArr2 = this.k;
                    if (bArr2[i3] == 10) {
                        int i4 = this.l;
                        if (i3 != i4) {
                            i2 = i3 - 1;
                            if (bArr2[i2] != 13) {
                                i2 = i3;
                            }
                        }
                        String str = new String(bArr2, i4, i2 - i4, this.j.name());
                        this.l = i3 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.m - this.l) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.k;
                    int i5 = this.l;
                    aVar.write(bArr3, i5, this.m - i5);
                    this.m = -1;
                    v();
                    i = this.l;
                    while (i != this.m) {
                        bArr = this.k;
                        if (bArr[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                int i6 = this.l;
                if (i != i6) {
                    aVar.write(bArr, i6, i - i6);
                }
                this.l = i + 1;
                return aVar.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.i) {
            try {
                if (this.k != null) {
                    this.k = null;
                    this.i.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v() throws IOException {
        InputStream inputStream = this.i;
        byte[] bArr = this.k;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            throw new EOFException();
        }
        this.l = 0;
        this.m = i;
    }

    public cpl(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(m9o.a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.i = inputStream;
        this.j = charset;
        this.k = new byte[i];
    }
}
