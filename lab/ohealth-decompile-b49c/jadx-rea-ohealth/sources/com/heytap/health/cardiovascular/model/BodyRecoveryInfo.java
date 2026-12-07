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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J*\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/cardiovascular/model/BodyRecoveryInfo;", "", "state", "", "percentList", "", "Lcom/heytap/health/cardiovascular/model/TimeToIntValueInfo;", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "getState", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPercentList", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lcom/heytap/health/cardiovascular/model/BodyRecoveryInfo;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class BodyRecoveryInfo {
    public static final int $stable = 8;

    @NotNull
    private final List<TimeToIntValueInfo> percentList;

    @Nullable
    private final Integer state;

    /* JADX WARN: Multi-variable type inference failed */
    public BodyRecoveryInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BodyRecoveryInfo copy$default(BodyRecoveryInfo bodyRecoveryInfo, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = bodyRecoveryInfo.state;
        }
        if ((i & 2) != 0) {
            list = bodyRecoveryInfo.percentList;
        }
        return bodyRecoveryInfo.copy(num, list);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getState() {
        return this.state;
    }

    @NotNull
    public final List<TimeToIntValueInfo> component2() {
        return this.percentList;
    }

    @NotNull
    public final BodyRecoveryInfo copy(@Nullable Integer state, @NotNull List<TimeToIntValueInfo> percentList) {
        Intrinsics.checkNotNullParameter(percentList, "percentList");
        return new BodyRecoveryInfo(state, percentList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BodyRecoveryInfo)) {
            return false;
        }
        BodyRecoveryInfo bodyRecoveryInfo = (BodyRecoveryInfo) other;
        return Intrinsics.areEqual(this.state, bodyRecoveryInfo.state) && Intrinsics.areEqual(this.percentList, bodyRecoveryInfo.percentList);
    }

    @NotNull
    public final List<TimeToIntValueInfo> getPercentList() {
        return this.percentList;
    }

    @Nullable
    public final Integer getState() {
        return this.state;
    }

    public int hashCode() {
        Integer num = this.state;
        return ((num == null ? 0 : num.hashCode()) * 31) + this.percentList.hashCode();
    }

    @NotNull
    public String toString() {
        return "BodyRecoveryInfo(state=" + this.state + ", percentList=" + this.percentList + ")";
    }

    public BodyRecoveryInfo(@Nullable Integer num, @NotNull List<TimeToIntValueInfo> percentList) {
        Intrinsics.checkNotNullParameter(percentList, "percentList");
        this.state = num;
        this.percentList = percentList;
    }

    public /* synthetic */ BodyRecoveryInfo(Integer num, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
