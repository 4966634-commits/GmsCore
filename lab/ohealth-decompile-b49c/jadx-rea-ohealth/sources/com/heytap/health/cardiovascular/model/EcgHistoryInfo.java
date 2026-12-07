package com.heytap.health.cardiovascular.model;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/cardiovascular/model/EcgHistoryInfo;", "", "ecgResult", "", "stateList", "", "Lcom/heytap/health/cardiovascular/model/TimeToIntValueInfo;", "<init>", "(ILjava/util/List;)V", "getEcgResult", "()I", "getStateList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class EcgHistoryInfo {
    public static final int $stable = 8;
    private final int ecgResult;

    @NotNull
    private final List<TimeToIntValueInfo> stateList;

    public EcgHistoryInfo(int i, @NotNull List<TimeToIntValueInfo> stateList) {
        Intrinsics.checkNotNullParameter(stateList, "stateList");
        this.ecgResult = i;
        this.stateList = stateList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EcgHistoryInfo copy$default(EcgHistoryInfo ecgHistoryInfo, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = ecgHistoryInfo.ecgResult;
        }
        if ((i2 & 2) != 0) {
            list = ecgHistoryInfo.stateList;
        }
        return ecgHistoryInfo.copy(i, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getEcgResult() {
        return this.ecgResult;
    }

    @NotNull
    public final List<TimeToIntValueInfo> component2() {
        return this.stateList;
    }

    @NotNull
    public final EcgHistoryInfo copy(int ecgResult, @NotNull List<TimeToIntValueInfo> stateList) {
        Intrinsics.checkNotNullParameter(stateList, "stateList");
        return new EcgHistoryInfo(ecgResult, stateList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EcgHistoryInfo)) {
            return false;
        }
        EcgHistoryInfo ecgHistoryInfo = (EcgHistoryInfo) other;
        return this.ecgResult == ecgHistoryInfo.ecgResult && Intrinsics.areEqual(this.stateList, ecgHistoryInfo.stateList);
    }

    public final int getEcgResult() {
        return this.ecgResult;
    }

    @NotNull
    public final List<TimeToIntValueInfo> getStateList() {
        return this.stateList;
    }

    public int hashCode() {
        return (Integer.hashCode(this.ecgResult) * 31) + this.stateList.hashCode();
    }

    @NotNull
    public String toString() {
        return "EcgHistoryInfo(ecgResult=" + this.ecgResult + ", stateList=" + this.stateList + ")";
    }
}
