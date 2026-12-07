package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\"\u0010\u0014\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u000bR\"\u0010\u0018\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR\"\u0010\u001b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000bR\"\u0010\u001d\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\r\u0010\t\"\u0004\b\u001c\u0010\u000bR\"\u0010\u001f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0007\u001a\u0004\b\u0011\u0010\t\"\u0004\b\u001e\u0010\u000bR\"\u0010!\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0007\u001a\u0004\b\u0015\u0010\t\"\u0004\b \u0010\u000b¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/ofj;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "I", CmcdData.STREAMING_FORMAT_HLS, "()I", "setTotalSleepAverageTime", "(I)V", "totalSleepAverageTime", "b", "e", "j", "totalDeepSleepAverageTime", "c", "f", "k", "totalLightSleepAverageTime", "d", "g", CmcdData.STREAM_TYPE_LIVE, "totalRemSleepAverageTime", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_MANIFEST, "totalWakeSleepAverageTime", "setDeepSleepScale", "deepSleepScale", "setLightSleepScale", "lightSleepScale", "setRemSleepScale", "remSleepScale", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ofj {

    /* renamed from: a, reason: from kotlin metadata */
    public int totalSleepAverageTime;

    /* renamed from: b, reason: from kotlin metadata */
    public int totalDeepSleepAverageTime;

    /* renamed from: c, reason: from kotlin metadata */
    public int totalLightSleepAverageTime;

    /* renamed from: d, reason: from kotlin metadata */
    public int totalRemSleepAverageTime;

    /* renamed from: e, reason: from kotlin metadata */
    public int totalWakeSleepAverageTime;

    /* renamed from: f, reason: from kotlin metadata */
    public int deepSleepScale;

    /* renamed from: g, reason: from kotlin metadata */
    public int lightSleepScale;

    /* renamed from: h, reason: from kotlin metadata */
    public int remSleepScale;

    public final void a() {
        int i = this.totalDeepSleepAverageTime;
        int i2 = this.totalLightSleepAverageTime + i + this.totalRemSleepAverageTime;
        this.totalSleepAverageTime = i2;
        if (i2 > 0) {
            if (i > 0) {
                this.deepSleepScale = (int) Math.ceil((i * 100.0f) / i2);
            }
            if (this.totalRemSleepAverageTime > 0) {
                this.remSleepScale = (int) Math.ceil((r0 * 100.0f) / this.totalSleepAverageTime);
            }
        }
        this.lightSleepScale = (100 - this.deepSleepScale) - this.remSleepScale;
    }

    /* renamed from: b, reason: from getter */
    public final int getDeepSleepScale() {
        return this.deepSleepScale;
    }

    /* renamed from: c, reason: from getter */
    public final int getLightSleepScale() {
        return this.lightSleepScale;
    }

    /* renamed from: d, reason: from getter */
    public final int getRemSleepScale() {
        return this.remSleepScale;
    }

    /* renamed from: e, reason: from getter */
    public final int getTotalDeepSleepAverageTime() {
        return this.totalDeepSleepAverageTime;
    }

    /* renamed from: f, reason: from getter */
    public final int getTotalLightSleepAverageTime() {
        return this.totalLightSleepAverageTime;
    }

    /* renamed from: g, reason: from getter */
    public final int getTotalRemSleepAverageTime() {
        return this.totalRemSleepAverageTime;
    }

    /* renamed from: h, reason: from getter */
    public final int getTotalSleepAverageTime() {
        return this.totalSleepAverageTime;
    }

    /* renamed from: i, reason: from getter */
    public final int getTotalWakeSleepAverageTime() {
        return this.totalWakeSleepAverageTime;
    }

    public final void j(int i) {
        this.totalDeepSleepAverageTime = i;
    }

    public final void k(int i) {
        this.totalLightSleepAverageTime = i;
    }

    public final void l(int i) {
        this.totalRemSleepAverageTime = i;
    }

    public final void m(int i) {
        this.totalWakeSleepAverageTime = i;
    }
}
