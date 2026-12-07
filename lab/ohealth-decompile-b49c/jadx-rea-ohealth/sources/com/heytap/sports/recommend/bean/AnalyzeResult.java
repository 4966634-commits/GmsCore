package com.heytap.sports.recommend.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Parcelize
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J5\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u001a\u001a\u00020\u0003J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0003R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000e¨\u0006'"}, d2 = {"Lcom/heytap/sports/recommend/bean/AnalyzeResult;", "Landroid/os/Parcelable;", "deviceUpdateTime", "", "task1", "Lcom/heytap/sports/recommend/bean/Task1;", "task2", "Lcom/heytap/sports/recommend/bean/Task2;", "retTimestamp", "<init>", "(ILcom/heytap/sports/recommend/bean/Task1;Lcom/heytap/sports/recommend/bean/Task2;I)V", "getDeviceUpdateTime", "()I", "setDeviceUpdateTime", "(I)V", "getTask1", "()Lcom/heytap/sports/recommend/bean/Task1;", "getTask2", "()Lcom/heytap/sports/recommend/bean/Task2;", "getRetTimestamp", "setRetTimestamp", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class AnalyzeResult implements Parcelable {
    private int deviceUpdateTime;
    private int retTimestamp;

    @Nullable
    private final Task1 task1;

    @Nullable
    private final Task2 task2;

    @NotNull
    public static final Parcelable.Creator<AnalyzeResult> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<AnalyzeResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnalyzeResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AnalyzeResult(parcel.readInt(), parcel.readInt() == 0 ? null : Task1.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Task2.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AnalyzeResult[] newArray(int i) {
            return new AnalyzeResult[i];
        }
    }

    public AnalyzeResult(int i, @Nullable Task1 task1, @Nullable Task2 task2, int i2) {
        this.deviceUpdateTime = i;
        this.task1 = task1;
        this.task2 = task2;
        this.retTimestamp = i2;
    }

    public static /* synthetic */ AnalyzeResult copy$default(AnalyzeResult analyzeResult, int i, Task1 task1, Task2 task2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = analyzeResult.deviceUpdateTime;
        }
        if ((i3 & 2) != 0) {
            task1 = analyzeResult.task1;
        }
        if ((i3 & 4) != 0) {
            task2 = analyzeResult.task2;
        }
        if ((i3 & 8) != 0) {
            i2 = analyzeResult.retTimestamp;
        }
        return analyzeResult.copy(i, task1, task2, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getDeviceUpdateTime() {
        return this.deviceUpdateTime;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Task1 getTask1() {
        return this.task1;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Task2 getTask2() {
        return this.task2;
    }

    /* renamed from: component4, reason: from getter */
    public final int getRetTimestamp() {
        return this.retTimestamp;
    }

    @NotNull
    public final AnalyzeResult copy(int deviceUpdateTime, @Nullable Task1 task1, @Nullable Task2 task2, int retTimestamp) {
        return new AnalyzeResult(deviceUpdateTime, task1, task2, retTimestamp);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyzeResult)) {
            return false;
        }
        AnalyzeResult analyzeResult = (AnalyzeResult) other;
        return this.deviceUpdateTime == analyzeResult.deviceUpdateTime && Intrinsics.areEqual(this.task1, analyzeResult.task1) && Intrinsics.areEqual(this.task2, analyzeResult.task2) && this.retTimestamp == analyzeResult.retTimestamp;
    }

    public final int getDeviceUpdateTime() {
        return this.deviceUpdateTime;
    }

    public final int getRetTimestamp() {
        return this.retTimestamp;
    }

    @Nullable
    public final Task1 getTask1() {
        return this.task1;
    }

    @Nullable
    public final Task2 getTask2() {
        return this.task2;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.deviceUpdateTime) * 31;
        Task1 task1 = this.task1;
        int iHashCode2 = (iHashCode + (task1 == null ? 0 : task1.hashCode())) * 31;
        Task2 task2 = this.task2;
        return ((iHashCode2 + (task2 != null ? task2.hashCode() : 0)) * 31) + Integer.hashCode(this.retTimestamp);
    }

    public final void setDeviceUpdateTime(int i) {
        this.deviceUpdateTime = i;
    }

    public final void setRetTimestamp(int i) {
        this.retTimestamp = i;
    }

    @NotNull
    public String toString() {
        return "AnalyzeResult(deviceUpdateTime=" + this.deviceUpdateTime + ", task1=" + this.task1 + ", task2=" + this.task2 + ", retTimestamp=" + this.retTimestamp + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.deviceUpdateTime);
        Task1 task1 = this.task1;
        if (task1 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            task1.writeToParcel(dest, flags);
        }
        Task2 task2 = this.task2;
        if (task2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            task2.writeToParcel(dest, flags);
        }
        dest.writeInt(this.retTimestamp);
    }

    public /* synthetic */ AnalyzeResult(int i, Task1 task1, Task2 task2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, task1, task2, (i3 & 8) != 0 ? 0 : i2);
    }
}
