package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/sxd;", "Lcom/oplus/aiunit/vision/ypi;", "Ljava/io/OutputStream;", "out", "Lcom/oplus/aiunit/vision/yhn;", "timeout", "<init>", "(Ljava/io/OutputStream;Lcom/oplus/aiunit/vision/yhn;)V", "Lcom/oplus/aiunit/vision/l22;", "source", "", "byteCount", "", "write", "(Lcom/oplus/aiunit/vision/l22;J)V", "flush", "()V", "close", "()Lcom/oplus/aiunit/vision/yhn;", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/io/OutputStream;", "j", "Lcom/oplus/aiunit/vision/yhn;", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJvmOkio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmOkio.kt\nokio/OutputStreamSink\n+ 2 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,239:1\n86#2:240\n*S KotlinDebug\n*F\n+ 1 JvmOkio.kt\nokio/OutputStreamSink\n*L\n55#1:240\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.sxd, reason: from toString */
/* loaded from: classes12.dex */
public final class sink implements ypi {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final OutputStream out;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final yhn timeout;

    public sink(@NotNull OutputStream out, @NotNull yhn timeout) {
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.out = out;
        this.timeout = timeout;
    }

    @Override // com.oplus.aiunit.vision.ypi, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
    }

    @Override // com.oplus.aiunit.vision.ypi, java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // com.oplus.aiunit.vision.ypi
    @NotNull
    /* renamed from: timeout, reason: from getter */
    public yhn getI() {
        return this.timeout;
    }

    @NotNull
    public String toString() {
        return "sink(" + this.out + ')';
    }

    @Override // com.oplus.aiunit.vision.ypi
    public void write(@NotNull l22 source, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        e.b(source.getSize(), 0L, byteCount);
        while (byteCount > 0) {
            this.timeout.throwIfReached();
            zvh zvhVar = source.head;
            Intrinsics.checkNotNull(zvhVar);
            int iMin = (int) Math.min(byteCount, zvhVar.limit - zvhVar.com.heytap.health.band.cities.CityBean.POS java.lang.String);
            this.out.write(zvhVar.data, zvhVar.com.heytap.health.band.cities.CityBean.POS java.lang.String, iMin);
            zvhVar.com.heytap.health.band.cities.CityBean.POS java.lang.String += iMin;
            long j = iMin;
            byteCount -= j;
            source.x0(source.getSize() - j);
            if (zvhVar.com.heytap.health.band.cities.CityBean.POS java.lang.String == zvhVar.limit) {
                source.head = zvhVar.b();
                vyh.b(zvhVar);
            }
        }
    }
}
