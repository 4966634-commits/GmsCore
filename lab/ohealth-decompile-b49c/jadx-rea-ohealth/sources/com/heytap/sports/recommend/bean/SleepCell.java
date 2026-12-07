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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u0003J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/heytap/sports/recommend/bean/SleepCell;", "Landroid/os/Parcelable;", "sleepScore", "", "sleepDuration", "<init>", "(II)V", "getSleepScore", "()I", "getSleepDuration", "component1", "component2", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class SleepCell implements Parcelable {
    private final int sleepDuration;
    private final int sleepScore;

    @NotNull
    public static final Parcelable.Creator<SleepCell> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<SleepCell> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SleepCell createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SleepCell(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SleepCell[] newArray(int i) {
            return new SleepCell[i];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SleepCell() {
        int i = 0;
        this(i, i, 3, null);
    }

    public static /* synthetic */ SleepCell copy$default(SleepCell sleepCell, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = sleepCell.sleepScore;
        }
        if ((i3 & 2) != 0) {
            i2 = sleepCell.sleepDuration;
        }
        return sleepCell.copy(i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSleepScore() {
        return this.sleepScore;
    }

    /* renamed from: component2, reason: from getter */
    public final int getSleepDuration() {
        return this.sleepDuration;
    }

    @NotNull
    public final SleepCell copy(int sleepScore, int sleepDuration) {
        return new SleepCell(sleepScore, sleepDuration);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SleepCell)) {
            return false;
        }
        SleepCell sleepCell = (SleepCell) other;
        return this.sleepScore == sleepCell.sleepScore && this.sleepDuration == sleepCell.sleepDuration;
    }

    public final int getSleepDuration() {
        return this.sleepDuration;
    }

    public final int getSleepScore() {
        return this.sleepScore;
    }

    public int hashCode() {
        return (Integer.hashCode(this.sleepScore) * 31) + Integer.hashCode(this.sleepDuration);
    }

    @NotNull
    public String toString() {
        return "SleepCell(sleepScore=" + this.sleepScore + ", sleepDuration=" + this.sleepDuration + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.sleepScore);
        dest.writeInt(this.sleepDuration);
    }

    public SleepCell(int i, int i2) {
        this.sleepScore = i;
        this.sleepDuration = i2;
    }

    public /* synthetic */ SleepCell(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
