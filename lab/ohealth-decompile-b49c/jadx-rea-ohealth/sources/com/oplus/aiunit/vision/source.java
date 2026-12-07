package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0012\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/u7a;", "Lcom/oplus/aiunit/vision/ztj;", "Ljava/io/InputStream;", "input", "Lcom/oplus/aiunit/vision/yhn;", "timeout", "<init>", "(Ljava/io/InputStream;Lcom/oplus/aiunit/vision/yhn;)V", "Lcom/oplus/aiunit/vision/l22;", "sink", "", "byteCount", StravaActivity.READ_SCOPE, "(Lcom/oplus/aiunit/vision/l22;J)J", "", "close", "()V", "()Lcom/oplus/aiunit/vision/yhn;", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/io/InputStream;", "j", "Lcom/oplus/aiunit/vision/yhn;", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJvmOkio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmOkio.kt\nokio/InputStreamSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,239:1\n1#2:240\n86#3:241\n*S KotlinDebug\n*F\n+ 1 JvmOkio.kt\nokio/InputStreamSource\n*L\n92#1:241\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.u7a, reason: from toString */
/* loaded from: classes12.dex */
public class source implements ztj {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InputStream input;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final yhn timeout;

    public source(@NotNull InputStream input, @NotNull yhn timeout) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.input = input;
        this.timeout = timeout;
    }

    @Override // com.oplus.aiunit.vision.ztj, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.input.close();
    }

    @Override // com.oplus.aiunit.vision.ztj
    public long read(@NotNull l22 sink, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount == 0) {
            return 0L;
        }
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        try {
            this.timeout.throwIfReached();
            zvh zvhVarA0 = sink.A0(1);
            int i = this.input.read(zvhVarA0.data, zvhVarA0.limit, (int) Math.min(byteCount, 8192 - zvhVarA0.limit));
            if (i != -1) {
                zvhVarA0.limit += i;
                long j = i;
                sink.x0(sink.getSize() + j);
                return j;
            }
            if (zvhVarA0.com.heytap.health.band.cities.CityBean.POS java.lang.String != zvhVarA0.limit) {
                return -1L;
            }
            sink.head = zvhVarA0.b();
            vyh.b(zvhVarA0);
            return -1L;
        } catch (AssertionError e) {
            if (xed.e(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    @Override // com.oplus.aiunit.vision.ztj
    @NotNull
    /* renamed from: timeout, reason: from getter */
    public yhn getI() {
        return this.timeout;
    }

    @NotNull
    public String toString() {
        return "source(" + this.input + ')';
    }
}
