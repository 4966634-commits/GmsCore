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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001c\u0010\fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/qh9;", "", "Lcom/oplus/aiunit/vision/m89;", "beforeStat", "afterStat", "", "Lcom/oplus/aiunit/vision/q49;", "beforeDataList", "afterDataList", "<init>", "(Lcom/oplus/aiunit/vision/m89;Lcom/oplus/aiunit/vision/m89;Ljava/util/List;Ljava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/m89;", "b", "c", "()Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/m89;", "g", "e", "Ljava/util/List;", "f", "d", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.qh9, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class HrDateRangeStat {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final HeartRateStat beforeStat;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final HeartRateStat afterStat;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<q49> beforeDataList;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<q49> afterDataList;

    /* JADX WARN: Multi-variable type inference failed */
    public HrDateRangeStat(@NotNull HeartRateStat beforeStat, @NotNull HeartRateStat afterStat, @NotNull List<? extends q49> beforeDataList, @NotNull List<? extends q49> afterDataList) {
        Intrinsics.checkNotNullParameter(beforeStat, "beforeStat");
        Intrinsics.checkNotNullParameter(afterStat, "afterStat");
        Intrinsics.checkNotNullParameter(beforeDataList, "beforeDataList");
        Intrinsics.checkNotNullParameter(afterDataList, "afterDataList");
        this.beforeStat = beforeStat;
        this.afterStat = afterStat;
        this.beforeDataList = beforeDataList;
        this.afterDataList = afterDataList;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final HeartRateStat getBeforeStat() {
        return this.beforeStat;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final HeartRateStat getAfterStat() {
        return this.afterStat;
    }

    @NotNull
    public final List<q49> c() {
        return this.afterDataList;
    }

    @NotNull
    public final List<q49> d() {
        return this.afterDataList;
    }

    @NotNull
    public final HeartRateStat e() {
        return this.afterStat;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HrDateRangeStat)) {
            return false;
        }
        HrDateRangeStat hrDateRangeStat = (HrDateRangeStat) other;
        return Intrinsics.areEqual(this.beforeStat, hrDateRangeStat.beforeStat) && Intrinsics.areEqual(this.afterStat, hrDateRangeStat.afterStat) && Intrinsics.areEqual(this.beforeDataList, hrDateRangeStat.beforeDataList) && Intrinsics.areEqual(this.afterDataList, hrDateRangeStat.afterDataList);
    }

    @NotNull
    public final List<q49> f() {
        return this.beforeDataList;
    }

    @NotNull
    public final HeartRateStat g() {
        return this.beforeStat;
    }

    public int hashCode() {
        return (((((this.beforeStat.hashCode() * 31) + this.afterStat.hashCode()) * 31) + this.beforeDataList.hashCode()) * 31) + this.afterDataList.hashCode();
    }

    @NotNull
    public String toString() {
        return "HrDateRangeStat(beforeStat=" + this.beforeStat + ", afterStat=" + this.afterStat + ", beforeDataList=" + this.beforeDataList + ", afterDataList=" + this.afterDataList + ")";
    }
}
