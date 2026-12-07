package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/fbe;", "Lcom/oplus/aiunit/vision/ztj;", "Lcom/oplus/aiunit/vision/y22;", "upstream", "<init>", "(Lcom/oplus/aiunit/vision/y22;)V", "Lcom/oplus/aiunit/vision/l22;", "sink", "", "byteCount", StravaActivity.READ_SCOPE, "(Lcom/oplus/aiunit/vision/l22;J)J", "Lcom/oplus/aiunit/vision/yhn;", "timeout", "()Lcom/oplus/aiunit/vision/yhn;", "", "close", "()V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/y22;", "j", "Lcom/oplus/aiunit/vision/l22;", "buffer", "Lcom/oplus/aiunit/vision/zvh;", "k", "Lcom/oplus/aiunit/vision/zvh;", "expectedSegment", "", CmcdData.STREAM_TYPE_LIVE, "I", "expectedPos", "", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "closed", "n", "J", CityBean.POS, "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeekSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekSource.kt\nokio/PeekSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
/* loaded from: classes12.dex */
public final class fbe implements ztj {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final y22 upstream;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final l22 buffer;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public zvh expectedSegment;

    /* renamed from: l, reason: from kotlin metadata */
    public int expectedPos;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean closed;

    /* renamed from: n, reason: from kotlin metadata */
    public long pos;

    public fbe(@NotNull y22 upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        this.upstream = upstream;
        l22 buffer = upstream.getBuffer();
        this.buffer = buffer;
        zvh zvhVar = buffer.head;
        this.expectedSegment = zvhVar;
        this.expectedPos = zvhVar != null ? zvhVar.com.heytap.health.band.cities.CityBean.POS java.lang.String : -1;
    }

    @Override // com.oplus.aiunit.vision.ztj, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.closed = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r4.pos) goto L15;
     */
    @Override // com.oplus.aiunit.vision.ztj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long read(@NotNull l22 sink, long byteCount) {
        zvh zvhVar;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        zvh zvhVar2 = this.expectedSegment;
        if (zvhVar2 != null) {
            zvh zvhVar3 = this.buffer.head;
            if (zvhVar2 == zvhVar3) {
                int i = this.expectedPos;
                Intrinsics.checkNotNull(zvhVar3);
            }
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        if (byteCount == 0) {
            return 0L;
        }
        if (!this.upstream.request(this.pos + 1)) {
            return -1L;
        }
        if (this.expectedSegment == null && (zvhVar = this.buffer.head) != null) {
            this.expectedSegment = zvhVar;
            Intrinsics.checkNotNull(zvhVar);
            this.expectedPos = zvhVar.com.heytap.health.band.cities.CityBean.POS java.lang.String;
        }
        long jMin = Math.min(byteCount, this.buffer.getSize() - this.pos);
        this.buffer.l0(sink, this.pos, jMin);
        this.pos += jMin;
        return jMin;
    }

    @Override // com.oplus.aiunit.vision.ztj
    @NotNull
    /* renamed from: timeout */
    public yhn getI() {
        return this.upstream.getI();
    }
}
