package com.heytap.sports.recommend.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Parcelize
@Keep
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\nHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0017HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0019HÆ\u0003J¥\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÆ\u0001J\u0006\u0010B\u001a\u00020\u0003J\u0013\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010FHÖ\u0003J\t\u0010G\u001a\u00020\u0003HÖ\u0001J\t\u0010H\u001a\u00020\u0017HÖ\u0001J\u0016\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001dR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b1\u00102¨\u0006N"}, d2 = {"Lcom/heytap/sports/recommend/bean/HealthStatus;", "Landroid/os/Parcelable;", "updateTimestamp", "", "health", "Lcom/heytap/sports/recommend/bean/MotionHealthStatus;", "afterMotion", "Lcom/heytap/sports/recommend/bean/MotionPostSportsStatus;", "abnormalNum", "mainEntry", "Lcom/heytap/sports/recommend/bean/StatusEntry;", "secondEntry", "dataCell", "", "Lcom/heytap/sports/recommend/bean/HealthCell;", "info", "Lcom/heytap/sports/recommend/bean/SportWorkingInfo;", "hrInfo", "Lcom/heytap/sports/recommend/bean/BaseHrInfo;", "request", "version", "backIsInvalid", "curLangCode", "", "fatHrInfo", "Lcom/heytap/sports/recommend/bean/FatmaxData;", "<init>", "(ILcom/heytap/sports/recommend/bean/MotionHealthStatus;Lcom/heytap/sports/recommend/bean/MotionPostSportsStatus;ILcom/heytap/sports/recommend/bean/StatusEntry;Lcom/heytap/sports/recommend/bean/StatusEntry;Ljava/util/List;Lcom/heytap/sports/recommend/bean/SportWorkingInfo;Lcom/heytap/sports/recommend/bean/BaseHrInfo;IIILjava/lang/String;Lcom/heytap/sports/recommend/bean/FatmaxData;)V", "getUpdateTimestamp", "()I", "getHealth", "()Lcom/heytap/sports/recommend/bean/MotionHealthStatus;", "getAfterMotion", "()Lcom/heytap/sports/recommend/bean/MotionPostSportsStatus;", "getAbnormalNum", "getMainEntry", "()Lcom/heytap/sports/recommend/bean/StatusEntry;", "getSecondEntry", "getDataCell", "()Ljava/util/List;", "getInfo", "()Lcom/heytap/sports/recommend/bean/SportWorkingInfo;", "getHrInfo", "()Lcom/heytap/sports/recommend/bean/BaseHrInfo;", "getRequest", "getVersion", "getBackIsInvalid", "getCurLangCode", "()Ljava/lang/String;", "getFatHrInfo", "()Lcom/heytap/sports/recommend/bean/FatmaxData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class HealthStatus implements Parcelable {
    private final int abnormalNum;

    @Nullable
    private final MotionPostSportsStatus afterMotion;
    private final int backIsInvalid;

    @NotNull
    private final String curLangCode;

    @NotNull
    private final List<HealthCell> dataCell;

    @Nullable
    private final FatmaxData fatHrInfo;

    @NotNull
    private final MotionHealthStatus health;

    @Nullable
    private final BaseHrInfo hrInfo;

    @Nullable
    private final SportWorkingInfo info;

    @NotNull
    private final StatusEntry mainEntry;
    private final int request;

    @Nullable
    private final StatusEntry secondEntry;
    private final int updateTimestamp;
    private final int version;

    @NotNull
    public static final Parcelable.Creator<HealthStatus> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<HealthStatus> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HealthStatus createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            MotionHealthStatus motionHealthStatusValueOf = MotionHealthStatus.valueOf(parcel.readString());
            MotionPostSportsStatus motionPostSportsStatusValueOf = parcel.readInt() == 0 ? null : MotionPostSportsStatus.valueOf(parcel.readString());
            int i2 = parcel.readInt();
            Parcelable.Creator<StatusEntry> creator = StatusEntry.CREATOR;
            StatusEntry statusEntryCreateFromParcel = creator.createFromParcel(parcel);
            StatusEntry statusEntryCreateFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(HealthCell.CREATOR.createFromParcel(parcel));
            }
            return new HealthStatus(i, motionHealthStatusValueOf, motionPostSportsStatusValueOf, i2, statusEntryCreateFromParcel, statusEntryCreateFromParcel2, arrayList, parcel.readInt() == 0 ? null : SportWorkingInfo.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : BaseHrInfo.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt() != 0 ? FatmaxData.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HealthStatus[] newArray(int i) {
            return new HealthStatus[i];
        }
    }

    public HealthStatus() {
        this(0, null, null, 0, null, null, null, null, null, 0, 0, 0, null, null, 16383, null);
    }

    /* renamed from: component1, reason: from getter */
    public final int getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    /* renamed from: component10, reason: from getter */
    public final int getRequest() {
        return this.request;
    }

    /* renamed from: component11, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* renamed from: component12, reason: from getter */
    public final int getBackIsInvalid() {
        return this.backIsInvalid;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getCurLangCode() {
        return this.curLangCode;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final FatmaxData getFatHrInfo() {
        return this.fatHrInfo;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final MotionHealthStatus getHealth() {
        return this.health;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final MotionPostSportsStatus getAfterMotion() {
        return this.afterMotion;
    }

    /* renamed from: component4, reason: from getter */
    public final int getAbnormalNum() {
        return this.abnormalNum;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final StatusEntry getMainEntry() {
        return this.mainEntry;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final StatusEntry getSecondEntry() {
        return this.secondEntry;
    }

    @NotNull
    public final List<HealthCell> component7() {
        return this.dataCell;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final SportWorkingInfo getInfo() {
        return this.info;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final BaseHrInfo getHrInfo() {
        return this.hrInfo;
    }

    @NotNull
    public final HealthStatus copy(int updateTimestamp, @NotNull MotionHealthStatus health, @Nullable MotionPostSportsStatus afterMotion, int abnormalNum, @NotNull StatusEntry mainEntry, @Nullable StatusEntry secondEntry, @NotNull List<HealthCell> dataCell, @Nullable SportWorkingInfo info, @Nullable BaseHrInfo hrInfo, int request, int version, int backIsInvalid, @NotNull String curLangCode, @Nullable FatmaxData fatHrInfo) {
        Intrinsics.checkNotNullParameter(health, "health");
        Intrinsics.checkNotNullParameter(mainEntry, "mainEntry");
        Intrinsics.checkNotNullParameter(dataCell, "dataCell");
        Intrinsics.checkNotNullParameter(curLangCode, "curLangCode");
        return new HealthStatus(updateTimestamp, health, afterMotion, abnormalNum, mainEntry, secondEntry, dataCell, info, hrInfo, request, version, backIsInvalid, curLangCode, fatHrInfo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthStatus)) {
            return false;
        }
        HealthStatus healthStatus = (HealthStatus) other;
        return this.updateTimestamp == healthStatus.updateTimestamp && this.health == healthStatus.health && this.afterMotion == healthStatus.afterMotion && this.abnormalNum == healthStatus.abnormalNum && Intrinsics.areEqual(this.mainEntry, healthStatus.mainEntry) && Intrinsics.areEqual(this.secondEntry, healthStatus.secondEntry) && Intrinsics.areEqual(this.dataCell, healthStatus.dataCell) && Intrinsics.areEqual(this.info, healthStatus.info) && Intrinsics.areEqual(this.hrInfo, healthStatus.hrInfo) && this.request == healthStatus.request && this.version == healthStatus.version && this.backIsInvalid == healthStatus.backIsInvalid && Intrinsics.areEqual(this.curLangCode, healthStatus.curLangCode) && Intrinsics.areEqual(this.fatHrInfo, healthStatus.fatHrInfo);
    }

    public final int getAbnormalNum() {
        return this.abnormalNum;
    }

    @Nullable
    public final MotionPostSportsStatus getAfterMotion() {
        return this.afterMotion;
    }

    public final int getBackIsInvalid() {
        return this.backIsInvalid;
    }

    @NotNull
    public final String getCurLangCode() {
        return this.curLangCode;
    }

    @NotNull
    public final List<HealthCell> getDataCell() {
        return this.dataCell;
    }

    @Nullable
    public final FatmaxData getFatHrInfo() {
        return this.fatHrInfo;
    }

    @NotNull
    public final MotionHealthStatus getHealth() {
        return this.health;
    }

    @Nullable
    public final BaseHrInfo getHrInfo() {
        return this.hrInfo;
    }

    @Nullable
    public final SportWorkingInfo getInfo() {
        return this.info;
    }

    @NotNull
    public final StatusEntry getMainEntry() {
        return this.mainEntry;
    }

    public final int getRequest() {
        return this.request;
    }

    @Nullable
    public final StatusEntry getSecondEntry() {
        return this.secondEntry;
    }

    public final int getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.updateTimestamp) * 31) + this.health.hashCode()) * 31;
        MotionPostSportsStatus motionPostSportsStatus = this.afterMotion;
        int iHashCode2 = (((((iHashCode + (motionPostSportsStatus == null ? 0 : motionPostSportsStatus.hashCode())) * 31) + Integer.hashCode(this.abnormalNum)) * 31) + this.mainEntry.hashCode()) * 31;
        StatusEntry statusEntry = this.secondEntry;
        int iHashCode3 = (((iHashCode2 + (statusEntry == null ? 0 : statusEntry.hashCode())) * 31) + this.dataCell.hashCode()) * 31;
        SportWorkingInfo sportWorkingInfo = this.info;
        int iHashCode4 = (iHashCode3 + (sportWorkingInfo == null ? 0 : sportWorkingInfo.hashCode())) * 31;
        BaseHrInfo baseHrInfo = this.hrInfo;
        int iHashCode5 = (((((((((iHashCode4 + (baseHrInfo == null ? 0 : baseHrInfo.hashCode())) * 31) + Integer.hashCode(this.request)) * 31) + Integer.hashCode(this.version)) * 31) + Integer.hashCode(this.backIsInvalid)) * 31) + this.curLangCode.hashCode()) * 31;
        FatmaxData fatmaxData = this.fatHrInfo;
        return iHashCode5 + (fatmaxData != null ? fatmaxData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HealthStatus(updateTimestamp=" + this.updateTimestamp + ", health=" + this.health + ", afterMotion=" + this.afterMotion + ", abnormalNum=" + this.abnormalNum + ", mainEntry=" + this.mainEntry + ", secondEntry=" + this.secondEntry + ", dataCell=" + this.dataCell + ", info=" + this.info + ", hrInfo=" + this.hrInfo + ", request=" + this.request + ", version=" + this.version + ", backIsInvalid=" + this.backIsInvalid + ", curLangCode=" + this.curLangCode + ", fatHrInfo=" + this.fatHrInfo + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.updateTimestamp);
        dest.writeString(this.health.name());
        MotionPostSportsStatus motionPostSportsStatus = this.afterMotion;
        if (motionPostSportsStatus == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(motionPostSportsStatus.name());
        }
        dest.writeInt(this.abnormalNum);
        this.mainEntry.writeToParcel(dest, flags);
        StatusEntry statusEntry = this.secondEntry;
        if (statusEntry == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            statusEntry.writeToParcel(dest, flags);
        }
        List<HealthCell> list = this.dataCell;
        dest.writeInt(list.size());
        Iterator<HealthCell> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        SportWorkingInfo sportWorkingInfo = this.info;
        if (sportWorkingInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            sportWorkingInfo.writeToParcel(dest, flags);
        }
        BaseHrInfo baseHrInfo = this.hrInfo;
        if (baseHrInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            baseHrInfo.writeToParcel(dest, flags);
        }
        dest.writeInt(this.request);
        dest.writeInt(this.version);
        dest.writeInt(this.backIsInvalid);
        dest.writeString(this.curLangCode);
        FatmaxData fatmaxData = this.fatHrInfo;
        if (fatmaxData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fatmaxData.writeToParcel(dest, flags);
        }
    }

    public HealthStatus(int i, @NotNull MotionHealthStatus health, @Nullable MotionPostSportsStatus motionPostSportsStatus, int i2, @NotNull StatusEntry mainEntry, @Nullable StatusEntry statusEntry, @NotNull List<HealthCell> dataCell, @Nullable SportWorkingInfo sportWorkingInfo, @Nullable BaseHrInfo baseHrInfo, int i3, int i4, int i5, @NotNull String curLangCode, @Nullable FatmaxData fatmaxData) {
        Intrinsics.checkNotNullParameter(health, "health");
        Intrinsics.checkNotNullParameter(mainEntry, "mainEntry");
        Intrinsics.checkNotNullParameter(dataCell, "dataCell");
        Intrinsics.checkNotNullParameter(curLangCode, "curLangCode");
        this.updateTimestamp = i;
        this.health = health;
        this.afterMotion = motionPostSportsStatus;
        this.abnormalNum = i2;
        this.mainEntry = mainEntry;
        this.secondEntry = statusEntry;
        this.dataCell = dataCell;
        this.info = sportWorkingInfo;
        this.hrInfo = baseHrInfo;
        this.request = i3;
        this.version = i4;
        this.backIsInvalid = i5;
        this.curLangCode = curLangCode;
        this.fatHrInfo = fatmaxData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ HealthStatus(int i, MotionHealthStatus motionHealthStatus, MotionPostSportsStatus motionPostSportsStatus, int i2, StatusEntry statusEntry, StatusEntry statusEntry2, List list, SportWorkingInfo sportWorkingInfo, BaseHrInfo baseHrInfo, int i3, int i4, int i5, String str, FatmaxData fatmaxData, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        StatusEntry statusEntry3;
        int i7 = (i6 & 1) != 0 ? 0 : i;
        MotionHealthStatus motionHealthStatus2 = (i6 & 2) != 0 ? MotionHealthStatus.H_NULL : motionHealthStatus;
        List list2 = null;
        Object[] objArr = 0;
        MotionPostSportsStatus motionPostSportsStatus2 = (i6 & 4) != 0 ? null : motionPostSportsStatus;
        int i8 = (i6 & 8) != 0 ? 0 : i2;
        if ((i6 & 16) != 0) {
            statusEntry3 = new StatusEntry(list2, 1, objArr == true ? 1 : 0);
        } else {
            statusEntry3 = statusEntry;
        }
        this(i7, motionHealthStatus2, motionPostSportsStatus2, i8, statusEntry3, (i6 & 32) != 0 ? null : statusEntry2, (i6 & 64) != 0 ? CollectionsKt.emptyList() : list, (i6 & 128) != 0 ? null : sportWorkingInfo, (i6 & 256) != 0 ? null : baseHrInfo, (i6 & 512) != 0 ? 0 : i3, (i6 & 1024) != 0 ? 0 : i4, (i6 & 2048) == 0 ? i5 : 0, (i6 & 4096) != 0 ? "" : str, (i6 & 8192) != 0 ? null : fatmaxData);
    }
}
