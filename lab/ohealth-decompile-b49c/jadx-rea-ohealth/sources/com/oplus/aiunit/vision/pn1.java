package com.oplus.aiunit.vision;

import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0003¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/pn1;", "Lcom/oplus/aiunit/vision/ypi;", "<init>", "()V", "Lcom/oplus/aiunit/vision/l22;", "source", "", "byteCount", "", "write", "(Lcom/oplus/aiunit/vision/l22;J)V", "flush", "Lcom/oplus/aiunit/vision/yhn;", "timeout", "()Lcom/oplus/aiunit/vision/yhn;", "close", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class pn1 implements ypi {
    @Override // com.oplus.aiunit.vision.ypi, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.oplus.aiunit.vision.ypi, java.io.Flushable
    public void flush() {
    }

    @Override // com.oplus.aiunit.vision.ypi
    @NotNull
    public yhn timeout() {
        return yhn.NONE;
    }

    @Override // com.oplus.aiunit.vision.ypi
    public void write(@NotNull l22 source, long byteCount) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "source");
        source.skip(byteCount);
    }
}
