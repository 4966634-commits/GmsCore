package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes9.dex */
public final class w22 extends OutputStream implements AutoCloseable {

    @NonNull
    public final OutputStream i;
    public byte[] j;
    public en0 k;
    public int l;

    public w22(@NonNull OutputStream outputStream, @NonNull en0 en0Var) {
        this(outputStream, en0Var, 65536);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.i.close();
            release();
        } catch (Throwable th) {
            this.i.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        h();
        this.i.flush();
    }

    public final void h() throws IOException {
        int i = this.l;
        if (i > 0) {
            this.i.write(this.j, 0, i);
            this.l = 0;
        }
    }

    public final void release() {
        byte[] bArr = this.j;
        if (bArr != null) {
            this.k.e(bArr);
            this.j = null;
        }
    }

    public final void v() throws IOException {
        if (this.l == this.j.length) {
            h();
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.j;
        int i2 = this.l;
        this.l = i2 + 1;
        bArr[i2] = (byte) i;
        v();
    }

    @VisibleForTesting
    public w22(@NonNull OutputStream outputStream, en0 en0Var, int i) {
        this.i = outputStream;
        this.k = en0Var;
        this.j = (byte[]) en0Var.c(i, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.l;
            if (i6 == 0 && i4 >= this.j.length) {
                this.i.write(bArr, i5, i4);
                return;
            }
            int iMin = Math.min(i4, this.j.length - i6);
            System.arraycopy(bArr, i5, this.j, this.l, iMin);
            this.l += iMin;
            i3 += iMin;
            v();
        } while (i3 < i2);
    }
}
