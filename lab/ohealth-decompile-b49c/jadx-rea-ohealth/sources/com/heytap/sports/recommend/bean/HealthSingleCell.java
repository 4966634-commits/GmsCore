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
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003J=\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0006\u0010\u001d\u001a\u00020\tJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\tHÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006*"}, d2 = {"Lcom/heytap/sports/recommend/bean/HealthSingleCell;", "Landroid/os/Parcelable;", "healthId", "Lcom/heytap/sports/recommend/bean/BaseCellId;", "isNor", "Lcom/heytap/sports/recommend/bean/NormalStatus;", "healthLevel", "Lcom/heytap/sports/recommend/bean/HealthCellStatus;", "healthValue", "", "bloodPreData", "Lcom/heytap/sports/recommend/bean/BloodPressureData;", "<init>", "(Lcom/heytap/sports/recommend/bean/BaseCellId;Lcom/heytap/sports/recommend/bean/NormalStatus;Lcom/heytap/sports/recommend/bean/HealthCellStatus;ILcom/heytap/sports/recommend/bean/BloodPressureData;)V", "getHealthId", "()Lcom/heytap/sports/recommend/bean/BaseCellId;", "()Lcom/heytap/sports/recommend/bean/NormalStatus;", "getHealthLevel", "()Lcom/heytap/sports/recommend/bean/HealthCellStatus;", "getHealthValue", "()I", "getBloodPreData", "()Lcom/heytap/sports/recommend/bean/BloodPressureData;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class HealthSingleCell implements Parcelable {

    @Nullable
    private final BloodPressureData bloodPreData;

    @NotNull
    private final BaseCellId healthId;

    @NotNull
    private final HealthCellStatus healthLevel;
    private final int healthValue;

    @NotNull
    private final NormalStatus isNor;

    @NotNull
    public static final Parcelable.Creator<HealthSingleCell> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<HealthSingleCell> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HealthSingleCell createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HealthSingleCell(BaseCellId.valueOf(parcel.readString()), NormalStatus.valueOf(parcel.readString()), HealthCellStatus.valueOf(parcel.readString()), parcel.readInt(), parcel.readInt() == 0 ? null : BloodPressureData.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HealthSingleCell[] newArray(int i) {
            return new HealthSingleCell[i];
        }
    }

    public HealthSingleCell() {
        this(null, null, null, 0, null, 31, null);
    }

    public static /* synthetic */ HealthSingleCell copy$default(HealthSingleCell healthSingleCell, BaseCellId baseCellId, NormalStatus normalStatus, HealthCellStatus healthCellStatus, int i, BloodPressureData bloodPressureData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            baseCellId = healthSingleCell.healthId;
        }
        if ((i2 & 2) != 0) {
            normalStatus = healthSingleCell.isNor;
        }
        if ((i2 & 4) != 0) {
            healthCellStatus = healthSingleCell.healthLevel;
        }
        if ((i2 & 8) != 0) {
            i = healthSingleCell.healthValue;
        }
        if ((i2 & 16) != 0) {
            bloodPressureData = healthSingleCell.bloodPreData;
        }
        BloodPressureData bloodPressureData2 = bloodPressureData;
        HealthCellStatus healthCellStatus2 = healthCellStatus;
        return healthSingleCell.copy(baseCellId, normalStatus, healthCellStatus2, i, bloodPressureData2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final BaseCellId getHealthId() {
        return this.healthId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final NormalStatus getIsNor() {
        return this.isNor;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final HealthCellStatus getHealthLevel() {
        return this.healthLevel;
    }

    /* renamed from: component4, reason: from getter */
    public final int getHealthValue() {
        return this.healthValue;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final BloodPressureData getBloodPreData() {
        return this.bloodPreData;
    }

    @NotNull
    public final HealthSingleCell copy(@NotNull BaseCellId healthId, @NotNull NormalStatus isNor, @NotNull HealthCellStatus healthLevel, int healthValue, @Nullable BloodPressureData bloodPreData) {
        Intrinsics.checkNotNullParameter(healthId, "healthId");
        Intrinsics.checkNotNullParameter(isNor, "isNor");
        Intrinsics.checkNotNullParameter(healthLevel, "healthLevel");
        return new HealthSingleCell(healthId, isNor, healthLevel, healthValue, bloodPreData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthSingleCell)) {
            return false;
        }
        HealthSingleCell healthSingleCell = (HealthSingleCell) other;
        return this.healthId == healthSingleCell.healthId && this.isNor == healthSingleCell.isNor && this.healthLevel == healthSingleCell.healthLevel && this.healthValue == healthSingleCell.healthValue && Intrinsics.areEqual(this.bloodPreData, healthSingleCell.bloodPreData);
    }

    @Nullable
    public final BloodPressureData getBloodPreData() {
        return this.bloodPreData;
    }

    @NotNull
    public final BaseCellId getHealthId() {
        return this.healthId;
    }

    @NotNull
    public final HealthCellStatus getHealthLevel() {
        return this.healthLevel;
    }

    public final int getHealthValue() {
        return this.healthValue;
    }

    public int hashCode() {
        int iHashCode = ((((((this.healthId.hashCode() * 31) + this.isNor.hashCode()) * 31) + this.healthLevel.hashCode()) * 31) + Integer.hashCode(this.healthValue)) * 31;
        BloodPressureData bloodPressureData = this.bloodPreData;
        return iHashCode + (bloodPressureData == null ? 0 : bloodPressureData.hashCode());
    }

    @NotNull
    public final NormalStatus isNor() {
        return this.isNor;
    }

    @NotNull
    public String toString() {
        return "HealthSingleCell(healthId=" + this.healthId + ", isNor=" + this.isNor + ", healthLevel=" + this.healthLevel + ", healthValue=" + this.healthValue + ", bloodPreData=" + this.bloodPreData + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.healthId.name());
        dest.writeString(this.isNor.name());
        dest.writeString(this.healthLevel.name());
        dest.writeInt(this.healthValue);
        BloodPressureData bloodPressureData = this.bloodPreData;
        if (bloodPressureData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bloodPressureData.writeToParcel(dest, flags);
        }
    }

    public HealthSingleCell(@NotNull BaseCellId healthId, @NotNull NormalStatus isNor, @NotNull HealthCellStatus healthLevel, int i, @Nullable BloodPressureData bloodPressureData) {
        Intrinsics.checkNotNullParameter(healthId, "healthId");
        Intrinsics.checkNotNullParameter(isNor, "isNor");
        Intrinsics.checkNotNullParameter(healthLevel, "healthLevel");
        this.healthId = healthId;
        this.isNor = isNor;
        this.healthLevel = healthLevel;
        this.healthValue = i;
        this.bloodPreData = bloodPressureData;
    }

    public /* synthetic */ HealthSingleCell(BaseCellId baseCellId, NormalStatus normalStatus, HealthCellStatus healthCellStatus, int i, BloodPressureData bloodPressureData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? BaseCellId.B_NULL : baseCellId, (i2 & 2) != 0 ? NormalStatus.LEVEL_NONE : normalStatus, (i2 & 4) != 0 ? HealthCellStatus.HEALTH_NULL : healthCellStatus, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? null : bloodPressureData);
    }
}
