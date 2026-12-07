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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003JG\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006 "}, d2 = {"Lcom/heytap/health/cardiovascular/model/HrvInfo;", "", "hrvValueList", "", "Lcom/heytap/health/cardiovascular/model/TimeToIntValueInfo;", "hrvState", "", "hrvWeekState", "hrvFocusBehaviorList", "Lcom/heytap/health/cardiovascular/model/HrvFocusBehaviorItem;", "hrvLatestValue", "<init>", "(Ljava/util/List;IILjava/util/List;I)V", "getHrvValueList", "()Ljava/util/List;", "getHrvState", "()I", "getHrvWeekState", "getHrvFocusBehaviorList", "getHrvLatestValue", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class HrvInfo {
    public static final int $stable = 8;

    @NotNull
    private final List<HrvFocusBehaviorItem> hrvFocusBehaviorList;
    private final int hrvLatestValue;
    private final int hrvState;

    @NotNull
    private final List<TimeToIntValueInfo> hrvValueList;
    private final int hrvWeekState;

    public HrvInfo() {
        this(null, 0, 0, null, 0, 31, null);
    }

    public static /* synthetic */ HrvInfo copy$default(HrvInfo hrvInfo, List list, int i, int i2, List list2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            list = hrvInfo.hrvValueList;
        }
        if ((i4 & 2) != 0) {
            i = hrvInfo.hrvState;
        }
        if ((i4 & 4) != 0) {
            i2 = hrvInfo.hrvWeekState;
        }
        if ((i4 & 8) != 0) {
            list2 = hrvInfo.hrvFocusBehaviorList;
        }
        if ((i4 & 16) != 0) {
            i3 = hrvInfo.hrvLatestValue;
        }
        int i5 = i3;
        int i6 = i2;
        return hrvInfo.copy(list, i, i6, list2, i5);
    }

    @NotNull
    public final List<TimeToIntValueInfo> component1() {
        return this.hrvValueList;
    }

    /* renamed from: component2, reason: from getter */
    public final int getHrvState() {
        return this.hrvState;
    }

    /* renamed from: component3, reason: from getter */
    public final int getHrvWeekState() {
        return this.hrvWeekState;
    }

    @NotNull
    public final List<HrvFocusBehaviorItem> component4() {
        return this.hrvFocusBehaviorList;
    }

    /* renamed from: component5, reason: from getter */
    public final int getHrvLatestValue() {
        return this.hrvLatestValue;
    }

    @NotNull
    public final HrvInfo copy(@NotNull List<TimeToIntValueInfo> hrvValueList, int hrvState, int hrvWeekState, @NotNull List<HrvFocusBehaviorItem> hrvFocusBehaviorList, int hrvLatestValue) {
        Intrinsics.checkNotNullParameter(hrvValueList, "hrvValueList");
        Intrinsics.checkNotNullParameter(hrvFocusBehaviorList, "hrvFocusBehaviorList");
        return new HrvInfo(hrvValueList, hrvState, hrvWeekState, hrvFocusBehaviorList, hrvLatestValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HrvInfo)) {
            return false;
        }
        HrvInfo hrvInfo = (HrvInfo) other;
        return Intrinsics.areEqual(this.hrvValueList, hrvInfo.hrvValueList) && this.hrvState == hrvInfo.hrvState && this.hrvWeekState == hrvInfo.hrvWeekState && Intrinsics.areEqual(this.hrvFocusBehaviorList, hrvInfo.hrvFocusBehaviorList) && this.hrvLatestValue == hrvInfo.hrvLatestValue;
    }

    @NotNull
    public final List<HrvFocusBehaviorItem> getHrvFocusBehaviorList() {
        return this.hrvFocusBehaviorList;
    }

    public final int getHrvLatestValue() {
        return this.hrvLatestValue;
    }

    public final int getHrvState() {
        return this.hrvState;
    }

    @NotNull
    public final List<TimeToIntValueInfo> getHrvValueList() {
        return this.hrvValueList;
    }

    public final int getHrvWeekState() {
        return this.hrvWeekState;
    }

    public int hashCode() {
        return (((((((this.hrvValueList.hashCode() * 31) + Integer.hashCode(this.hrvState)) * 31) + Integer.hashCode(this.hrvWeekState)) * 31) + this.hrvFocusBehaviorList.hashCode()) * 31) + Integer.hashCode(this.hrvLatestValue);
    }

    @NotNull
    public String toString() {
        return "HrvInfo(hrvValueList=" + this.hrvValueList + ", hrvState=" + this.hrvState + ", hrvWeekState=" + this.hrvWeekState + ", hrvFocusBehaviorList=" + this.hrvFocusBehaviorList + ", hrvLatestValue=" + this.hrvLatestValue + ")";
    }

    public HrvInfo(@NotNull List<TimeToIntValueInfo> hrvValueList, int i, int i2, @NotNull List<HrvFocusBehaviorItem> hrvFocusBehaviorList, int i3) {
        Intrinsics.checkNotNullParameter(hrvValueList, "hrvValueList");
        Intrinsics.checkNotNullParameter(hrvFocusBehaviorList, "hrvFocusBehaviorList");
        this.hrvValueList = hrvValueList;
        this.hrvState = i;
        this.hrvWeekState = i2;
        this.hrvFocusBehaviorList = hrvFocusBehaviorList;
        this.hrvLatestValue = i3;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ HrvInfo(java.util.List r2, int r3, int r4, java.util.List r5, int r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            if (r8 == 0) goto L8
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L8:
            r8 = r7 & 2
            r0 = 0
            if (r8 == 0) goto Le
            r3 = r0
        Le:
            r8 = r7 & 4
            if (r8 == 0) goto L13
            r4 = r0
        L13:
            r8 = r7 & 8
            if (r8 == 0) goto L1b
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
        L1b:
            r7 = r7 & 16
            if (r7 == 0) goto L26
            r8 = r0
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L2c
        L26:
            r8 = r6
            r7 = r5
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L2c:
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.cardiovascular.model.HrvInfo.<init>(java.util.List, int, int, java.util.List, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
