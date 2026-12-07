package com.heytap.health.hrv.bean;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/hrv/bean/StressDayBean;", "", "<init>", "()V", "curMinTime", "", "getCurMinTime", "()J", "setCurMinTime", "(J)V", "curMaxTime", "getCurMaxTime", "setCurMaxTime", "chartDataList", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "getChartDataList", "()Ljava/util/List;", "setChartDataList", "(Ljava/util/List;)V", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class StressDayBean {
    public static final int $stable = 8;

    @NotNull
    private List<TimeStampedData> chartDataList = new ArrayList();
    private long curMaxTime;
    private long curMinTime;

    @NotNull
    public final List<TimeStampedData> getChartDataList() {
        return this.chartDataList;
    }

    public final long getCurMaxTime() {
        return this.curMaxTime;
    }

    public final long getCurMinTime() {
        return this.curMinTime;
    }

    public final void setChartDataList(@NotNull List<TimeStampedData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.chartDataList = list;
    }

    public final void setCurMaxTime(long j) {
        this.curMaxTime = j;
    }

    public final void setCurMinTime(long j) {
        this.curMinTime = j;
    }
}
