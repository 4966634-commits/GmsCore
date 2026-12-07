package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BY\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011B=\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0012R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010%\u001a\u0004\b\u001f\u0010&\"\u0004\b'\u0010(R\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010%\u001a\u0004\b\u0013\u0010&\"\u0004\b)\u0010(R\"\u0010\u000e\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010%\u001a\u0004\b\u001c\u0010&\"\u0004\b*\u0010(R\"\u0010\u000f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b\u0019\u0010&\"\u0004\b,\u0010(R\"\u00102\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010.\u001a\u0004\b+\u0010/\"\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/oplus/aiunit/vision/mi9;", "", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "lineList", "Lcom/heytap/health/core/widget/charts/data/TimeStampedCandleData;", "dataList", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "hrvStatList", "", "isShowNullChart", "", "chartStartTime", "chartEndTime", "chartLowestVisibleTime", "chartHighestVisibleTime", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;ZJJJJ)V", "(Ljava/util/List;Ljava/util/List;ZJJ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "g", "()Ljava/util/List;", "setLineList", "(Ljava/util/List;)V", "b", "e", "setDataList", "c", "f", "setHrvStatList", "d", "Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "setShowNullChart", "(Z)V", "J", "()J", "setChartStartTime", "(J)V", "setChartEndTime", "setChartLowestVisibleTime", CmcdData.STREAMING_FORMAT_HLS, "setChartHighestVisibleTime", "", "I", "()I", "j", "(I)V", "validLastDataIndex", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class mi9 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public List<? extends TimeStampedData> lineList;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public List<TimeStampedCandleData> dataList;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public List<PhysicalMentalStat> hrvStatList;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isShowNullChart;

    /* renamed from: e, reason: from kotlin metadata */
    public long chartStartTime;

    /* renamed from: f, reason: from kotlin metadata */
    public long chartEndTime;

    /* renamed from: g, reason: from kotlin metadata */
    public long chartLowestVisibleTime;

    /* renamed from: h, reason: from kotlin metadata */
    public long chartHighestVisibleTime;

    /* renamed from: i, reason: from kotlin metadata */
    public int validLastDataIndex;

    public mi9(@NotNull List<? extends TimeStampedData> lineList, @NotNull List<TimeStampedCandleData> dataList, @NotNull List<PhysicalMentalStat> hrvStatList, boolean z, long j, long j2, long j3, long j4) {
        Intrinsics.checkNotNullParameter(lineList, "lineList");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(hrvStatList, "hrvStatList");
        this.lineList = lineList;
        this.dataList = dataList;
        this.hrvStatList = hrvStatList;
        this.isShowNullChart = z;
        this.chartStartTime = j;
        this.chartEndTime = j2;
        this.chartLowestVisibleTime = j3;
        this.chartHighestVisibleTime = j4;
    }

    /* renamed from: a, reason: from getter */
    public final long getChartEndTime() {
        return this.chartEndTime;
    }

    /* renamed from: b, reason: from getter */
    public final long getChartHighestVisibleTime() {
        return this.chartHighestVisibleTime;
    }

    /* renamed from: c, reason: from getter */
    public final long getChartLowestVisibleTime() {
        return this.chartLowestVisibleTime;
    }

    /* renamed from: d, reason: from getter */
    public final long getChartStartTime() {
        return this.chartStartTime;
    }

    @NotNull
    public final List<TimeStampedCandleData> e() {
        return this.dataList;
    }

    @NotNull
    public final List<PhysicalMentalStat> f() {
        return this.hrvStatList;
    }

    @NotNull
    public final List<TimeStampedData> g() {
        return this.lineList;
    }

    /* renamed from: h, reason: from getter */
    public final int getValidLastDataIndex() {
        return this.validLastDataIndex;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsShowNullChart() {
        return this.isShowNullChart;
    }

    public final void j(int i) {
        this.validLastDataIndex = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mi9(@NotNull List<? extends TimeStampedData> lineList, @NotNull List<TimeStampedCandleData> dataList, boolean z, long j, long j2) {
        this(lineList, dataList, new ArrayList(), z, j, j2, 0L, 0L);
        Intrinsics.checkNotNullParameter(lineList, "lineList");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
    }
}
