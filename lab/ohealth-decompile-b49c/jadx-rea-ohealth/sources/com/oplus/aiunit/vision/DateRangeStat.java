package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001d¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/a55;", "", "Lcom/oplus/aiunit/vision/zdl;", "beforeAvgStat", "curAvgStat", "", "beforeStatList", "afterStatList", "<init>", "(Lcom/oplus/aiunit/vision/zdl;Lcom/oplus/aiunit/vision/zdl;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/zdl;", "getBeforeAvgStat", "()Lcom/oplus/aiunit/vision/zdl;", "b", "getCurAvgStat", "c", "Ljava/util/List;", "getBeforeStatList", "()Ljava/util/List;", "d", "getAfterStatList", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.a55, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class DateRangeStat {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final StepStat beforeAvgStat;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final StepStat curAvgStat;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<StepStat> beforeStatList;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<StepStat> afterStatList;

    public DateRangeStat(@NotNull StepStat beforeAvgStat, @NotNull StepStat curAvgStat, @NotNull List<StepStat> beforeStatList, @NotNull List<StepStat> afterStatList) {
        Intrinsics.checkNotNullParameter(beforeAvgStat, "beforeAvgStat");
        Intrinsics.checkNotNullParameter(curAvgStat, "curAvgStat");
        Intrinsics.checkNotNullParameter(beforeStatList, "beforeStatList");
        Intrinsics.checkNotNullParameter(afterStatList, "afterStatList");
        this.beforeAvgStat = beforeAvgStat;
        this.curAvgStat = curAvgStat;
        this.beforeStatList = beforeStatList;
        this.afterStatList = afterStatList;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateRangeStat)) {
            return false;
        }
        DateRangeStat dateRangeStat = (DateRangeStat) other;
        return Intrinsics.areEqual(this.beforeAvgStat, dateRangeStat.beforeAvgStat) && Intrinsics.areEqual(this.curAvgStat, dateRangeStat.curAvgStat) && Intrinsics.areEqual(this.beforeStatList, dateRangeStat.beforeStatList) && Intrinsics.areEqual(this.afterStatList, dateRangeStat.afterStatList);
    }

    public int hashCode() {
        return (((((this.beforeAvgStat.hashCode() * 31) + this.curAvgStat.hashCode()) * 31) + this.beforeStatList.hashCode()) * 31) + this.afterStatList.hashCode();
    }

    @NotNull
    public String toString() {
        return "DateRangeStat(beforeAvgStat=" + this.beforeAvgStat + ", curAvgStat=" + this.curAvgStat + ", beforeStatList=" + this.beforeStatList + ", afterStatList=" + this.afterStatList + ")";
    }
}
