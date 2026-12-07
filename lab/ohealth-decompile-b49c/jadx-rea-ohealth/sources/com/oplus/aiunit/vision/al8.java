package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00188G¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/al8;", "Lcom/oplus/aiunit/vision/ypi;", "sink", "<init>", "(Lcom/oplus/aiunit/vision/ypi;)V", "Lcom/oplus/aiunit/vision/l22;", "source", "", "byteCount", "", "write", "(Lcom/oplus/aiunit/vision/l22;J)V", "flush", "()V", "Lcom/oplus/aiunit/vision/yhn;", "timeout", "()Lcom/oplus/aiunit/vision/yhn;", "close", "v", "buffer", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/amf;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/amf;", "Ljava/util/zip/Deflater;", "j", "Ljava/util/zip/Deflater;", "deflater", "()Ljava/util/zip/Deflater;", "Lcom/oplus/aiunit/vision/ji5;", "k", "Lcom/oplus/aiunit/vision/ji5;", "deflaterSink", "", CmcdData.STREAM_TYPE_LIVE, "Z", "closed", "Ljava/util/zip/CRC32;", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/zip/CRC32;", "crc", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGzipSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GzipSink.kt\nokio/GzipSink\n+ 2 RealBufferedSink.kt\nokio/RealBufferedSink\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,153:1\n51#2:154\n1#3:155\n86#4:156\n*S KotlinDebug\n*F\n+ 1 GzipSink.kt\nokio/GzipSink\n*L\n63#1:154\n131#1:156\n*E\n"})
/* loaded from: classes12.dex */
public final class al8 implements ypi {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final buffer sink;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Deflater deflater;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final DeflaterSink deflaterSink;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean closed;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final CRC32 crc;

    public al8(@NotNull ypi sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        buffer bufferVar = new buffer(sink);
        this.sink = bufferVar;
        Deflater deflater = new Deflater(-1, true);
        this.deflater = deflater;
        this.deflaterSink = new DeflaterSink((x22) bufferVar, deflater);
        this.crc = new CRC32();
        l22 l22Var = bufferVar.bufferField;
        l22Var.b0(8075);
        l22Var.u(8);
        l22Var.u(0);
        l22Var.e(0);
        l22Var.u(0);
        l22Var.u(0);
    }

    @Override // com.oplus.aiunit.vision.ypi, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.closed) {
            return;
        }
        try {
            this.deflaterSink.v();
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
        this.deflaterSink.flush();
    }

    public final void h(l22 buffer, long byteCount) {
        zvh zvhVar = buffer.head;
        Intrinsics.checkNotNull(zvhVar);
        while (byteCount > 0) {
            int iMin = (int) Math.min(byteCount, zvhVar.limit - zvhVar.com.heytap.health.band.cities.CityBean.POS java.lang.String);
            this.crc.update(zvhVar.data, zvhVar.com.heytap.health.band.cities.CityBean.POS java.lang.String, iMin);
            byteCount -= iMin;
            zvhVar = zvhVar.com.platform.account.webview.constant.Constants.JS_VIP_NEXT_BTN_PRESS java.lang.String;
            Intrinsics.checkNotNull(zvhVar);
        }
    }

    @Override // com.oplus.aiunit.vision.ypi
    @NotNull
    /* renamed from: timeout */
    public yhn getI() {
        return this.sink.getI();
    }

    public final void v() {
        this.sink.t((int) this.crc.getValue());
        this.sink.t((int) this.deflater.getBytesRead());
    }

    @Override // com.oplus.aiunit.vision.ypi
    public void write(@NotNull l22 source, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (byteCount == 0) {
            return;
        }
        h(source, byteCount);
        this.deflaterSink.write(source, byteCount);
    }
}
