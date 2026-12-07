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
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0011HÆ\u0003Jh\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u0010-J\u0006\u0010.\u001a\u00020\tJ\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u00020\tHÖ\u0001J\t\u00104\u001a\u000205HÖ\u0001J\u0016\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0018R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006;"}, d2 = {"Lcom/heytap/sports/recommend/bean/HealthCell;", "Landroid/os/Parcelable;", "healthId", "Lcom/heytap/sports/recommend/bean/HealthStatusId;", "healthLevel", "Lcom/heytap/sports/recommend/bean/HealthCellStatus;", "isNor", "Lcom/heytap/sports/recommend/bean/NormalStatus;", "healthData", "", "cData", "Lcom/heytap/sports/recommend/bean/CompositeCell;", "sData", "Lcom/heytap/sports/recommend/bean/SleepCell;", "hData", "Lcom/heytap/sports/recommend/bean/HrvCell;", "mData", "Lcom/heytap/sports/recommend/bean/MenstrualCell;", "<init>", "(Lcom/heytap/sports/recommend/bean/HealthStatusId;Lcom/heytap/sports/recommend/bean/HealthCellStatus;Lcom/heytap/sports/recommend/bean/NormalStatus;Ljava/lang/Integer;Lcom/heytap/sports/recommend/bean/CompositeCell;Lcom/heytap/sports/recommend/bean/SleepCell;Lcom/heytap/sports/recommend/bean/HrvCell;Lcom/heytap/sports/recommend/bean/MenstrualCell;)V", "getHealthId", "()Lcom/heytap/sports/recommend/bean/HealthStatusId;", "getHealthLevel", "()Lcom/heytap/sports/recommend/bean/HealthCellStatus;", "()Lcom/heytap/sports/recommend/bean/NormalStatus;", "getHealthData", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCData", "()Lcom/heytap/sports/recommend/bean/CompositeCell;", "getSData", "()Lcom/heytap/sports/recommend/bean/SleepCell;", "getHData", "()Lcom/heytap/sports/recommend/bean/HrvCell;", "getMData", "()Lcom/heytap/sports/recommend/bean/MenstrualCell;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/heytap/sports/recommend/bean/HealthStatusId;Lcom/heytap/sports/recommend/bean/HealthCellStatus;Lcom/heytap/sports/recommend/bean/NormalStatus;Ljava/lang/Integer;Lcom/heytap/sports/recommend/bean/CompositeCell;Lcom/heytap/sports/recommend/bean/SleepCell;Lcom/heytap/sports/recommend/bean/HrvCell;Lcom/heytap/sports/recommend/bean/MenstrualCell;)Lcom/heytap/sports/recommend/bean/HealthCell;", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class HealthCell implements Parcelable {

    @Nullable
    private final CompositeCell cData;

    @Nullable
    private final HrvCell hData;

    @Nullable
    private final Integer healthData;

    @NotNull
    private final HealthStatusId healthId;

    @NotNull
    private final HealthCellStatus healthLevel;

    @NotNull
    private final NormalStatus isNor;

    @Nullable
    private final MenstrualCell mData;

    @Nullable
    private final SleepCell sData;

    @NotNull
    public static final Parcelable.Creator<HealthCell> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<HealthCell> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HealthCell createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HealthCell(HealthStatusId.valueOf(parcel.readString()), HealthCellStatus.valueOf(parcel.readString()), NormalStatus.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : CompositeCell.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : SleepCell.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : HrvCell.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? MenstrualCell.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HealthCell[] newArray(int i) {
            return new HealthCell[i];
        }
    }

    public HealthCell() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ HealthCell copy$default(HealthCell healthCell, HealthStatusId healthStatusId, HealthCellStatus healthCellStatus, NormalStatus normalStatus, Integer num, CompositeCell compositeCell, SleepCell sleepCell, HrvCell hrvCell, MenstrualCell menstrualCell, int i, Object obj) {
        if ((i & 1) != 0) {
            healthStatusId = healthCell.healthId;
        }
        if ((i & 2) != 0) {
            healthCellStatus = healthCell.healthLevel;
        }
        if ((i & 4) != 0) {
            normalStatus = healthCell.isNor;
        }
        if ((i & 8) != 0) {
            num = healthCell.healthData;
        }
        if ((i & 16) != 0) {
            compositeCell = healthCell.cData;
        }
        if ((i & 32) != 0) {
            sleepCell = healthCell.sData;
        }
        if ((i & 64) != 0) {
            hrvCell = healthCell.hData;
        }
        if ((i & 128) != 0) {
            menstrualCell = healthCell.mData;
        }
        HrvCell hrvCell2 = hrvCell;
        MenstrualCell menstrualCell2 = menstrualCell;
        CompositeCell compositeCell2 = compositeCell;
        SleepCell sleepCell2 = sleepCell;
        return healthCell.copy(healthStatusId, healthCellStatus, normalStatus, num, compositeCell2, sleepCell2, hrvCell2, menstrualCell2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final HealthStatusId getHealthId() {
        return this.healthId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final HealthCellStatus getHealthLevel() {
        return this.healthLevel;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final NormalStatus getIsNor() {
        return this.isNor;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getHealthData() {
        return this.healthData;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final CompositeCell getCData() {
        return this.cData;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final SleepCell getSData() {
        return this.sData;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final HrvCell getHData() {
        return this.hData;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final MenstrualCell getMData() {
        return this.mData;
    }

    @NotNull
    public final HealthCell copy(@NotNull HealthStatusId healthId, @NotNull HealthCellStatus healthLevel, @NotNull NormalStatus isNor, @Nullable Integer healthData, @Nullable CompositeCell cData, @Nullable SleepCell sData, @Nullable HrvCell hData, @Nullable MenstrualCell mData) {
        Intrinsics.checkNotNullParameter(healthId, "healthId");
        Intrinsics.checkNotNullParameter(healthLevel, "healthLevel");
        Intrinsics.checkNotNullParameter(isNor, "isNor");
        return new HealthCell(healthId, healthLevel, isNor, healthData, cData, sData, hData, mData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthCell)) {
            return false;
        }
        HealthCell healthCell = (HealthCell) other;
        return this.healthId == healthCell.healthId && this.healthLevel == healthCell.healthLevel && this.isNor == healthCell.isNor && Intrinsics.areEqual(this.healthData, healthCell.healthData) && Intrinsics.areEqual(this.cData, healthCell.cData) && Intrinsics.areEqual(this.sData, healthCell.sData) && Intrinsics.areEqual(this.hData, healthCell.hData) && Intrinsics.areEqual(this.mData, healthCell.mData);
    }

    @Nullable
    public final CompositeCell getCData() {
        return this.cData;
    }

    @Nullable
    public final HrvCell getHData() {
        return this.hData;
    }

    @Nullable
    public final Integer getHealthData() {
        return this.healthData;
    }

    @NotNull
    public final HealthStatusId getHealthId() {
        return this.healthId;
    }

    @NotNull
    public final HealthCellStatus getHealthLevel() {
        return this.healthLevel;
    }

    @Nullable
    public final MenstrualCell getMData() {
        return this.mData;
    }

    @Nullable
    public final SleepCell getSData() {
        return this.sData;
    }

    public int hashCode() {
        int iHashCode = ((((this.healthId.hashCode() * 31) + this.healthLevel.hashCode()) * 31) + this.isNor.hashCode()) * 31;
        Integer num = this.healthData;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        CompositeCell compositeCell = this.cData;
        int iHashCode3 = (iHashCode2 + (compositeCell == null ? 0 : compositeCell.hashCode())) * 31;
        SleepCell sleepCell = this.sData;
        int iHashCode4 = (iHashCode3 + (sleepCell == null ? 0 : sleepCell.hashCode())) * 31;
        HrvCell hrvCell = this.hData;
        int iHashCode5 = (iHashCode4 + (hrvCell == null ? 0 : hrvCell.hashCode())) * 31;
        MenstrualCell menstrualCell = this.mData;
        return iHashCode5 + (menstrualCell != null ? menstrualCell.hashCode() : 0);
    }

    @NotNull
    public final NormalStatus isNor() {
        return this.isNor;
    }

    @NotNull
    public String toString() {
        return "HealthCell(healthId=" + this.healthId + ", healthLevel=" + this.healthLevel + ", isNor=" + this.isNor + ", healthData=" + this.healthData + ", cData=" + this.cData + ", sData=" + this.sData + ", hData=" + this.hData + ", mData=" + this.mData + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.healthId.name());
        dest.writeString(this.healthLevel.name());
        dest.writeString(this.isNor.name());
        Integer num = this.healthData;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        CompositeCell compositeCell = this.cData;
        if (compositeCell == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            compositeCell.writeToParcel(dest, flags);
        }
        SleepCell sleepCell = this.sData;
        if (sleepCell == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            sleepCell.writeToParcel(dest, flags);
        }
        HrvCell hrvCell = this.hData;
        if (hrvCell == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            hrvCell.writeToParcel(dest, flags);
        }
        MenstrualCell menstrualCell = this.mData;
        if (menstrualCell == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            menstrualCell.writeToParcel(dest, flags);
        }
    }

    public HealthCell(@NotNull HealthStatusId healthId, @NotNull HealthCellStatus healthLevel, @NotNull NormalStatus isNor, @Nullable Integer num, @Nullable CompositeCell compositeCell, @Nullable SleepCell sleepCell, @Nullable HrvCell hrvCell, @Nullable MenstrualCell menstrualCell) {
        Intrinsics.checkNotNullParameter(healthId, "healthId");
        Intrinsics.checkNotNullParameter(healthLevel, "healthLevel");
        Intrinsics.checkNotNullParameter(isNor, "isNor");
        this.healthId = healthId;
        this.healthLevel = healthLevel;
        this.isNor = isNor;
        this.healthData = num;
        this.cData = compositeCell;
        this.sData = sleepCell;
        this.hData = hrvCell;
        this.mData = menstrualCell;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ HealthCell(com.heytap.sports.recommend.bean.HealthStatusId r2, com.heytap.sports.recommend.bean.HealthCellStatus r3, com.heytap.sports.recommend.bean.NormalStatus r4, java.lang.Integer r5, com.heytap.sports.recommend.bean.CompositeCell r6, com.heytap.sports.recommend.bean.SleepCell r7, com.heytap.sports.recommend.bean.HrvCell r8, com.heytap.sports.recommend.bean.MenstrualCell r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r1 = this;
            r11 = r10 & 1
            if (r11 == 0) goto L6
            com.heytap.sports.recommend.bean.HealthStatusId r2 = com.heytap.sports.recommend.bean.HealthStatusId.S_NULL
        L6:
            r11 = r10 & 2
            if (r11 == 0) goto Lc
            com.heytap.sports.recommend.bean.HealthCellStatus r3 = com.heytap.sports.recommend.bean.HealthCellStatus.HEALTH_NULL
        Lc:
            r11 = r10 & 4
            if (r11 == 0) goto L12
            com.heytap.sports.recommend.bean.NormalStatus r4 = com.heytap.sports.recommend.bean.NormalStatus.LEVEL_NONE
        L12:
            r11 = r10 & 8
            r0 = 0
            if (r11 == 0) goto L18
            r5 = r0
        L18:
            r11 = r10 & 16
            if (r11 == 0) goto L1d
            r6 = r0
        L1d:
            r11 = r10 & 32
            if (r11 == 0) goto L22
            r7 = r0
        L22:
            r11 = r10 & 64
            if (r11 == 0) goto L27
            r8 = r0
        L27:
            r10 = r10 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L35
            r11 = r0
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L3e
        L35:
            r11 = r9
            r10 = r8
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L3e:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.sports.recommend.bean.HealthCell.<init>(com.heytap.sports.recommend.bean.HealthStatusId, com.heytap.sports.recommend.bean.HealthCellStatus, com.heytap.sports.recommend.bean.NormalStatus, java.lang.Integer, com.heytap.sports.recommend.bean.CompositeCell, com.heytap.sports.recommend.bean.SleepCell, com.heytap.sports.recommend.bean.HrvCell, com.heytap.sports.recommend.bean.MenstrualCell, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
