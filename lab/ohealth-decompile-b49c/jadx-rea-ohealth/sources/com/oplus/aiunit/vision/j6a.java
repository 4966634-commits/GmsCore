package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\bJ\u001f\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/j6a;", "Lcom/oplus/aiunit/vision/ztj;", "Lcom/oplus/aiunit/vision/y22;", "source", "Ljava/util/zip/Inflater;", "inflater", "<init>", "(Lcom/oplus/aiunit/vision/y22;Ljava/util/zip/Inflater;)V", "(Lcom/oplus/aiunit/vision/ztj;Ljava/util/zip/Inflater;)V", "Lcom/oplus/aiunit/vision/l22;", "sink", "", "byteCount", StravaActivity.READ_SCOPE, "(Lcom/oplus/aiunit/vision/l22;J)J", CmcdData.STREAMING_FORMAT_HLS, "", "v", "()Z", "Lcom/oplus/aiunit/vision/yhn;", "timeout", "()Lcom/oplus/aiunit/vision/yhn;", "", "close", "()V", "B", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/y22;", "j", "Ljava/util/zip/Inflater;", "", "k", "I", "bufferBytesHeldByInflater", CmcdData.STREAM_TYPE_LIVE, "Z", "closed", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInflaterSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InflaterSource.kt\nokio/InflaterSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,147:1\n1#2:148\n86#3:149\n*S KotlinDebug\n*F\n+ 1 InflaterSource.kt\nokio/InflaterSource\n*L\n73#1:149\n*E\n"})
/* loaded from: classes12.dex */
public final class j6a implements ztj {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final y22 source;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Inflater inflater;

    /* renamed from: k, reason: from kotlin metadata */
    public int bufferBytesHeldByInflater;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean closed;

    public j6a(@NotNull y22 source, @NotNull Inflater inflater) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.source = source;
        this.inflater = inflater;
    }

    public final void B() throws IOException {
        int i = this.bufferBytesHeldByInflater;
        if (i == 0) {
            return;
        }
        int remaining = i - this.inflater.getRemaining();
        this.bufferBytesHeldByInflater -= remaining;
        this.source.skip(remaining);
    }

    @Override // com.oplus.aiunit.vision.ztj, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.inflater.end();
        this.closed = true;
        this.source.close();
    }

    public final long h(@NotNull l22 sink, long byteCount) throws DataFormatException, IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (byteCount == 0) {
            return 0L;
        }
        try {
            zvh zvhVarA0 = sink.A0(1);
            int iMin = (int) Math.min(byteCount, 8192 - zvhVarA0.limit);
            v();
            int iInflate = this.inflater.inflate(zvhVarA0.data, zvhVarA0.limit, iMin);
            B();
            if (iInflate > 0) {
                zvhVarA0.limit += iInflate;
                long j = iInflate;
                sink.x0(sink.getSize() + j);
                return j;
            }
            if (zvhVarA0.com.heytap.health.band.cities.CityBean.POS java.lang.String == zvhVarA0.limit) {
                sink.head = zvhVarA0.b();
                vyh.b(zvhVarA0);
            }
            return 0L;
        } catch (DataFormatException e) {
            throw new IOException(e);
        }
    }

    @Override // com.oplus.aiunit.vision.ztj
    public long read(@NotNull l22 sink, long byteCount) throws DataFormatException, IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        do {
            long jH = h(sink, byteCount);
            if (jH > 0) {
                return jH;
            }
            if (this.inflater.finished() || this.inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.source.c0());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // com.oplus.aiunit.vision.ztj
    @NotNull
    public yhn timeout() {
        return this.source.timeout();
    }

    public final boolean v() throws IOException {
        if (!this.inflater.needsInput()) {
            return false;
        }
        if (this.source.c0()) {
            return true;
        }
        zvh zvhVar = this.source.getBuffer().head;
        Intrinsics.checkNotNull(zvhVar);
        int i = zvhVar.limit;
        int i2 = zvhVar.com.heytap.health.band.cities.CityBean.POS java.lang.String;
        int i3 = i - i2;
        this.bufferBytesHeldByInflater = i3;
        this.inflater.setInput(zvhVar.data, i2, i3);
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j6a(@NotNull ztj source, @NotNull Inflater inflater) {
        this(xed.d(source), inflater);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
