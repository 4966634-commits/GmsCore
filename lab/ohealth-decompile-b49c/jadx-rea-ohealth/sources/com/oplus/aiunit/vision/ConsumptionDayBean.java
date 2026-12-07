package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016\"\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/d04;", "", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "timeStampedDataList", "Lcom/heytap/databaseengine/model/SportDataStat;", "sportDataStatList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "b", "()Ljava/util/List;", "setTimeStampedDataList", "(Ljava/util/List;)V", "setSportDataStatList", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.d04, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ConsumptionDayBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public List<TimeStampedData> timeStampedDataList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public List<SportDataStat> sportDataStatList;

    /* JADX WARN: Multi-variable type inference failed */
    public ConsumptionDayBean() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    public final List<SportDataStat> a() {
        return this.sportDataStatList;
    }

    @NotNull
    public final List<TimeStampedData> b() {
        return this.timeStampedDataList;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsumptionDayBean)) {
            return false;
        }
        ConsumptionDayBean consumptionDayBean = (ConsumptionDayBean) other;
        return Intrinsics.areEqual(this.timeStampedDataList, consumptionDayBean.timeStampedDataList) && Intrinsics.areEqual(this.sportDataStatList, consumptionDayBean.sportDataStatList);
    }

    public int hashCode() {
        return (this.timeStampedDataList.hashCode() * 31) + this.sportDataStatList.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConsumptionDayBean(timeStampedDataList=" + this.timeStampedDataList + ", sportDataStatList=" + this.sportDataStatList + ")";
    }

    public ConsumptionDayBean(@NotNull List<TimeStampedData> timeStampedDataList, @NotNull List<SportDataStat> sportDataStatList) {
        Intrinsics.checkNotNullParameter(timeStampedDataList, "timeStampedDataList");
        Intrinsics.checkNotNullParameter(sportDataStatList, "sportDataStatList");
        this.timeStampedDataList = timeStampedDataList;
        this.sportDataStatList = sportDataStatList;
    }

    public /* synthetic */ ConsumptionDayBean(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : list, (i & 2) != 0 ? new ArrayList() : list2);
    }
}
