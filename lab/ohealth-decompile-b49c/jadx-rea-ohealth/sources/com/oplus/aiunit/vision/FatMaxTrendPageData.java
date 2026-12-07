package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/ii7;", "", "", "Lcom/oplus/aiunit/vision/ji7;", "chartPoints", "", "evaluateCurrentHr", "evaluateCompareHr", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ii7, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class FatMaxTrendPageData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FatMaxTrendPoint> chartPoints;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer evaluateCurrentHr;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer evaluateCompareHr;

    public FatMaxTrendPageData() {
        this(null, null, null, 7, null);
    }

    @NotNull
    public final List<FatMaxTrendPoint> a() {
        return this.chartPoints;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getEvaluateCompareHr() {
        return this.evaluateCompareHr;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Integer getEvaluateCurrentHr() {
        return this.evaluateCurrentHr;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FatMaxTrendPageData)) {
            return false;
        }
        FatMaxTrendPageData fatMaxTrendPageData = (FatMaxTrendPageData) other;
        return Intrinsics.areEqual(this.chartPoints, fatMaxTrendPageData.chartPoints) && Intrinsics.areEqual(this.evaluateCurrentHr, fatMaxTrendPageData.evaluateCurrentHr) && Intrinsics.areEqual(this.evaluateCompareHr, fatMaxTrendPageData.evaluateCompareHr);
    }

    public int hashCode() {
        int iHashCode = this.chartPoints.hashCode() * 31;
        Integer num = this.evaluateCurrentHr;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.evaluateCompareHr;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FatMaxTrendPageData(chartPoints=" + this.chartPoints + ", evaluateCurrentHr=" + this.evaluateCurrentHr + ", evaluateCompareHr=" + this.evaluateCompareHr + ")";
    }

    public FatMaxTrendPageData(@NotNull List<FatMaxTrendPoint> chartPoints, @Nullable Integer num, @Nullable Integer num2) {
        Intrinsics.checkNotNullParameter(chartPoints, "chartPoints");
        this.chartPoints = chartPoints;
        this.evaluateCurrentHr = num;
        this.evaluateCompareHr = num2;
    }

    public /* synthetic */ FatMaxTrendPageData(List list, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2);
    }
}
