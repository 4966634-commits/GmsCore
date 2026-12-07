package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\b\"\u0004\b\f\u0010\nR\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u0012\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/ai9;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "()I", "f", "(I)V", "curAvgHrv", "e", "beforeAvgHrv", "c", "d", CmcdData.STREAMING_FORMAT_HLS, "intervalLow", "g", "intervalHigh", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ai9 {

    /* renamed from: a, reason: from kotlin metadata */
    public int curAvgHrv;

    /* renamed from: b, reason: from kotlin metadata */
    public int beforeAvgHrv;

    /* renamed from: c, reason: from kotlin metadata */
    public int intervalLow;

    /* renamed from: d, reason: from kotlin metadata */
    public int intervalHigh;

    /* renamed from: a, reason: from getter */
    public final int getBeforeAvgHrv() {
        return this.beforeAvgHrv;
    }

    /* renamed from: b, reason: from getter */
    public final int getCurAvgHrv() {
        return this.curAvgHrv;
    }

    /* renamed from: c, reason: from getter */
    public final int getIntervalHigh() {
        return this.intervalHigh;
    }

    /* renamed from: d, reason: from getter */
    public final int getIntervalLow() {
        return this.intervalLow;
    }

    public final void e(int i) {
        this.beforeAvgHrv = i;
    }

    public final void f(int i) {
        this.curAvgHrv = i;
    }

    public final void g(int i) {
        this.intervalHigh = i;
    }

    public final void h(int i) {
        this.intervalLow = i;
    }
}
