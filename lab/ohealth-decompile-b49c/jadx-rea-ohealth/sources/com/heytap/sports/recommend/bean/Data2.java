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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JS\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u0003J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0006HÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006*"}, d2 = {"Lcom/heytap/sports/recommend/bean/Data2;", "Landroid/os/Parcelable;", "duration", "", "sportModeType", "sportMode", "", "intensityMin", "intensityMax", "courseJsonData", "supportFatmax", "<init>", "(IILjava/lang/String;IILjava/lang/String;I)V", "getDuration", "()I", "getSportModeType", "getSportMode", "()Ljava/lang/String;", "getIntensityMin", "getIntensityMax", "getCourseJsonData", "getSupportFatmax", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class Data2 implements Parcelable {

    @Nullable
    private final String courseJsonData;
    private final int duration;
    private final int intensityMax;
    private final int intensityMin;

    @Nullable
    private final String sportMode;
    private final int sportModeType;
    private final int supportFatmax;

    @NotNull
    public static final Parcelable.Creator<Data2> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<Data2> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Data2 createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Data2(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Data2[] newArray(int i) {
            return new Data2[i];
        }
    }

    public Data2(int i, int i2, @Nullable String str, int i3, int i4, @Nullable String str2, int i5) {
        this.duration = i;
        this.sportModeType = i2;
        this.sportMode = str;
        this.intensityMin = i3;
        this.intensityMax = i4;
        this.courseJsonData = str2;
        this.supportFatmax = i5;
    }

    public static /* synthetic */ Data2 copy$default(Data2 data2, int i, int i2, String str, int i3, int i4, String str2, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = data2.duration;
        }
        if ((i6 & 2) != 0) {
            i2 = data2.sportModeType;
        }
        if ((i6 & 4) != 0) {
            str = data2.sportMode;
        }
        if ((i6 & 8) != 0) {
            i3 = data2.intensityMin;
        }
        if ((i6 & 16) != 0) {
            i4 = data2.intensityMax;
        }
        if ((i6 & 32) != 0) {
            str2 = data2.courseJsonData;
        }
        if ((i6 & 64) != 0) {
            i5 = data2.supportFatmax;
        }
        String str3 = str2;
        int i7 = i5;
        int i8 = i4;
        String str4 = str;
        return data2.copy(i, i2, str4, i3, i8, str3, i7);
    }

    /* renamed from: component1, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    /* renamed from: component2, reason: from getter */
    public final int getSportModeType() {
        return this.sportModeType;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getSportMode() {
        return this.sportMode;
    }

    /* renamed from: component4, reason: from getter */
    public final int getIntensityMin() {
        return this.intensityMin;
    }

    /* renamed from: component5, reason: from getter */
    public final int getIntensityMax() {
        return this.intensityMax;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getCourseJsonData() {
        return this.courseJsonData;
    }

    /* renamed from: component7, reason: from getter */
    public final int getSupportFatmax() {
        return this.supportFatmax;
    }

    @NotNull
    public final Data2 copy(int duration, int sportModeType, @Nullable String sportMode, int intensityMin, int intensityMax, @Nullable String courseJsonData, int supportFatmax) {
        return new Data2(duration, sportModeType, sportMode, intensityMin, intensityMax, courseJsonData, supportFatmax);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Data2)) {
            return false;
        }
        Data2 data2 = (Data2) other;
        return this.duration == data2.duration && this.sportModeType == data2.sportModeType && Intrinsics.areEqual(this.sportMode, data2.sportMode) && this.intensityMin == data2.intensityMin && this.intensityMax == data2.intensityMax && Intrinsics.areEqual(this.courseJsonData, data2.courseJsonData) && this.supportFatmax == data2.supportFatmax;
    }

    @Nullable
    public final String getCourseJsonData() {
        return this.courseJsonData;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final int getIntensityMax() {
        return this.intensityMax;
    }

    public final int getIntensityMin() {
        return this.intensityMin;
    }

    @Nullable
    public final String getSportMode() {
        return this.sportMode;
    }

    public final int getSportModeType() {
        return this.sportModeType;
    }

    public final int getSupportFatmax() {
        return this.supportFatmax;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.duration) * 31) + Integer.hashCode(this.sportModeType)) * 31;
        String str = this.sportMode;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.intensityMin)) * 31) + Integer.hashCode(this.intensityMax)) * 31;
        String str2 = this.courseJsonData;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.supportFatmax);
    }

    @NotNull
    public String toString() {
        return "Data2(duration=" + this.duration + ", sportModeType=" + this.sportModeType + ", sportMode=" + this.sportMode + ", intensityMin=" + this.intensityMin + ", intensityMax=" + this.intensityMax + ", courseJsonData=" + this.courseJsonData + ", supportFatmax=" + this.supportFatmax + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.duration);
        dest.writeInt(this.sportModeType);
        dest.writeString(this.sportMode);
        dest.writeInt(this.intensityMin);
        dest.writeInt(this.intensityMax);
        dest.writeString(this.courseJsonData);
        dest.writeInt(this.supportFatmax);
    }

    public /* synthetic */ Data2(int i, int i2, String str, int i3, int i4, String str2, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, i3, i4, (i6 & 32) != 0 ? null : str2, (i6 & 64) != 0 ? 0 : i5);
    }
}
