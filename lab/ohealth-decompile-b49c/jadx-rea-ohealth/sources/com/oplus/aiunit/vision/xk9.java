package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0017\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\"\u0010\u001b\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\"\u0010\u001d\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\"\u0010\u001f\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\"\u0010\"\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u000e\u001a\u0004\b\r\u0010\u0010\"\u0004\b!\u0010\u0012R$\u0010'\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010$\u001a\u0004\b\u0005\u0010%\"\u0004\b \u0010&¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/xk9;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "f", "()Z", "n", "(Z)V", "isNoData", "", "b", "I", "getMinValue", "()I", CmcdData.OBJECT_TYPE_MANIFEST, "(I)V", "minValue", "c", "getMaxValue", "k", "maxValue", "d", "e", CmcdData.STREAM_TYPE_LIVE, "minAvgValue", "j", "maxAvgValue", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "intervalLow", "g", CmcdData.STREAMING_FORMAT_HLS, "intervalHigh", "Lcom/oplus/aiunit/vision/ai9;", "Lcom/oplus/aiunit/vision/ai9;", "()Lcom/oplus/aiunit/vision/ai9;", "(Lcom/oplus/aiunit/vision/ai9;)V", "hrvAnalyzeDataBean", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class xk9 {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean isNoData = true;

    /* renamed from: b, reason: from kotlin metadata */
    public int minValue;

    /* renamed from: c, reason: from kotlin metadata */
    public int maxValue;

    /* renamed from: d, reason: from kotlin metadata */
    public int minAvgValue;

    /* renamed from: e, reason: from kotlin metadata */
    public int maxAvgValue;

    /* renamed from: f, reason: from kotlin metadata */
    public int intervalLow;

    /* renamed from: g, reason: from kotlin metadata */
    public int intervalHigh;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public ai9 hrvAnalyzeDataBean;

    @Nullable
    /* renamed from: a, reason: from getter */
    public final ai9 getHrvAnalyzeDataBean() {
        return this.hrvAnalyzeDataBean;
    }

    /* renamed from: b, reason: from getter */
    public final int getIntervalHigh() {
        return this.intervalHigh;
    }

    /* renamed from: c, reason: from getter */
    public final int getIntervalLow() {
        return this.intervalLow;
    }

    /* renamed from: d, reason: from getter */
    public final int getMaxAvgValue() {
        return this.maxAvgValue;
    }

    /* renamed from: e, reason: from getter */
    public final int getMinAvgValue() {
        return this.minAvgValue;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsNoData() {
        return this.isNoData;
    }

    public final void g(@Nullable ai9 ai9Var) {
        this.hrvAnalyzeDataBean = ai9Var;
    }

    public final void h(int i) {
        this.intervalHigh = i;
    }

    public final void i(int i) {
        this.intervalLow = i;
    }

    public final void j(int i) {
        this.maxAvgValue = i;
    }

    public final void k(int i) {
        this.maxValue = i;
    }

    public final void l(int i) {
        this.minAvgValue = i;
    }

    public final void m(int i) {
        this.minValue = i;
    }

    public final void n(boolean z) {
        this.isNoData = z;
    }
}
