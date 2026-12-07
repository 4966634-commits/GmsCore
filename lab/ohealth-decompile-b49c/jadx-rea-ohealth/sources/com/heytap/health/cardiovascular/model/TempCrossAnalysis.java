package com.heytap.health.cardiovascular.model;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/cardiovascular/model/TempCrossAnalysis;", "", "state", "", "analysisResult", "Lcom/heytap/health/cardiovascular/model/MultipleSignsAnalysis;", "<init>", "(Ljava/lang/Integer;Lcom/heytap/health/cardiovascular/model/MultipleSignsAnalysis;)V", "getState", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAnalysisResult", "()Lcom/heytap/health/cardiovascular/model/MultipleSignsAnalysis;", "component1", "component2", "copy", "(Ljava/lang/Integer;Lcom/heytap/health/cardiovascular/model/MultipleSignsAnalysis;)Lcom/heytap/health/cardiovascular/model/TempCrossAnalysis;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class TempCrossAnalysis {
    public static final int $stable = 8;

    @Nullable
    private final MultipleSignsAnalysis analysisResult;

    @Nullable
    private final Integer state;

    /* JADX WARN: Multi-variable type inference failed */
    public TempCrossAnalysis() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TempCrossAnalysis copy$default(TempCrossAnalysis tempCrossAnalysis, Integer num, MultipleSignsAnalysis multipleSignsAnalysis, int i, Object obj) {
        if ((i & 1) != 0) {
            num = tempCrossAnalysis.state;
        }
        if ((i & 2) != 0) {
            multipleSignsAnalysis = tempCrossAnalysis.analysisResult;
        }
        return tempCrossAnalysis.copy(num, multipleSignsAnalysis);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getState() {
        return this.state;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final MultipleSignsAnalysis getAnalysisResult() {
        return this.analysisResult;
    }

    @NotNull
    public final TempCrossAnalysis copy(@Nullable Integer state, @Nullable MultipleSignsAnalysis analysisResult) {
        return new TempCrossAnalysis(state, analysisResult);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TempCrossAnalysis)) {
            return false;
        }
        TempCrossAnalysis tempCrossAnalysis = (TempCrossAnalysis) other;
        return Intrinsics.areEqual(this.state, tempCrossAnalysis.state) && Intrinsics.areEqual(this.analysisResult, tempCrossAnalysis.analysisResult);
    }

    @Nullable
    public final MultipleSignsAnalysis getAnalysisResult() {
        return this.analysisResult;
    }

    @Nullable
    public final Integer getState() {
        return this.state;
    }

    public int hashCode() {
        Integer num = this.state;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        MultipleSignsAnalysis multipleSignsAnalysis = this.analysisResult;
        return iHashCode + (multipleSignsAnalysis != null ? multipleSignsAnalysis.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TempCrossAnalysis(state=" + this.state + ", analysisResult=" + this.analysisResult + ")";
    }

    public TempCrossAnalysis(@Nullable Integer num, @Nullable MultipleSignsAnalysis multipleSignsAnalysis) {
        this.state = num;
        this.analysisResult = multipleSignsAnalysis;
    }

    public /* synthetic */ TempCrossAnalysis(Integer num, MultipleSignsAnalysis multipleSignsAnalysis, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : multipleSignsAnalysis);
    }
}
