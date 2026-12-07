package com.squareup.okhttp.internal.http;

import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.yhn;
import com.oplus.aiunit.vision.ypi;
import com.squareup.okhttp.internal.Util;
import java.io.IOException;
import java.net.ProtocolException;

/* loaded from: classes12.dex */
public final class RetryableSink implements ypi {
    private boolean closed;
    private final l22 content;
    private final int limit;

    public RetryableSink(int i) {
        this.content = new l22();
        this.limit = i;
    }

    @Override // com.oplus.aiunit.vision.ypi, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        if (this.content.getSize() >= this.limit) {
            return;
        }
        throw new ProtocolException("content-length promised " + this.limit + " bytes, but received " + this.content.getSize());
    }

    public long contentLength() throws IOException {
        return this.content.getSize();
    }

    @Override // com.oplus.aiunit.vision.ypi, java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // com.oplus.aiunit.vision.ypi
    public yhn timeout() {
        return yhn.NONE;
    }

    @Override // com.oplus.aiunit.vision.ypi
    public void write(l22 l22Var, long j) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        Util.checkOffsetAndCount(l22Var.getSize(), 0L, j);
        if (this.limit == -1 || this.content.getSize() <= this.limit - j) {
            this.content.write(l22Var, j);
            return;
        }
        throw new ProtocolException("exceeded content-length limit of " + this.limit + " bytes");
    }

    public void writeToSocket(ypi ypiVar) throws IOException {
        l22 l22Var = new l22();
        l22 l22Var2 = this.content;
        l22Var2.l0(l22Var, 0L, l22Var2.getSize());
        ypiVar.write(l22Var, l22Var.getSize());
    }

    public RetryableSink() {
        this(-1);
    }
}
