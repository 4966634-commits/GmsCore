package com.squareup.okhttp.internal;

import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.r58;
import com.oplus.aiunit.vision.ypi;
import java.io.IOException;

/* loaded from: classes12.dex */
class FaultHidingSink extends r58 {
    private boolean hasErrors;

    public FaultHidingSink(ypi ypiVar) {
        super(ypiVar);
    }

    @Override // com.oplus.aiunit.vision.r58, com.oplus.aiunit.vision.ypi, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.hasErrors) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.hasErrors = true;
            onException(e);
        }
    }

    @Override // com.oplus.aiunit.vision.r58, com.oplus.aiunit.vision.ypi, java.io.Flushable
    public void flush() throws IOException {
        if (this.hasErrors) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.hasErrors = true;
            onException(e);
        }
    }

    public void onException(IOException iOException) {
    }

    @Override // com.oplus.aiunit.vision.r58, com.oplus.aiunit.vision.ypi
    public void write(l22 l22Var, long j) throws IOException {
        if (this.hasErrors) {
            l22Var.skip(j);
            return;
        }
        try {
            super.write(l22Var, j);
        } catch (IOException e) {
            this.hasErrors = true;
            onException(e);
        }
    }
}
