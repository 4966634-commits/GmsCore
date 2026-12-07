package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.core.widget.charts.data.SnoreLevelData;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\nR\"\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\nR\"\u0010\u001c\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001f\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\"\u0010!\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u000f\u0010\u0019\"\u0004\b \u0010\u001bR*\u0010(\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010$\u001a\u0004\b\u0005\u0010%\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/npj;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", CmcdData.STREAMING_FORMAT_HLS, "()J", TtmlNode.TAG_P, "(J)V", "startTime", "b", "j", "endTime", "c", "e", CmcdData.OBJECT_TYPE_MANIFEST, "lastWeekStartTime", "d", CmcdData.STREAM_TYPE_LIVE, "lastWeekEndTime", "", "I", "f", "()I", "n", "(I)V", "leftIndex", "g", "o", "rightIndex", "k", "lastRangeLeftIndex", "", "Lcom/heytap/health/core/widget/charts/data/SnoreLevelData;", "Ljava/util/List;", "()Ljava/util/List;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;)V", "dataList", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class npj {

    /* renamed from: a, reason: from kotlin metadata */
    public long startTime;

    /* renamed from: b, reason: from kotlin metadata */
    public long endTime;

    /* renamed from: c, reason: from kotlin metadata */
    public long lastWeekStartTime;

    /* renamed from: d, reason: from kotlin metadata */
    public long lastWeekEndTime;

    /* renamed from: e, reason: from kotlin metadata */
    public int leftIndex;

    /* renamed from: f, reason: from kotlin metadata */
    public int rightIndex;

    /* renamed from: g, reason: from kotlin metadata */
    public int lastRangeLeftIndex;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public List<SnoreLevelData> dataList;

    @Nullable
    public final List<SnoreLevelData> a() {
        return this.dataList;
    }

    /* renamed from: b, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* renamed from: c, reason: from getter */
    public final int getLastRangeLeftIndex() {
        return this.lastRangeLeftIndex;
    }

    /* renamed from: d, reason: from getter */
    public final long getLastWeekEndTime() {
        return this.lastWeekEndTime;
    }

    /* renamed from: e, reason: from getter */
    public final long getLastWeekStartTime() {
        return this.lastWeekStartTime;
    }

    /* renamed from: f, reason: from getter */
    public final int getLeftIndex() {
        return this.leftIndex;
    }

    /* renamed from: g, reason: from getter */
    public final int getRightIndex() {
        return this.rightIndex;
    }

    /* renamed from: h, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    public final void i(@Nullable List<SnoreLevelData> list) {
        this.dataList = list;
    }

    public final void j(long j) {
        this.endTime = j;
    }

    public final void k(int i) {
        this.lastRangeLeftIndex = i;
    }

    public final void l(long j) {
        this.lastWeekEndTime = j;
    }

    public final void m(long j) {
        this.lastWeekStartTime = j;
    }

    public final void n(int i) {
        this.leftIndex = i;
    }

    public final void o(int i) {
        this.rightIndex = i;
    }

    public final void p(long j) {
        this.startTime = j;
    }
}
