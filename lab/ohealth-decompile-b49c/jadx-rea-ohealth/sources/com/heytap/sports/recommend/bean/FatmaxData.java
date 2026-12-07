package com.heytap.sports.recommend.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Parcelize
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0003J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0003R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/heytap/sports/recommend/bean/FatmaxData;", "Landroid/os/Parcelable;", "heartRateMin", "", "heartRateMax", "<init>", "(II)V", "getHeartRateMin", "()I", "setHeartRateMin", "(I)V", "getHeartRateMax", "setHeartRateMax", "component1", "component2", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class FatmaxData implements Parcelable {
    private int heartRateMax;
    private int heartRateMin;

    @NotNull
    public static final Parcelable.Creator<FatmaxData> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<FatmaxData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FatmaxData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FatmaxData(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final FatmaxData[] newArray(int i) {
            return new FatmaxData[i];
        }
    }

    public FatmaxData(int i, int i2) {
        this.heartRateMin = i;
        this.heartRateMax = i2;
    }

    public static /* synthetic */ FatmaxData copy$default(FatmaxData fatmaxData, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = fatmaxData.heartRateMin;
        }
        if ((i3 & 2) != 0) {
            i2 = fatmaxData.heartRateMax;
        }
        return fatmaxData.copy(i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getHeartRateMin() {
        return this.heartRateMin;
    }

    /* renamed from: component2, reason: from getter */
    public final int getHeartRateMax() {
        return this.heartRateMax;
    }

    @NotNull
    public final FatmaxData copy(int heartRateMin, int heartRateMax) {
        return new FatmaxData(heartRateMin, heartRateMax);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FatmaxData)) {
            return false;
        }
        FatmaxData fatmaxData = (FatmaxData) other;
        return this.heartRateMin == fatmaxData.heartRateMin && this.heartRateMax == fatmaxData.heartRateMax;
    }

    public final int getHeartRateMax() {
        return this.heartRateMax;
    }

    public final int getHeartRateMin() {
        return this.heartRateMin;
    }

    public int hashCode() {
        return (Integer.hashCode(this.heartRateMin) * 31) + Integer.hashCode(this.heartRateMax);
    }

    public final void setHeartRateMax(int i) {
        this.heartRateMax = i;
    }

    public final void setHeartRateMin(int i) {
        this.heartRateMin = i;
    }

    @NotNull
    public String toString() {
        return "FatmaxData(heartRateMin=" + this.heartRateMin + ", heartRateMax=" + this.heartRateMax + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.heartRateMin);
        dest.writeInt(this.heartRateMax);
    }
}
