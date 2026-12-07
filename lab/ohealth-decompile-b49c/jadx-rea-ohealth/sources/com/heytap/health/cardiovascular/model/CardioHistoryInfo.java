package com.heytap.health.cardiovascular.model;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003JI\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/cardiovascular/model/CardioHistoryInfo;", "", "ecgAbnormalHistoryList", "", "Lcom/heytap/health/cardiovascular/model/EcgHistoryInfo;", "restHeartRateHistoryList", "Lcom/heytap/health/cardiovascular/model/TimeToIntValueInfoWithBaseLine;", "pwvHistoryAvgList", "Lcom/heytap/health/cardiovascular/model/TimeToFloatValueInfo;", "sleepHeartRateHistoryList", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getEcgAbnormalHistoryList", "()Ljava/util/List;", "getRestHeartRateHistoryList", "getPwvHistoryAvgList", "getSleepHeartRateHistoryList", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class CardioHistoryInfo {
    public static final int $stable = 8;

    @NotNull
    private final List<EcgHistoryInfo> ecgAbnormalHistoryList;

    @NotNull
    private final List<TimeToFloatValueInfo> pwvHistoryAvgList;

    @NotNull
    private final List<TimeToIntValueInfoWithBaseLine> restHeartRateHistoryList;

    @NotNull
    private final List<TimeToIntValueInfoWithBaseLine> sleepHeartRateHistoryList;

    public CardioHistoryInfo() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardioHistoryInfo copy$default(CardioHistoryInfo cardioHistoryInfo, List list, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            list = cardioHistoryInfo.ecgAbnormalHistoryList;
        }
        if ((i & 2) != 0) {
            list2 = cardioHistoryInfo.restHeartRateHistoryList;
        }
        if ((i & 4) != 0) {
            list3 = cardioHistoryInfo.pwvHistoryAvgList;
        }
        if ((i & 8) != 0) {
            list4 = cardioHistoryInfo.sleepHeartRateHistoryList;
        }
        return cardioHistoryInfo.copy(list, list2, list3, list4);
    }

    @NotNull
    public final List<EcgHistoryInfo> component1() {
        return this.ecgAbnormalHistoryList;
    }

    @NotNull
    public final List<TimeToIntValueInfoWithBaseLine> component2() {
        return this.restHeartRateHistoryList;
    }

    @NotNull
    public final List<TimeToFloatValueInfo> component3() {
        return this.pwvHistoryAvgList;
    }

    @NotNull
    public final List<TimeToIntValueInfoWithBaseLine> component4() {
        return this.sleepHeartRateHistoryList;
    }

    @NotNull
    public final CardioHistoryInfo copy(@NotNull List<EcgHistoryInfo> ecgAbnormalHistoryList, @NotNull List<TimeToIntValueInfoWithBaseLine> restHeartRateHistoryList, @NotNull List<TimeToFloatValueInfo> pwvHistoryAvgList, @NotNull List<TimeToIntValueInfoWithBaseLine> sleepHeartRateHistoryList) {
        Intrinsics.checkNotNullParameter(ecgAbnormalHistoryList, "ecgAbnormalHistoryList");
        Intrinsics.checkNotNullParameter(restHeartRateHistoryList, "restHeartRateHistoryList");
        Intrinsics.checkNotNullParameter(pwvHistoryAvgList, "pwvHistoryAvgList");
        Intrinsics.checkNotNullParameter(sleepHeartRateHistoryList, "sleepHeartRateHistoryList");
        return new CardioHistoryInfo(ecgAbnormalHistoryList, restHeartRateHistoryList, pwvHistoryAvgList, sleepHeartRateHistoryList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardioHistoryInfo)) {
            return false;
        }
        CardioHistoryInfo cardioHistoryInfo = (CardioHistoryInfo) other;
        return Intrinsics.areEqual(this.ecgAbnormalHistoryList, cardioHistoryInfo.ecgAbnormalHistoryList) && Intrinsics.areEqual(this.restHeartRateHistoryList, cardioHistoryInfo.restHeartRateHistoryList) && Intrinsics.areEqual(this.pwvHistoryAvgList, cardioHistoryInfo.pwvHistoryAvgList) && Intrinsics.areEqual(this.sleepHeartRateHistoryList, cardioHistoryInfo.sleepHeartRateHistoryList);
    }

    @NotNull
    public final List<EcgHistoryInfo> getEcgAbnormalHistoryList() {
        return this.ecgAbnormalHistoryList;
    }

    @NotNull
    public final List<TimeToFloatValueInfo> getPwvHistoryAvgList() {
        return this.pwvHistoryAvgList;
    }

    @NotNull
    public final List<TimeToIntValueInfoWithBaseLine> getRestHeartRateHistoryList() {
        return this.restHeartRateHistoryList;
    }

    @NotNull
    public final List<TimeToIntValueInfoWithBaseLine> getSleepHeartRateHistoryList() {
        return this.sleepHeartRateHistoryList;
    }

    public int hashCode() {
        return (((((this.ecgAbnormalHistoryList.hashCode() * 31) + this.restHeartRateHistoryList.hashCode()) * 31) + this.pwvHistoryAvgList.hashCode()) * 31) + this.sleepHeartRateHistoryList.hashCode();
    }

    @NotNull
    public String toString() {
        return "CardioHistoryInfo(ecgAbnormalHistoryList=" + this.ecgAbnormalHistoryList + ", restHeartRateHistoryList=" + this.restHeartRateHistoryList + ", pwvHistoryAvgList=" + this.pwvHistoryAvgList + ", sleepHeartRateHistoryList=" + this.sleepHeartRateHistoryList + ")";
    }

    public CardioHistoryInfo(@NotNull List<EcgHistoryInfo> ecgAbnormalHistoryList, @NotNull List<TimeToIntValueInfoWithBaseLine> restHeartRateHistoryList, @NotNull List<TimeToFloatValueInfo> pwvHistoryAvgList, @NotNull List<TimeToIntValueInfoWithBaseLine> sleepHeartRateHistoryList) {
        Intrinsics.checkNotNullParameter(ecgAbnormalHistoryList, "ecgAbnormalHistoryList");
        Intrinsics.checkNotNullParameter(restHeartRateHistoryList, "restHeartRateHistoryList");
        Intrinsics.checkNotNullParameter(pwvHistoryAvgList, "pwvHistoryAvgList");
        Intrinsics.checkNotNullParameter(sleepHeartRateHistoryList, "sleepHeartRateHistoryList");
        this.ecgAbnormalHistoryList = ecgAbnormalHistoryList;
        this.restHeartRateHistoryList = restHeartRateHistoryList;
        this.pwvHistoryAvgList = pwvHistoryAvgList;
        this.sleepHeartRateHistoryList = sleepHeartRateHistoryList;
    }

    public /* synthetic */ CardioHistoryInfo(List list, List list2, List list3, List list4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? CollectionsKt.emptyList() : list3, (i & 8) != 0 ? CollectionsKt.emptyList() : list4);
    }
}
