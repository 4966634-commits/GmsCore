package com.oplus.aiunit.vision;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* loaded from: classes9.dex */
public final class s17 extends InputStream implements AutoCloseable {

    @GuardedBy("POOL")
    public static final Queue<s17> k = e9o.g(0);
    public InputStream i;
    public IOException j;

    @NonNull
    public static s17 v(@NonNull InputStream inputStream) {
        s17 s17VarPoll;
        Queue<s17> queue = k;
        synchronized (queue) {
            s17VarPoll = queue.poll();
        }
        if (s17VarPoll == null) {
            s17VarPoll = new s17();
        }
        s17VarPoll.B(inputStream);
        return s17VarPoll;
    }

    public void B(@NonNull InputStream inputStream) {
        this.i = inputStream;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.i.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.i.close();
    }

    @Nullable
    public IOException h() {
        return this.j;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.i.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.i.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.i.read();
        } catch (IOException e) {
            this.j = e;
            throw e;
        }
    }

    public void release() {
        this.j = null;
        this.i = null;
        Queue<s17> queue = k;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.i.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        try {
            return this.i.skip(j);
        } catch (IOException e) {
            this.j = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.i.read(bArr);
        } catch (IOException e) {
            this.j = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            return this.i.read(bArr, i, i2);
        } catch (IOException e) {
            this.j = e;
            throw e;
        }
    }
}
