package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes9.dex */
public final class l64 extends FilterInputStream {
    public final long i;
    public int j;

    public l64(@NonNull InputStream inputStream, long j) {
        super(inputStream);
        this.i = j;
    }

    @NonNull
    public static InputStream v(@NonNull InputStream inputStream, long j) {
        return new l64(inputStream, j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.i - this.j, ((FilterInputStream) this).in.available());
    }

    public final int h(int i) throws IOException {
        if (i >= 0) {
            this.j += i;
            return i;
        }
        if (this.i - this.j <= 0) {
            return i;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.i + ", but read: " + this.j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int i;
        i = super.read();
        h(i >= 0 ? 1 : -1);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        return h(super.read(bArr, i, i2));
    }
}
