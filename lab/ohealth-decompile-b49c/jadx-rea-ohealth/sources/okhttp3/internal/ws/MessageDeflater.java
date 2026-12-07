package okhttp3.internal.ws;

import com.oplus.aiunit.vision.DeflaterSink;
import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.ypi;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019¨\u0006\u001a"}, d2 = {"Lokhttp3/internal/ws/MessageDeflater;", "Ljava/io/Closeable;", "", "noContextTakeover", "<init>", "(Z)V", "Lcom/oplus/aiunit/vision/l22;", "Lokio/ByteString;", "suffix", "endsWith", "(Lcom/oplus/aiunit/vision/l22;Lokio/ByteString;)Z", "buffer", "", "deflate", "(Lcom/oplus/aiunit/vision/l22;)V", "close", "()V", "deflatedBytes", "Lcom/oplus/aiunit/vision/l22;", "Ljava/util/zip/Deflater;", "deflater", "Ljava/util/zip/Deflater;", "Lcom/oplus/aiunit/vision/ji5;", "deflaterSink", "Lcom/oplus/aiunit/vision/ji5;", "Z", "okhttp"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class MessageDeflater implements Closeable, AutoCloseable {
    private final l22 deflatedBytes;
    private final Deflater deflater;
    private final DeflaterSink deflaterSink;
    private final boolean noContextTakeover;

    public MessageDeflater(boolean z) {
        this.noContextTakeover = z;
        l22 l22Var = new l22();
        this.deflatedBytes = l22Var;
        Deflater deflater = new Deflater(-1, true);
        this.deflater = deflater;
        this.deflaterSink = new DeflaterSink((ypi) l22Var, deflater);
    }

    private final boolean endsWith(l22 l22Var, ByteString byteString) {
        return l22Var.j(l22Var.getSize() - byteString.size(), byteString);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.deflaterSink.close();
    }

    public final void deflate(@NotNull l22 buffer) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (!(this.deflatedBytes.getSize() == 0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.noContextTakeover) {
            this.deflater.reset();
        }
        this.deflaterSink.write(buffer, buffer.getSize());
        this.deflaterSink.flush();
        if (endsWith(this.deflatedBytes, MessageDeflaterKt.EMPTY_DEFLATE_BLOCK)) {
            long size = this.deflatedBytes.getSize() - 4;
            l22.a aVarU0 = l22.u0(this.deflatedBytes, null, 1, null);
            try {
                aVarU0.B(size);
                CloseableKt.closeFinally(aVarU0, null);
            } finally {
            }
        } else {
            this.deflatedBytes.u(0);
        }
        l22 l22Var = this.deflatedBytes;
        buffer.write(l22Var, l22Var.getSize());
    }
}
