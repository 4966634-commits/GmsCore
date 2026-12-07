package com.oplus.aiunit.vision;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* loaded from: classes12.dex */
public class g8q implements Closeable, AutoCloseable {
    public final Charset i;
    public final RandomAccessFile j;
    public final long k;
    public final byte[][] l;
    public final int m;
    public final int n;
    public b o;
    public boolean p = false;

    public class b {
        public final long a;
        public final byte[] b;
        public byte[] c;
        public int d;

        public static String a(b bVar) {
            String str;
            byte[] bArr;
            int length;
            boolean z = bVar.a == 1;
            int i = bVar.d;
            while (true) {
                if (i <= -1) {
                    break;
                }
                if (!z && i < g8q.this.m) {
                    bVar.b();
                    break;
                }
                byte[] bArr2 = bVar.b;
                byte[][] bArr3 = g8q.this.l;
                int length2 = bArr3.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        length = 0;
                        break;
                    }
                    byte[] bArr4 = bArr3[i2];
                    boolean z2 = true;
                    for (int length3 = bArr4.length - 1; length3 >= 0; length3--) {
                        int length4 = (i + length3) - (bArr4.length - 1);
                        z2 &= length4 >= 0 && bArr2[length4] == bArr4[length3];
                    }
                    if (z2) {
                        length = bArr4.length;
                        break;
                    }
                    i2++;
                }
                if (length <= 0) {
                    i -= g8q.this.n;
                    if (i < 0) {
                        bVar.b();
                        break;
                    }
                } else {
                    int i3 = i + 1;
                    int i4 = (bVar.d - i3) + 1;
                    if (i4 < 0) {
                        throw new IllegalStateException("Unexpected negative line length=" + i4);
                    }
                    byte[] bArr5 = new byte[i4];
                    System.arraycopy(bVar.b, i3, bArr5, 0, i4);
                    str = new String(bArr5, g8q.this.i.name());
                    bVar.d = i - length;
                }
            }
            str = null;
            if (!z || (bArr = bVar.c) == null) {
                return str;
            }
            String str2 = new String(bArr, g8q.this.i.name());
            bVar.c = null;
            return str2;
        }

        public final void b() {
            int i = this.d + 1;
            if (i > 0) {
                byte[] bArr = new byte[i];
                this.c = bArr;
                System.arraycopy(this.b, 0, bArr, 0, i);
            } else {
                this.c = null;
            }
            this.d = -1;
        }

        public b(long j, int i, byte[] bArr) throws IOException {
            this.a = j;
            int length = (bArr != null ? bArr.length : 0) + i;
            byte[] bArr2 = new byte[length];
            this.b = bArr2;
            long jH = (j - 1) * g8q.h(g8q.this);
            if (j > 0) {
                g8q.this.j.seek(jH);
                if (g8q.this.j.read(bArr2, 0, i) != i) {
                    throw new IllegalStateException("Count of requested bytes and actually read bytes don't match");
                }
            }
            if (bArr != null) {
                System.arraycopy(bArr, 0, bArr2, i, bArr.length);
            }
            this.d = length - 1;
            this.c = null;
        }
    }

    public g8q(File file, int i, Charset charset) throws IOException {
        int i2;
        Charset charsetA;
        this.i = charset;
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        this.j = randomAccessFile;
        long length = randomAccessFile.length();
        long j = i;
        int i3 = (int) (length % j);
        if (i3 <= 0) {
            this.k = length / j;
            i2 = length > 0 ? i : i2;
            this.o = new b(this.k, i2);
            charsetA = b7q.a(charset);
            if (charsetA.newEncoder().maxBytesPerChar() != 1.0f || charsetA == b7q.d || charsetA == Charset.forName("Shift_JIS")) {
                this.n = 1;
            } else {
                if (charsetA == b7q.b && charsetA != b7q.c) {
                    if (charsetA == b7q.a) {
                        throw new UnsupportedEncodingException("For UTF-16, you need to specify the byte order (use UTF-16BE or UTF-16LE)");
                    }
                    throw new UnsupportedEncodingException("Encoding " + charset + " is not supported yet (feel free to submit a patch)");
                }
                this.n = 2;
            }
            byte[][] bArr = {"\r\n".getBytes(charset.name()), "\n".getBytes(charset.name()), "\r".getBytes(charset.name())};
            this.l = bArr;
            this.m = bArr[0].length;
        }
        this.k = (length / j) + 1;
        i2 = i3;
        this.o = new b(this.k, i2);
        charsetA = b7q.a(charset);
        if (charsetA.newEncoder().maxBytesPerChar() != 1.0f) {
            this.n = 1;
        } else {
            if (charsetA == b7q.b) {
            }
            this.n = 2;
        }
        byte[][] bArr2 = {"\r\n".getBytes(charset.name()), "\n".getBytes(charset.name()), "\r".getBytes(charset.name())};
        this.l = bArr2;
        this.m = bArr2[0].length;
    }

    public static /* synthetic */ int h(g8q g8qVar) {
        g8qVar.getClass();
        return 4096;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.j.close();
    }

    public String v() {
        b bVar;
        String strA = b.a(this.o);
        while (strA == null) {
            b bVar2 = this.o;
            if (bVar2.d > -1) {
                throw new IllegalStateException("Current currentLastCharPos unexpectedly positive... last readLine() should have returned something! currentLastCharPos=" + bVar2.d);
            }
            long j = bVar2.a;
            if (j > 1) {
                g8q g8qVar = g8q.this;
                g8qVar.getClass();
                bVar = g8qVar.new b(j - 1, 4096, bVar2.c);
            } else {
                if (bVar2.c != null) {
                    throw new IllegalStateException("Unexpected leftover of the last block: leftOverOfThisFilePart=" + new String(bVar2.c, g8q.this.i.name()));
                }
                bVar = null;
            }
            this.o = bVar;
            if (bVar == null) {
                break;
            }
            strA = b.a(bVar);
        }
        if (!"".equals(strA) || this.p) {
            return strA;
        }
        this.p = true;
        return v();
    }
}
