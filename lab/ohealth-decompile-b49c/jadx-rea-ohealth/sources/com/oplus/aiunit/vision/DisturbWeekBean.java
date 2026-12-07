package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.sleep.disturb.bean.DisturbBarData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/lf6;", "", "", "chartStartTime", "", "showEmptyChart", "", "Lcom/heytap/health/sleep/disturb/bean/DisturbBarData;", "barDataList", "<init>", "(JZLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "Z", "c", "()Z", "Ljava/util/List;", "()Ljava/util/List;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.lf6, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class DisturbWeekBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long chartStartTime;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean showEmptyChart;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<DisturbBarData> barDataList;

    /* JADX WARN: Multi-variable type inference failed */
    public DisturbWeekBean(long j, boolean z, @NotNull List<? extends DisturbBarData> barDataList) {
        Intrinsics.checkNotNullParameter(barDataList, "barDataList");
        this.chartStartTime = j;
        this.showEmptyChart = z;
        this.barDataList = barDataList;
    }

    @NotNull
    public final List<DisturbBarData> a() {
        return this.barDataList;
    }

    /* renamed from: b, reason: from getter */
    public final long getChartStartTime() {
        return this.chartStartTime;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShowEmptyChart() {
        return this.showEmptyChart;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisturbWeekBean)) {
            return false;
        }
        DisturbWeekBean disturbWeekBean = (DisturbWeekBean) other;
        return this.chartStartTime == disturbWeekBean.chartStartTime && this.showEmptyChart == disturbWeekBean.showEmptyChart && Intrinsics.areEqual(this.barDataList, disturbWeekBean.barDataList);
    }

    public int hashCode() {
        return (((Long.hashCode(this.chartStartTime) * 31) + Boolean.hashCode(this.showEmptyChart)) * 31) + this.barDataList.hashCode();
    }

    @NotNull
    public String toString() {
        return "DisturbWeekBean(chartStartTime=" + this.chartStartTime + ", showEmptyChart=" + this.showEmptyChart + ", barDataList=" + this.barDataList + ")";
    }
}
