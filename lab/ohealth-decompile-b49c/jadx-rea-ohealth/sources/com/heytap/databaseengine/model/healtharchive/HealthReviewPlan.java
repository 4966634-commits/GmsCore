package com.heytap.databaseengine.model.healtharchive;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b5\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0099\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\b\u00105\u001a\u00020\u0006H\u0016J\t\u00106\u001a\u00020\u0004HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010=\u001a\u00020\u0004HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010@\u001a\u00020\u0010HÆ\u0003J\t\u0010A\u001a\u00020\u0010HÆ\u0003J\t\u0010B\u001a\u00020\u0010HÆ\u0003J\u009b\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0010HÆ\u0001J\u0006\u0010D\u001a\u00020\u0010J\u0013\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010HHÖ\u0003J\t\u0010I\u001a\u00020\u0010HÖ\u0001J\u0016\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u0010R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010\u0018R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001a\"\u0004\b,\u0010\u001cR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u0010\u0011\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\u001a\u0010\u0012\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010.\"\u0004\b4\u00100¨\u0006O"}, d2 = {"Lcom/heytap/databaseengine/model/healtharchive/HealthReviewPlan;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "dataId", "", "owner", "", "docId", "category", DBHealthReviewPlan.TITLE, "indicatorName", DBHealthReviewPlan.DEPARTMENT, "reviewTime", DBHealthReviewPlan.DESC, "calendarRemind", "state", "", "source", "ignoreState", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;III)V", "getDataId", "()J", "setDataId", "(J)V", "getOwner", "()Ljava/lang/String;", "setOwner", "(Ljava/lang/String;)V", "getDocId", "setDocId", "getCategory", "setCategory", "getTitle", "setTitle", "getIndicatorName", "setIndicatorName", "getDepartment", "setDepartment", "getReviewTime", "setReviewTime", "getDesc", "setDesc", "getCalendarRemind", "setCalendarRemind", "getState", "()I", "setState", "(I)V", "getSource", "setSource", "getIgnoreState", "setIgnoreState", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class HealthReviewPlan extends SportHealthData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<HealthReviewPlan> CREATOR = new Creator();

    @Nullable
    private String calendarRemind;

    @Nullable
    private String category;
    private long dataId;

    @Nullable
    private String department;

    @Nullable
    private String desc;

    @Nullable
    private String docId;
    private int ignoreState;

    @Nullable
    private String indicatorName;

    @Nullable
    private String owner;
    private long reviewTime;
    private int source;
    private int state;

    @Nullable
    private String title;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<HealthReviewPlan> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HealthReviewPlan createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HealthReviewPlan(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HealthReviewPlan[] newArray(int i) {
            return new HealthReviewPlan[i];
        }
    }

    public HealthReviewPlan() {
        this(0L, null, null, null, null, null, null, 0L, null, null, 0, 0, 0, 8191, null);
    }

    /* renamed from: component1, reason: from getter */
    public final long getDataId() {
        return this.dataId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getCalendarRemind() {
        return this.calendarRemind;
    }

    /* renamed from: component11, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* renamed from: component12, reason: from getter */
    public final int getSource() {
        return this.source;
    }

    /* renamed from: component13, reason: from getter */
    public final int getIgnoreState() {
        return this.ignoreState;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getOwner() {
        return this.owner;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getDocId() {
        return this.docId;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getIndicatorName() {
        return this.indicatorName;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getDepartment() {
        return this.department;
    }

    /* renamed from: component8, reason: from getter */
    public final long getReviewTime() {
        return this.reviewTime;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    @NotNull
    public final HealthReviewPlan copy(long dataId, @Nullable String owner, @Nullable String docId, @Nullable String category, @Nullable String title, @Nullable String indicatorName, @Nullable String department, long reviewTime, @Nullable String desc, @Nullable String calendarRemind, int state, int source, int ignoreState) {
        return new HealthReviewPlan(dataId, owner, docId, category, title, indicatorName, department, reviewTime, desc, calendarRemind, state, source, ignoreState);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthReviewPlan)) {
            return false;
        }
        HealthReviewPlan healthReviewPlan = (HealthReviewPlan) other;
        return this.dataId == healthReviewPlan.dataId && Intrinsics.areEqual(this.owner, healthReviewPlan.owner) && Intrinsics.areEqual(this.docId, healthReviewPlan.docId) && Intrinsics.areEqual(this.category, healthReviewPlan.category) && Intrinsics.areEqual(this.title, healthReviewPlan.title) && Intrinsics.areEqual(this.indicatorName, healthReviewPlan.indicatorName) && Intrinsics.areEqual(this.department, healthReviewPlan.department) && this.reviewTime == healthReviewPlan.reviewTime && Intrinsics.areEqual(this.desc, healthReviewPlan.desc) && Intrinsics.areEqual(this.calendarRemind, healthReviewPlan.calendarRemind) && this.state == healthReviewPlan.state && this.source == healthReviewPlan.source && this.ignoreState == healthReviewPlan.ignoreState;
    }

    @Nullable
    public final String getCalendarRemind() {
        return this.calendarRemind;
    }

    @Nullable
    public final String getCategory() {
        return this.category;
    }

    public final long getDataId() {
        return this.dataId;
    }

    @Nullable
    public final String getDepartment() {
        return this.department;
    }

    @Nullable
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    public final String getDocId() {
        return this.docId;
    }

    public final int getIgnoreState() {
        return this.ignoreState;
    }

    @Nullable
    public final String getIndicatorName() {
        return this.indicatorName;
    }

    @Nullable
    public final String getOwner() {
        return this.owner;
    }

    public final long getReviewTime() {
        return this.reviewTime;
    }

    public final int getSource() {
        return this.source;
    }

    public final int getState() {
        return this.state;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.dataId) * 31;
        String str = this.owner;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.docId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.category;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.indicatorName;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.department;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + Long.hashCode(this.reviewTime)) * 31;
        String str7 = this.desc;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.calendarRemind;
        return ((((((iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31) + Integer.hashCode(this.state)) * 31) + Integer.hashCode(this.source)) * 31) + Integer.hashCode(this.ignoreState);
    }

    public final void setCalendarRemind(@Nullable String str) {
        this.calendarRemind = str;
    }

    public final void setCategory(@Nullable String str) {
        this.category = str;
    }

    public final void setDataId(long j) {
        this.dataId = j;
    }

    public final void setDepartment(@Nullable String str) {
        this.department = str;
    }

    public final void setDesc(@Nullable String str) {
        this.desc = str;
    }

    public final void setDocId(@Nullable String str) {
        this.docId = str;
    }

    public final void setIgnoreState(int i) {
        this.ignoreState = i;
    }

    public final void setIndicatorName(@Nullable String str) {
        this.indicatorName = str;
    }

    public final void setOwner(@Nullable String str) {
        this.owner = str;
    }

    public final void setReviewTime(long j) {
        this.reviewTime = j;
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "HealthReviewPlan( dataId='" + this.dataId + "', owner='" + this.owner + "', docId='" + this.docId + "', category='" + this.category + "', title='" + this.title + "', indicatorName='" + this.indicatorName + "', department='" + this.department + "', reviewTime='" + this.reviewTime + "', desc='" + this.desc + "', calendarRemind='" + this.calendarRemind + "', state='" + this.state + "', source='" + this.source + "', ignoreState='" + this.ignoreState + "')";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.dataId);
        dest.writeString(this.owner);
        dest.writeString(this.docId);
        dest.writeString(this.category);
        dest.writeString(this.title);
        dest.writeString(this.indicatorName);
        dest.writeString(this.department);
        dest.writeLong(this.reviewTime);
        dest.writeString(this.desc);
        dest.writeString(this.calendarRemind);
        dest.writeInt(this.state);
        dest.writeInt(this.source);
        dest.writeInt(this.ignoreState);
    }

    public /* synthetic */ HealthReviewPlan(long j, String str, String str2, String str3, String str4, String str5, String str6, long j2, String str7, String str8, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0L : j, (i4 & 2) != 0 ? null : str, (i4 & 4) != 0 ? null : str2, (i4 & 8) != 0 ? null : str3, (i4 & 16) != 0 ? null : str4, (i4 & 32) != 0 ? null : str5, (i4 & 64) != 0 ? null : str6, (i4 & 128) == 0 ? j2 : 0L, (i4 & 256) != 0 ? null : str7, (i4 & 512) == 0 ? str8 : null, (i4 & 1024) != 0 ? -1 : i, (i4 & 2048) != 0 ? 0 : i2, (i4 & 4096) != 0 ? 0 : i3);
    }

    public HealthReviewPlan(long j, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, long j2, @Nullable String str7, @Nullable String str8, int i, int i2, int i3) {
        this.dataId = j;
        this.owner = str;
        this.docId = str2;
        this.category = str3;
        this.title = str4;
        this.indicatorName = str5;
        this.department = str6;
        this.reviewTime = j2;
        this.desc = str7;
        this.calendarRemind = str8;
        this.state = i;
        this.source = i2;
        this.ignoreState = i3;
    }
}
