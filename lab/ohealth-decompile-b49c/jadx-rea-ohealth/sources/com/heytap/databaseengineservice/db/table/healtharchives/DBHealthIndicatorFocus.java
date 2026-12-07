package com.heytap.databaseengineservice.db.table.healtharchives;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b,\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 B2\u00020\u00012\u00020\u0002:\u0001BBo\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010*\u001a\u00020\u0004H\u0016J\b\u0010+\u001a\u00020\u0004H\u0016J\t\u0010,\u001a\u00020\u0004HÂ\u0003J\t\u0010-\u001a\u00020\u0004HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u00100\u001a\u00020\u0004HÆ\u0003J\t\u00101\u001a\u00020\nHÆ\u0003J\t\u00102\u001a\u00020\fHÆ\u0003J\t\u00103\u001a\u00020\fHÆ\u0003J\t\u00104\u001a\u00020\fHÆ\u0003J\t\u00105\u001a\u00020\nHÆ\u0003Jq\u00106\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00042\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\nHÆ\u0001J\u0006\u00107\u001a\u00020\fJ\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u00020\fHÖ\u0001J\u0016\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\fR\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R \u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001e\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001e\u0010\u000e\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R\u001e\u0010\u000f\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001f¨\u0006C"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthIndicatorFocus;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "indicatorName", "indicatorDetail", "owner", "summary", "dataCreatedTimestamp", "", "syncStatus", "", "updated", "deleted", "modifiedTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIIIJ)V", "getIndicatorName", "()Ljava/lang/String;", "setIndicatorName", "(Ljava/lang/String;)V", "getIndicatorDetail", "setIndicatorDetail", "getOwner", "setOwner", "getSummary", "setSummary", "getDataCreatedTimestamp", "()J", "setDataCreatedTimestamp", "(J)V", "getSyncStatus", "()I", "setSyncStatus", "(I)V", "getUpdated", "setUpdated", "getDeleted", "setDeleted", "getModifiedTimestamp", "setModifiedTimestamp", "getSsoid", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Entity(primaryKeys = {"ssoid", "indicator_name"}, tableName = DBHealthIndicatorFocus.TABLE_NAME)
/* loaded from: classes8.dex */
public final /* data */ class DBHealthIndicatorFocus extends SportHealthData implements Parcelable {

    @NotNull
    public static final String DATA_CREATED_TIMESTAMP = "data_created_timestamp";

    @NotNull
    public static final String DELETED = "deleted";

    @NotNull
    public static final String INDICATOR_DETAIL = "indicator_detail";

    @NotNull
    public static final String INDICATOR_NAME = "indicator_name";

    @NotNull
    public static final String INDICATOR_SUMMARY = "indicator_summary";

    @NotNull
    public static final String MODIFIED_TIMESTAMP = "modified_timestamp";

    @NotNull
    public static final String OWNER = "owner";

    @NotNull
    public static final String SSOID = "ssoid";

    @NotNull
    public static final String SYNC_STATUS = "sync_status";

    @NotNull
    public static final String TABLE_NAME = "DBHealthIndicatorFocus";

    @NotNull
    public static final String UPDATED = "updated";

    @ColumnInfo(name = "data_created_timestamp")
    private long dataCreatedTimestamp;

    @ColumnInfo(name = "deleted")
    private int deleted;

    @ColumnInfo(name = INDICATOR_DETAIL)
    @Nullable
    private String indicatorDetail;

    @ColumnInfo(name = "indicator_name")
    @NotNull
    private String indicatorName;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = "owner")
    @Nullable
    private String owner;

    @ColumnInfo(name = "ssoid")
    @NotNull
    private String ssoid;

    @ColumnInfo(name = INDICATOR_SUMMARY)
    @NotNull
    private String summary;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = "updated")
    private int updated;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DBHealthIndicatorFocus> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthIndicatorFocus$Companion;", "", "<init>", "()V", "TABLE_NAME", "", "SSOID", "INDICATOR_DETAIL", "INDICATOR_SUMMARY", "OWNER", "DATA_CREATED_TIMESTAMP", "INDICATOR_NAME", "SYNC_STATUS", "UPDATED", "DELETED", "MODIFIED_TIMESTAMP", "createTable", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String createTable() {
            String str = "create table if not exists DBHealthIndicatorFocus(ssoid TEXT not null,indicator_name TEXT not null,indicator_summary TEXT not null ,indicator_detail TEXT,owner TEXT,data_created_timestamp INTEGER not null,sync_status INTEGER NOT NULL,updated INTEGER NOT NULL,deleted INTEGER NOT NULL,modified_timestamp INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "indicator_name))";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DBHealthIndicatorFocus> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBHealthIndicatorFocus createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DBHealthIndicatorFocus(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBHealthIndicatorFocus[] newArray(int i) {
            return new DBHealthIndicatorFocus[i];
        }
    }

    public DBHealthIndicatorFocus() {
        this(null, null, null, null, null, 0L, 0, 0, 0, 0L, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    /* renamed from: component1, reason: from getter */
    private final String getSsoid() {
        return this.ssoid;
    }

    public static /* synthetic */ DBHealthIndicatorFocus copy$default(DBHealthIndicatorFocus dBHealthIndicatorFocus, String str, String str2, String str3, String str4, String str5, long j, int i, int i2, int i3, long j2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = dBHealthIndicatorFocus.ssoid;
        }
        if ((i4 & 2) != 0) {
            str2 = dBHealthIndicatorFocus.indicatorName;
        }
        if ((i4 & 4) != 0) {
            str3 = dBHealthIndicatorFocus.indicatorDetail;
        }
        if ((i4 & 8) != 0) {
            str4 = dBHealthIndicatorFocus.owner;
        }
        if ((i4 & 16) != 0) {
            str5 = dBHealthIndicatorFocus.summary;
        }
        if ((i4 & 32) != 0) {
            j = dBHealthIndicatorFocus.dataCreatedTimestamp;
        }
        if ((i4 & 64) != 0) {
            i = dBHealthIndicatorFocus.syncStatus;
        }
        if ((i4 & 128) != 0) {
            i2 = dBHealthIndicatorFocus.updated;
        }
        if ((i4 & 256) != 0) {
            i3 = dBHealthIndicatorFocus.deleted;
        }
        if ((i4 & 512) != 0) {
            j2 = dBHealthIndicatorFocus.modifiedTimestamp;
        }
        int i5 = i3;
        int i6 = i;
        long j3 = j;
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        return dBHealthIndicatorFocus.copy(str, str2, str8, str6, str7, j3, i6, i2, i5, j2);
    }

    @JvmStatic
    @NotNull
    public static final String createTable() {
        return INSTANCE.createTable();
    }

    /* renamed from: component10, reason: from getter */
    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getIndicatorName() {
        return this.indicatorName;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getIndicatorDetail() {
        return this.indicatorDetail;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getOwner() {
        return this.owner;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    /* renamed from: component6, reason: from getter */
    public final long getDataCreatedTimestamp() {
        return this.dataCreatedTimestamp;
    }

    /* renamed from: component7, reason: from getter */
    public final int getSyncStatus() {
        return this.syncStatus;
    }

    /* renamed from: component8, reason: from getter */
    public final int getUpdated() {
        return this.updated;
    }

    /* renamed from: component9, reason: from getter */
    public final int getDeleted() {
        return this.deleted;
    }

    @NotNull
    public final DBHealthIndicatorFocus copy(@NonNull @NotNull String ssoid, @NonNull @NotNull String indicatorName, @Nullable String indicatorDetail, @Nullable String owner, @NotNull String summary, long dataCreatedTimestamp, int syncStatus, int updated, int deleted, long modifiedTimestamp) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(indicatorName, "indicatorName");
        Intrinsics.checkNotNullParameter(summary, "summary");
        return new DBHealthIndicatorFocus(ssoid, indicatorName, indicatorDetail, owner, summary, dataCreatedTimestamp, syncStatus, updated, deleted, modifiedTimestamp);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DBHealthIndicatorFocus)) {
            return false;
        }
        DBHealthIndicatorFocus dBHealthIndicatorFocus = (DBHealthIndicatorFocus) other;
        return Intrinsics.areEqual(this.ssoid, dBHealthIndicatorFocus.ssoid) && Intrinsics.areEqual(this.indicatorName, dBHealthIndicatorFocus.indicatorName) && Intrinsics.areEqual(this.indicatorDetail, dBHealthIndicatorFocus.indicatorDetail) && Intrinsics.areEqual(this.owner, dBHealthIndicatorFocus.owner) && Intrinsics.areEqual(this.summary, dBHealthIndicatorFocus.summary) && this.dataCreatedTimestamp == dBHealthIndicatorFocus.dataCreatedTimestamp && this.syncStatus == dBHealthIndicatorFocus.syncStatus && this.updated == dBHealthIndicatorFocus.updated && this.deleted == dBHealthIndicatorFocus.deleted && this.modifiedTimestamp == dBHealthIndicatorFocus.modifiedTimestamp;
    }

    public final long getDataCreatedTimestamp() {
        return this.dataCreatedTimestamp;
    }

    public final int getDeleted() {
        return this.deleted;
    }

    @Nullable
    public final String getIndicatorDetail() {
        return this.indicatorDetail;
    }

    @NotNull
    public final String getIndicatorName() {
        return this.indicatorName;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @Nullable
    public final String getOwner() {
        return this.owner;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    @NotNull
    public final String getSummary() {
        return this.summary;
    }

    public final int getSyncStatus() {
        return this.syncStatus;
    }

    public final int getUpdated() {
        return this.updated;
    }

    public int hashCode() {
        int iHashCode = ((this.ssoid.hashCode() * 31) + this.indicatorName.hashCode()) * 31;
        String str = this.indicatorDetail;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.owner;
        return ((((((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.summary.hashCode()) * 31) + Long.hashCode(this.dataCreatedTimestamp)) * 31) + Integer.hashCode(this.syncStatus)) * 31) + Integer.hashCode(this.updated)) * 31) + Integer.hashCode(this.deleted)) * 31) + Long.hashCode(this.modifiedTimestamp);
    }

    public final void setDataCreatedTimestamp(long j) {
        this.dataCreatedTimestamp = j;
    }

    public final void setDeleted(int i) {
        this.deleted = i;
    }

    public final void setIndicatorDetail(@Nullable String str) {
        this.indicatorDetail = str;
    }

    public final void setIndicatorName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.indicatorName = str;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setOwner(@Nullable String str) {
        this.owner = str;
    }

    public final void setSummary(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.summary = str;
    }

    public final void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public final void setUpdated(int i) {
        this.updated = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "DBHealthIndicatorFocus(ssoid='" + this.ssoid + "', indicatorName=" + this.indicatorName + ", indicatorDetail='" + this.indicatorDetail + "', summary='" + this.summary + "',   owner='" + this.owner + "', dataCreatedTimestamp='" + this.dataCreatedTimestamp + "',  syncStatus='" + this.syncStatus + "', updated='" + this.updated + "', deleted='" + this.deleted + "',modifiedTimestamp='" + this.modifiedTimestamp + "')";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.indicatorName);
        dest.writeString(this.indicatorDetail);
        dest.writeString(this.owner);
        dest.writeString(this.summary);
        dest.writeLong(this.dataCreatedTimestamp);
        dest.writeInt(this.syncStatus);
        dest.writeInt(this.updated);
        dest.writeInt(this.deleted);
        dest.writeLong(this.modifiedTimestamp);
    }

    public /* synthetic */ DBHealthIndicatorFocus(String str, String str2, String str3, String str4, String str5, long j, int i, int i2, int i3, long j2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? null : str3, (i4 & 8) == 0 ? str4 : null, (i4 & 16) == 0 ? str5 : "", (i4 & 32) != 0 ? 0L : j, (i4 & 64) != 0 ? 0 : i, (i4 & 128) != 0 ? 0 : i2, (i4 & 256) == 0 ? i3 : 0, (i4 & 512) != 0 ? 0L : j2);
    }

    public DBHealthIndicatorFocus(@NonNull @NotNull String ssoid, @NonNull @NotNull String indicatorName, @Nullable String str, @Nullable String str2, @NotNull String summary, long j, int i, int i2, int i3, long j2) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(indicatorName, "indicatorName");
        Intrinsics.checkNotNullParameter(summary, "summary");
        this.ssoid = ssoid;
        this.indicatorName = indicatorName;
        this.indicatorDetail = str;
        this.owner = str2;
        this.summary = summary;
        this.dataCreatedTimestamp = j;
        this.syncStatus = i;
        this.updated = i2;
        this.deleted = i3;
        this.modifiedTimestamp = j2;
    }
}
