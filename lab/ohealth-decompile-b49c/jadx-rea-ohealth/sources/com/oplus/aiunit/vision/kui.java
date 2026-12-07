package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.data.SleepUnitData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.sleep.bean.SleepDayBean;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0007\u001a\u0004\b\u0006\u0010\tR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\tR$\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u0011\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/kui;", "", "<init>", "()V", "Ljava/util/ArrayList;", "Lcom/heytap/health/core/widget/charts/data/SleepUnitData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/ArrayList;", "b", "()Ljava/util/ArrayList;", "sleepDataList", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "heartRateDataList", "c", "e", "spo2DataList", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "d", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "()Lcom/heytap/health/sleep/bean/SleepDayBean;", "f", "(Lcom/heytap/health/sleep/bean/SleepDayBean;)V", "sleepDayData", "Lcom/oplus/aiunit/vision/kui$a;", "sleepIntervalTimeList", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class kui {

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public SleepDayBean sleepDayData;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<SleepUnitData> sleepDataList = new ArrayList<>();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<TimeStampedData> heartRateDataList = new ArrayList<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<TimeStampedData> spo2DataList = new ArrayList<>();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<SleepIntervalTimeBean> sleepIntervalTimeList = new ArrayList<>();

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014\"\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/kui$a;", "", "", "startTime", "endTime", "<init>", "(JJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "setStartTime", "(J)V", "setEndTime", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.kui$a, reason: from toString */
    public static final /* data */ class SleepIntervalTimeBean {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public long startTime;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public long endTime;

        public SleepIntervalTimeBean(long j, long j2) {
            this.startTime = j;
            this.endTime = j2;
        }

        /* renamed from: a, reason: from getter */
        public final long getEndTime() {
            return this.endTime;
        }

        /* renamed from: b, reason: from getter */
        public final long getStartTime() {
            return this.startTime;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SleepIntervalTimeBean)) {
                return false;
            }
            SleepIntervalTimeBean sleepIntervalTimeBean = (SleepIntervalTimeBean) other;
            return this.startTime == sleepIntervalTimeBean.startTime && this.endTime == sleepIntervalTimeBean.endTime;
        }

        public int hashCode() {
            return (Long.hashCode(this.startTime) * 31) + Long.hashCode(this.endTime);
        }

        @NotNull
        public String toString() {
            return "SleepIntervalTimeBean(startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
        }
    }

    @NotNull
    public final ArrayList<TimeStampedData> a() {
        return this.heartRateDataList;
    }

    @NotNull
    public final ArrayList<SleepUnitData> b() {
        return this.sleepDataList;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final SleepDayBean getSleepDayData() {
        return this.sleepDayData;
    }

    @NotNull
    public final ArrayList<SleepIntervalTimeBean> d() {
        return this.sleepIntervalTimeList;
    }

    @NotNull
    public final ArrayList<TimeStampedData> e() {
        return this.spo2DataList;
    }

    public final void f(@Nullable SleepDayBean sleepDayBean) {
        this.sleepDayData = sleepDayBean;
    }
}
