package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes9.dex */
public class d9b extends FilterInputStream {
    public int i;

    public d9b(@NonNull InputStream inputStream) {
        super(inputStream);
        this.i = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int i = this.i;
        return i == Integer.MIN_VALUE ? super.available() : Math.min(i, super.available());
    }

    public final long h(long j) {
        int i = this.i;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        super.mark(i);
        this.i = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (h(1L) == -1) {
            return -1;
        }
        int i = super.read();
        v(1L);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        super.reset();
        this.i = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long jH = h(j);
        if (jH == -1) {
            return 0L;
        }
        long jSkip = super.skip(jH);
        v(jSkip);
        return jSkip;
    }

    public final void v(long j) {
        int i = this.i;
        if (i == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.i = (int) (i - j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@NonNull byte[] bArr, int i, int i2) throws IOException {
        int iH = (int) h(i2);
        if (iH == -1) {
            return -1;
        }
        int i3 = super.read(bArr, i, iH);
        v(i3);
        return i3;
    }
}
