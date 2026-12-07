package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.health.core.widget.charts.data.SleepBarData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BK\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fB/\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u0010R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b \u0010\"\"\u0004\b#\u0010$R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010!\u001a\u0004\b\u0011\u0010\"\"\u0004\b%\u0010$R\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010!\u001a\u0004\b\u001a\u0010\"\"\u0004\b&\u0010$R\"\u0010\r\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010!\u001a\u0004\b\u0017\u0010\"\"\u0004\b(\u0010$R\"\u0010.\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010*\u001a\u0004\b'\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/kwi;", "", "", "Lcom/heytap/health/core/widget/charts/data/SleepBarData;", "dataList", "Lcom/heytap/databaseengine/model/SleepDataStat;", "sleepDataStatList", "", "isShowNullChart", "", "chartStartTime", "chartEndTime", "chartLowestVisibleTime", "chartHighestVisibleTime", "<init>", "(Ljava/util/List;Ljava/util/List;ZJJJJ)V", "(Ljava/util/List;ZJJ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "e", "()Ljava/util/List;", "setDataList", "(Ljava/util/List;)V", "b", "f", "setSleepDataStatList", "c", "Z", CmcdData.STREAMING_FORMAT_HLS, "()Z", "setShowNullChart", "(Z)V", "d", "J", "()J", "setChartStartTime", "(J)V", "setChartEndTime", "setChartLowestVisibleTime", "g", "setChartHighestVisibleTime", "", "I", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(I)V", "validLastDataIndex", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class kwi {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public List<? extends SleepBarData> dataList;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public List<? extends SleepDataStat> sleepDataStatList;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean isShowNullChart;

    /* renamed from: d, reason: from kotlin metadata */
    public long chartStartTime;

    /* renamed from: e, reason: from kotlin metadata */
    public long chartEndTime;

    /* renamed from: f, reason: from kotlin metadata */
    public long chartLowestVisibleTime;

    /* renamed from: g, reason: from kotlin metadata */
    public long chartHighestVisibleTime;

    /* renamed from: h, reason: from kotlin metadata */
    public int validLastDataIndex;

    public kwi(@NotNull List<? extends SleepBarData> dataList, @NotNull List<? extends SleepDataStat> sleepDataStatList, boolean z, long j, long j2, long j3, long j4) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(sleepDataStatList, "sleepDataStatList");
        this.dataList = dataList;
        this.sleepDataStatList = sleepDataStatList;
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
    public final List<SleepBarData> e() {
        return this.dataList;
    }

    @NotNull
    public final List<SleepDataStat> f() {
        return this.sleepDataStatList;
    }

    /* renamed from: g, reason: from getter */
    public final int getValidLastDataIndex() {
        return this.validLastDataIndex;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getIsShowNullChart() {
        return this.isShowNullChart;
    }

    public final void i(int i) {
        this.validLastDataIndex = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public kwi(@NotNull List<? extends SleepBarData> dataList, boolean z, long j, long j2) {
        this(dataList, new ArrayList(), z, j, j2, 0L, 0L);
        Intrinsics.checkNotNullParameter(dataList, "dataList");
    }
}
