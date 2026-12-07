package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes4.dex */
public class e6f implements Closeable, AutoCloseable {
    public static final Logger o = Logger.getLogger(e6f.class.getName());
    public final RandomAccessFile i;
    public int j;
    public int k;
    public b l;
    public b m;
    public final byte[] n = new byte[16];

    public class a implements d {
        public boolean a = true;
        public final /* synthetic */ StringBuilder b;

        public a(StringBuilder sb) {
            this.b = sb;
        }

        @Override // com.oplus.aiunit.vision.e6f.d
        public void a(InputStream inputStream, int i) throws IOException {
            if (this.a) {
                this.a = false;
            } else {
                this.b.append(Consistents.SPLIT_DOS);
            }
            this.b.append(i);
        }
    }

    public static class b {
        public static final b c = new b(0, 0);
        public final int a;
        public final int b;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.a + ", length = " + this.b + "]";
        }
    }

    public final class c extends InputStream {
        public int i;
        public int j;

        public /* synthetic */ c(e6f e6fVar, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            e6f.m0(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = this.j;
            if (i3 <= 0) {
                return -1;
            }
            if (i2 > i3) {
                i2 = i3;
            }
            e6f.this.t0(this.i, bArr, i, i2);
            this.i = e6f.this.x0(this.i + i2);
            this.j -= i2;
            return i2;
        }

        public c(b bVar) {
            this.i = e6f.this.x0(bVar.a + 4);
            this.j = bVar.b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.j == 0) {
                return -1;
            }
            e6f.this.i.seek(this.i);
            int i = e6f.this.i.read();
            this.i = e6f.this.x0(this.i + 1);
            this.j--;
            return i;
        }
    }

    public interface d {
        void a(InputStream inputStream, int i) throws IOException;
    }

    public e6f(File file) throws IOException {
        if (!file.exists()) {
            g0(file);
        }
        this.i = n0(file);
        p0();
    }

    public static void A0(byte[] bArr, int... iArr) {
        int i = 0;
        for (int i2 : iArr) {
            z0(bArr, i, i2);
            i += 4;
        }
    }

    public static void g0(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileN0 = n0(file2);
        try {
            randomAccessFileN0.setLength(4096L);
            randomAccessFileN0.seek(0L);
            byte[] bArr = new byte[16];
            A0(bArr, 4096, 0, 0, 0);
            randomAccessFileN0.write(bArr);
            randomAccessFileN0.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            randomAccessFileN0.close();
            throw th;
        }
    }

    public static <T> T m0(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    public static RandomAccessFile n0(File file) throws FileNotFoundException {
        return new RandomAccessFile(file, "rwd");
    }

    public static int q0(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    public static void z0(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    public void S(byte[] bArr) throws IOException {
        T(bArr, 0, bArr.length);
    }

    public synchronized void T(byte[] bArr, int i, int i2) throws IOException {
        int iX0;
        try {
            m0(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new IndexOutOfBoundsException();
            }
            Y(i2);
            boolean zL0 = l0();
            if (zL0) {
                iX0 = 16;
            } else {
                b bVar = this.m;
                iX0 = x0(bVar.a + 4 + bVar.b);
            }
            b bVar2 = new b(iX0, i2);
            z0(this.n, 0, i2);
            u0(bVar2.a, this.n, 0, 4);
            u0(bVar2.a + 4, bArr, i, i2);
            y0(this.j, this.k + 1, zL0 ? bVar2.a : this.l.a, bVar2.a);
            this.m = bVar2;
            this.k++;
            if (zL0) {
                this.l = bVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void W() throws IOException {
        try {
            y0(4096, 0, 0, 0);
            this.k = 0;
            b bVar = b.c;
            this.l = bVar;
            this.m = bVar;
            if (this.j > 4096) {
                v0(4096);
            }
            this.j = 4096;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void Y(int i) throws IOException {
        int i2 = i + 4;
        int iR0 = r0();
        if (iR0 >= i2) {
            return;
        }
        int i3 = this.j;
        do {
            iR0 += i3;
            i3 <<= 1;
        } while (iR0 < i2);
        v0(i3);
        b bVar = this.m;
        int iX0 = x0(bVar.a + 4 + bVar.b);
        if (iX0 < this.l.a) {
            FileChannel channel = this.i.getChannel();
            channel.position(this.j);
            long j = iX0 - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i4 = this.m.a;
        int i5 = this.l.a;
        if (i4 < i5) {
            int i6 = (this.j + i4) - 16;
            y0(i3, this.k, i5, i6);
            this.m = new b(i6, this.m.b);
        } else {
            y0(i3, this.k, i5, i4);
        }
        this.j = i3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.i.close();
    }

    public synchronized void f0(d dVar) throws IOException {
        int iX0 = this.l.a;
        for (int i = 0; i < this.k; i++) {
            b bVarO0 = o0(iX0);
            dVar.a(new c(this, bVarO0, null), bVarO0.b);
            iX0 = x0(bVarO0.a + 4 + bVarO0.b);
        }
    }

    public synchronized boolean l0() {
        return this.k == 0;
    }

    public final b o0(int i) throws IOException {
        if (i == 0) {
            return b.c;
        }
        this.i.seek(i);
        return new b(i, this.i.readInt());
    }

    public final void p0() throws IOException {
        this.i.seek(0L);
        this.i.readFully(this.n);
        int iQ0 = q0(this.n, 0);
        this.j = iQ0;
        if (iQ0 <= this.i.length()) {
            this.k = q0(this.n, 4);
            int iQ02 = q0(this.n, 8);
            int iQ03 = q0(this.n, 12);
            this.l = o0(iQ02);
            this.m = o0(iQ03);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.j + ", Actual length: " + this.i.length());
    }

    public final int r0() {
        return this.j - w0();
    }

    public synchronized void s0() throws IOException {
        try {
            if (l0()) {
                throw new NoSuchElementException();
            }
            if (this.k == 1) {
                W();
            } else {
                b bVar = this.l;
                int iX0 = x0(bVar.a + 4 + bVar.b);
                t0(iX0, this.n, 0, 4);
                int iQ0 = q0(this.n, 0);
                y0(this.j, this.k - 1, iX0, this.m.a);
                this.k--;
                this.l = new b(iX0, iQ0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void t0(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iX0 = x0(i);
        int i4 = iX0 + i3;
        int i5 = this.j;
        if (i4 <= i5) {
            this.i.seek(iX0);
            this.i.readFully(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iX0;
        this.i.seek(iX0);
        this.i.readFully(bArr, i2, i6);
        this.i.seek(16L);
        this.i.readFully(bArr, i2 + i6, i3 - i6);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        sb.append("fileLength=");
        sb.append(this.j);
        sb.append(", size=");
        sb.append(this.k);
        sb.append(", first=");
        sb.append(this.l);
        sb.append(", last=");
        sb.append(this.m);
        sb.append(", element lengths=[");
        try {
            f0(new a(sb));
        } catch (IOException e) {
            o.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    public final void u0(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iX0 = x0(i);
        int i4 = iX0 + i3;
        int i5 = this.j;
        if (i4 <= i5) {
            this.i.seek(iX0);
            this.i.write(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iX0;
        this.i.seek(iX0);
        this.i.write(bArr, i2, i6);
        this.i.seek(16L);
        this.i.write(bArr, i2 + i6, i3 - i6);
    }

    public final void v0(int i) throws IOException {
        this.i.setLength(i);
        this.i.getChannel().force(true);
    }

    public int w0() {
        if (this.k == 0) {
            return 16;
        }
        b bVar = this.m;
        int i = bVar.a;
        int i2 = this.l.a;
        return i >= i2 ? (i - i2) + 4 + bVar.b + 16 : (((i + 4) + bVar.b) + this.j) - i2;
    }

    public final int x0(int i) {
        int i2 = this.j;
        return i < i2 ? i : (i + 16) - i2;
    }

    public final void y0(int i, int i2, int i3, int i4) throws IOException {
        A0(this.n, i, i2, i3, i4);
        this.i.seek(0L);
        this.i.write(this.n);
    }
}
