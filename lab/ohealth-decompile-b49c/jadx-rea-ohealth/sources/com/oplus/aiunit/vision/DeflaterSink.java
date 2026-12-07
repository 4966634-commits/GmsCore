package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/ji5;", "Lcom/oplus/aiunit/vision/ypi;", "Lcom/oplus/aiunit/vision/x22;", "sink", "Ljava/util/zip/Deflater;", "deflater", "<init>", "(Lcom/oplus/aiunit/vision/x22;Ljava/util/zip/Deflater;)V", "(Lcom/oplus/aiunit/vision/ypi;Ljava/util/zip/Deflater;)V", "Lcom/oplus/aiunit/vision/l22;", "source", "", "byteCount", "", "write", "(Lcom/oplus/aiunit/vision/l22;J)V", "flush", "()V", "v", "close", "Lcom/oplus/aiunit/vision/yhn;", "timeout", "()Lcom/oplus/aiunit/vision/yhn;", "", "toString", "()Ljava/lang/String;", "", "syncFlush", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/x22;", "j", "Ljava/util/zip/Deflater;", "k", "Z", "closed", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeflaterSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeflaterSink.kt\nokio/DeflaterSink\n+ 2 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,160:1\n86#2:161\n*S KotlinDebug\n*F\n+ 1 DeflaterSink.kt\nokio/DeflaterSink\n*L\n59#1:161\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.ji5, reason: from toString */
/* loaded from: classes12.dex */
public final class DeflaterSink implements ypi {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final x22 sink;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Deflater deflater;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean closed;

    public DeflaterSink(@NotNull x22 sink, @NotNull Deflater deflater) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(deflater, "deflater");
        this.sink = sink;
        this.deflater = deflater;
    }

    @Override // com.oplus.aiunit.vision.ypi, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.closed) {
            return;
        }
        try {
            v();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.deflater.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.sink.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.closed = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.ypi, java.io.Flushable
    public void flush() throws IOException {
        h(true);
        this.sink.flush();
    }

    public final void h(boolean syncFlush) throws IOException {
        zvh zvhVarA0;
        int iDeflate;
        l22 buffer = this.sink.getBuffer();
        while (true) {
            zvhVarA0 = buffer.A0(1);
            if (syncFlush) {
                Deflater deflater = this.deflater;
                byte[] bArr = zvhVarA0.data;
                int i = zvhVarA0.limit;
                iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
            } else {
                Deflater deflater2 = this.deflater;
                byte[] bArr2 = zvhVarA0.data;
                int i2 = zvhVarA0.limit;
                iDeflate = deflater2.deflate(bArr2, i2, 8192 - i2);
            }
            if (iDeflate > 0) {
                zvhVarA0.limit += iDeflate;
                buffer.x0(buffer.getSize() + iDeflate);
                this.sink.M();
            } else if (this.deflater.needsInput()) {
                break;
            }
        }
        if (zvhVarA0.com.heytap.health.band.cities.CityBean.POS java.lang.String == zvhVarA0.limit) {
            buffer.head = zvhVarA0.b();
            vyh.b(zvhVarA0);
        }
    }

    @Override // com.oplus.aiunit.vision.ypi
    @NotNull
    /* renamed from: timeout */
    public yhn getI() {
        return this.sink.getI();
    }

    @NotNull
    public String toString() {
        return "DeflaterSink(" + this.sink + ')';
    }

    public final void v() throws IOException {
        this.deflater.finish();
        h(false);
    }

    @Override // com.oplus.aiunit.vision.ypi
    public void write(@NotNull l22 source, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        e.b(source.getSize(), 0L, byteCount);
        while (byteCount > 0) {
            zvh zvhVar = source.head;
            Intrinsics.checkNotNull(zvhVar);
            int iMin = (int) Math.min(byteCount, zvhVar.limit - zvhVar.com.heytap.health.band.cities.CityBean.POS java.lang.String);
            this.deflater.setInput(zvhVar.data, zvhVar.com.heytap.health.band.cities.CityBean.POS java.lang.String, iMin);
            h(false);
            long j = iMin;
            source.x0(source.getSize() - j);
            int i = zvhVar.com.heytap.health.band.cities.CityBean.POS java.lang.String + iMin;
            zvhVar.com.heytap.health.band.cities.CityBean.POS java.lang.String = i;
            if (i == zvhVar.limit) {
                source.head = zvhVar.b();
                vyh.b(zvhVar);
            }
            byteCount -= j;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DeflaterSink(@NotNull ypi sink, @NotNull Deflater deflater) {
        this(xed.c(sink), deflater);
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(deflater, "deflater");
    }
}
