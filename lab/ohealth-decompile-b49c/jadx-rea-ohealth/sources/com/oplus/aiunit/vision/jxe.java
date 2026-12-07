package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b$\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0015R$\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010\"\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001eR$\u0010%\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u001eR$\u0010(\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001eR$\u0010+\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010\u001eR$\u0010.\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b,\u0010\u001c\u001a\u0004\b-\u0010\u001eR$\u00101\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u0010\u001c\u001a\u0004\b0\u0010\u001eR$\u00104\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b2\u0010\u001c\u001a\u0004\b3\u0010\u001eR$\u00107\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b5\u0010\u001c\u001a\u0004\b6\u0010\u001e¨\u00068"}, d2 = {"Lcom/oplus/aiunit/vision/jxe;", "", "<init>", "()V", "", "overlayMs", "pumpMs", "captureMs", "atomicMs", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJJJ)V", "writeMs", "b", "(J)V", "", "exported", "", "c", "(I)Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicLong;", "Ljava/util/concurrent/atomic/AtomicLong;", "writeTotalMs", "value", "I", "getFrameSamples", "()I", "frameSamples", "J", "getOverlayTotalMs", "()J", "overlayTotalMs", "d", "getPumpTotalMs", "pumpTotalMs", "e", "getCaptureTotalMs", "captureTotalMs", "f", "getAtomicTotalMs", "atomicTotalMs", "g", "getMaxOverlayMs", "maxOverlayMs", CmcdData.STREAMING_FORMAT_HLS, "getMaxPumpMs", "maxPumpMs", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getMaxCaptureMs", "maxCaptureMs", "j", "getMaxAtomicMs", "maxAtomicMs", "k", "getMaxWriteMs", "maxWriteMs", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class jxe {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong writeTotalMs = new AtomicLong(0);

    /* renamed from: b, reason: from kotlin metadata */
    public int frameSamples;

    /* renamed from: c, reason: from kotlin metadata */
    public long overlayTotalMs;

    /* renamed from: d, reason: from kotlin metadata */
    public long pumpTotalMs;

    /* renamed from: e, reason: from kotlin metadata */
    public long captureTotalMs;

    /* renamed from: f, reason: from kotlin metadata */
    public long atomicTotalMs;

    /* renamed from: g, reason: from kotlin metadata */
    public long maxOverlayMs;

    /* renamed from: h, reason: from kotlin metadata */
    public long maxPumpMs;

    /* renamed from: i, reason: from kotlin metadata */
    public long maxCaptureMs;

    /* renamed from: j, reason: from kotlin metadata */
    public long maxAtomicMs;

    /* renamed from: k, reason: from kotlin metadata */
    public long maxWriteMs;

    public final void a(long overlayMs, long pumpMs, long captureMs, long atomicMs) {
        this.frameSamples++;
        this.overlayTotalMs += overlayMs;
        this.pumpTotalMs += pumpMs;
        this.captureTotalMs += captureMs;
        this.atomicTotalMs += atomicMs;
        this.maxOverlayMs = Math.max(this.maxOverlayMs, overlayMs);
        this.maxPumpMs = Math.max(this.maxPumpMs, pumpMs);
        this.maxCaptureMs = Math.max(this.maxCaptureMs, captureMs);
        this.maxAtomicMs = Math.max(this.maxAtomicMs, atomicMs);
    }

    public final void b(long writeMs) {
        this.writeTotalMs.addAndGet(writeMs);
        this.maxWriteMs = Math.max(this.maxWriteMs, writeMs);
    }

    @NotNull
    public final String c(int exported) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(this.frameSamples, 1);
        long j = this.writeTotalMs.get();
        StringBuilder sb = new StringBuilder();
        sb.append("timingFrames=" + this.frameSamples + " exported=" + exported + " ");
        long j2 = (long) iCoerceAtLeast;
        long j3 = this.overlayTotalMs / j2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("overlayMs=");
        sb2.append(j3);
        sb.append(sb2.toString());
        sb.append("/" + this.maxOverlayMs + " ");
        sb.append("pumpMs=" + (this.pumpTotalMs / j2));
        sb.append("/" + this.maxPumpMs + " ");
        sb.append("captureMs=" + (this.captureTotalMs / j2));
        sb.append("/" + this.maxCaptureMs + " ");
        long j4 = this.atomicTotalMs;
        if (j4 > 0) {
            sb.append("atomicMs=" + (j4 / j2));
            sb.append("/" + this.maxAtomicMs + " ");
        }
        sb.append("writeMs=" + (exported > 0 ? j / exported : 0L));
        sb.append("/" + this.maxWriteMs);
        return sb.toString();
    }
}
