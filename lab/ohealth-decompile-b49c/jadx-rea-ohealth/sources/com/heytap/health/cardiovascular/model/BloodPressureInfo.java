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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J{\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012¨\u0006,"}, d2 = {"Lcom/heytap/health/cardiovascular/model/BloodPressureInfo;", "", "state", "", "countdown", "leftDayInfo", "", "Lcom/heytap/health/cardiovascular/model/TimeToIntValueInfo;", "startDayTime", "endDayTime", "focusStartOffsetTime", "focusEndOffsetTime", "valueList", "Lcom/heytap/health/cardiovascular/model/TimeToFloatValueInfo;", "bloodPressureType", "<init>", "(IILjava/util/List;IILjava/util/List;Ljava/util/List;Ljava/util/List;I)V", "getState", "()I", "getCountdown", "getLeftDayInfo", "()Ljava/util/List;", "getStartDayTime", "getEndDayTime", "getFocusStartOffsetTime", "getFocusEndOffsetTime", "getValueList", "getBloodPressureType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class BloodPressureInfo {
    public static final int $stable = 8;
    private final int bloodPressureType;
    private final int countdown;
    private final int endDayTime;

    @NotNull
    private final List<Integer> focusEndOffsetTime;

    @NotNull
    private final List<Integer> focusStartOffsetTime;

    @NotNull
    private final List<TimeToIntValueInfo> leftDayInfo;
    private final int startDayTime;
    private final int state;

    @NotNull
    private final List<TimeToFloatValueInfo> valueList;

    public BloodPressureInfo(int i, int i2, @NotNull List<TimeToIntValueInfo> leftDayInfo, int i3, int i4, @NotNull List<Integer> focusStartOffsetTime, @NotNull List<Integer> focusEndOffsetTime, @NotNull List<TimeToFloatValueInfo> valueList, int i5) {
        Intrinsics.checkNotNullParameter(leftDayInfo, "leftDayInfo");
        Intrinsics.checkNotNullParameter(focusStartOffsetTime, "focusStartOffsetTime");
        Intrinsics.checkNotNullParameter(focusEndOffsetTime, "focusEndOffsetTime");
        Intrinsics.checkNotNullParameter(valueList, "valueList");
        this.state = i;
        this.countdown = i2;
        this.leftDayInfo = leftDayInfo;
        this.startDayTime = i3;
        this.endDayTime = i4;
        this.focusStartOffsetTime = focusStartOffsetTime;
        this.focusEndOffsetTime = focusEndOffsetTime;
        this.valueList = valueList;
        this.bloodPressureType = i5;
    }

    public static /* synthetic */ BloodPressureInfo copy$default(BloodPressureInfo bloodPressureInfo, int i, int i2, List list, int i3, int i4, List list2, List list3, List list4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = bloodPressureInfo.state;
        }
        if ((i6 & 2) != 0) {
            i2 = bloodPressureInfo.countdown;
        }
        if ((i6 & 4) != 0) {
            list = bloodPressureInfo.leftDayInfo;
        }
        if ((i6 & 8) != 0) {
            i3 = bloodPressureInfo.startDayTime;
        }
        if ((i6 & 16) != 0) {
            i4 = bloodPressureInfo.endDayTime;
        }
        if ((i6 & 32) != 0) {
            list2 = bloodPressureInfo.focusStartOffsetTime;
        }
        if ((i6 & 64) != 0) {
            list3 = bloodPressureInfo.focusEndOffsetTime;
        }
        if ((i6 & 128) != 0) {
            list4 = bloodPressureInfo.valueList;
        }
        if ((i6 & 256) != 0) {
            i5 = bloodPressureInfo.bloodPressureType;
        }
        List list5 = list4;
        int i7 = i5;
        List list6 = list2;
        List list7 = list3;
        int i8 = i4;
        List list8 = list;
        return bloodPressureInfo.copy(i, i2, list8, i3, i8, list6, list7, list5, i7);
    }

    /* renamed from: component1, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCountdown() {
        return this.countdown;
    }

    @NotNull
    public final List<TimeToIntValueInfo> component3() {
        return this.leftDayInfo;
    }

    /* renamed from: component4, reason: from getter */
    public final int getStartDayTime() {
        return this.startDayTime;
    }

    /* renamed from: component5, reason: from getter */
    public final int getEndDayTime() {
        return this.endDayTime;
    }

    @NotNull
    public final List<Integer> component6() {
        return this.focusStartOffsetTime;
    }

    @NotNull
    public final List<Integer> component7() {
        return this.focusEndOffsetTime;
    }

    @NotNull
    public final List<TimeToFloatValueInfo> component8() {
        return this.valueList;
    }

    /* renamed from: component9, reason: from getter */
    public final int getBloodPressureType() {
        return this.bloodPressureType;
    }

    @NotNull
    public final BloodPressureInfo copy(int state, int countdown, @NotNull List<TimeToIntValueInfo> leftDayInfo, int startDayTime, int endDayTime, @NotNull List<Integer> focusStartOffsetTime, @NotNull List<Integer> focusEndOffsetTime, @NotNull List<TimeToFloatValueInfo> valueList, int bloodPressureType) {
        Intrinsics.checkNotNullParameter(leftDayInfo, "leftDayInfo");
        Intrinsics.checkNotNullParameter(focusStartOffsetTime, "focusStartOffsetTime");
        Intrinsics.checkNotNullParameter(focusEndOffsetTime, "focusEndOffsetTime");
        Intrinsics.checkNotNullParameter(valueList, "valueList");
        return new BloodPressureInfo(state, countdown, leftDayInfo, startDayTime, endDayTime, focusStartOffsetTime, focusEndOffsetTime, valueList, bloodPressureType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BloodPressureInfo)) {
            return false;
        }
        BloodPressureInfo bloodPressureInfo = (BloodPressureInfo) other;
        return this.state == bloodPressureInfo.state && this.countdown == bloodPressureInfo.countdown && Intrinsics.areEqual(this.leftDayInfo, bloodPressureInfo.leftDayInfo) && this.startDayTime == bloodPressureInfo.startDayTime && this.endDayTime == bloodPressureInfo.endDayTime && Intrinsics.areEqual(this.focusStartOffsetTime, bloodPressureInfo.focusStartOffsetTime) && Intrinsics.areEqual(this.focusEndOffsetTime, bloodPressureInfo.focusEndOffsetTime) && Intrinsics.areEqual(this.valueList, bloodPressureInfo.valueList) && this.bloodPressureType == bloodPressureInfo.bloodPressureType;
    }

    public final int getBloodPressureType() {
        return this.bloodPressureType;
    }

    public final int getCountdown() {
        return this.countdown;
    }

    public final int getEndDayTime() {
        return this.endDayTime;
    }

    @NotNull
    public final List<Integer> getFocusEndOffsetTime() {
        return this.focusEndOffsetTime;
    }

    @NotNull
    public final List<Integer> getFocusStartOffsetTime() {
        return this.focusStartOffsetTime;
    }

    @NotNull
    public final List<TimeToIntValueInfo> getLeftDayInfo() {
        return this.leftDayInfo;
    }

    public final int getStartDayTime() {
        return this.startDayTime;
    }

    public final int getState() {
        return this.state;
    }

    @NotNull
    public final List<TimeToFloatValueInfo> getValueList() {
        return this.valueList;
    }

    public int hashCode() {
        return (((((((((((((((Integer.hashCode(this.state) * 31) + Integer.hashCode(this.countdown)) * 31) + this.leftDayInfo.hashCode()) * 31) + Integer.hashCode(this.startDayTime)) * 31) + Integer.hashCode(this.endDayTime)) * 31) + this.focusStartOffsetTime.hashCode()) * 31) + this.focusEndOffsetTime.hashCode()) * 31) + this.valueList.hashCode()) * 31) + Integer.hashCode(this.bloodPressureType);
    }

    @NotNull
    public String toString() {
        return "BloodPressureInfo(state=" + this.state + ", countdown=" + this.countdown + ", leftDayInfo=" + this.leftDayInfo + ", startDayTime=" + this.startDayTime + ", endDayTime=" + this.endDayTime + ", focusStartOffsetTime=" + this.focusStartOffsetTime + ", focusEndOffsetTime=" + this.focusEndOffsetTime + ", valueList=" + this.valueList + ", bloodPressureType=" + this.bloodPressureType + ")";
    }

    public /* synthetic */ BloodPressureInfo(int i, int i2, List list, int i3, int i4, List list2, List list3, List list4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i6 & 2) != 0 ? 0 : i2, (i6 & 4) != 0 ? CollectionsKt.emptyList() : list, (i6 & 8) != 0 ? 0 : i3, (i6 & 16) != 0 ? 0 : i4, (i6 & 32) != 0 ? CollectionsKt.emptyList() : list2, (i6 & 64) != 0 ? CollectionsKt.emptyList() : list3, (i6 & 128) != 0 ? CollectionsKt.emptyList() : list4, (i6 & 256) != 0 ? 0 : i5);
    }
}
