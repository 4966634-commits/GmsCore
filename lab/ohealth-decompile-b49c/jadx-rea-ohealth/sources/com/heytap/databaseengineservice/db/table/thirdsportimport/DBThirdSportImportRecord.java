package com.heytap.databaseengineservice.db.table.thirdsportimport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.accessory.file.model.Constant;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0001DBi\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010*\u001a\u00020\u0004H\u0016J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0004J\t\u0010.\u001a\u00020\u0004HÂ\u0003J\t\u0010/\u001a\u00020\u0004HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u00102\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u00103\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u00104\u001a\u00020\u0004HÆ\u0003J\t\u00105\u001a\u00020\rHÆ\u0003J\t\u00106\u001a\u00020\bHÆ\u0003Jp\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u00108J\u0006\u00109\u001a\u00020\bJ\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010=HÖ\u0003J\t\u0010>\u001a\u00020\bHÖ\u0001J\t\u0010?\u001a\u00020\u0004HÖ\u0001J\u0016\u0010@\u001a\u00020,2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\bR\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\"\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR \u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010\u0014R\u001e\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u0014R\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006E"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/thirdsportimport/DBThirdSportImportRecord;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "sportClientIdList", "fileName", Constant.FILE_SIZE, "", "fileSource", "batchId", "fileType", "operationTime", "", "syncStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;JI)V", "getSportClientIdList", "()Ljava/lang/String;", "setSportClientIdList", "(Ljava/lang/String;)V", "getFileName", "setFileName", "getFileSize", "()Ljava/lang/Integer;", "setFileSize", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getFileSource", "setFileSource", "getBatchId", "setBatchId", "getFileType", "setFileType", "getOperationTime", "()J", "setOperationTime", "(J)V", "getSyncStatus", "()I", "setSyncStatus", "(I)V", "getSsoid", "setSsoid", "", "mSsoid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;JI)Lcom/heytap/databaseengineservice/db/table/thirdsportimport/DBThirdSportImportRecord;", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Entity(primaryKeys = {"ssoid", DBThirdSportImportRecord.OPERATION_TIME, DBThirdSportImportRecord.FILE_TYPE}, tableName = DBThirdSportImportRecord.TABLE_NAME)
/* loaded from: classes8.dex */
public final /* data */ class DBThirdSportImportRecord extends SportHealthData implements Parcelable {

    @NotNull
    public static final String BATCH_ID = "batch_id";

    @NotNull
    public static final String FILE_NAME = "file_name";

    @NotNull
    public static final String FILE_SIZE = "file_size";

    @NotNull
    public static final String FILE_SOURCE = "file_source";

    @NotNull
    public static final String FILE_TYPE = "file_type";

    @NotNull
    public static final String OPERATION_TIME = "operation_time";

    @NotNull
    public static final String SPORT_CLIENT_ID_LIST = "sport_client_id_list";

    @NotNull
    public static final String SSOID = "ssoid";

    @NotNull
    public static final String SYNC_STATUS = "sync_status";

    @NotNull
    public static final String TABLE_NAME = "DBThirdSportImportRecord";

    @ColumnInfo(name = BATCH_ID)
    @Nullable
    private String batchId;

    @ColumnInfo(name = "file_name")
    @Nullable
    private String fileName;

    @ColumnInfo(name = FILE_SIZE)
    @Nullable
    private Integer fileSize;

    @ColumnInfo(name = "file_source")
    @Nullable
    private Integer fileSource;

    @ColumnInfo(name = FILE_TYPE)
    @NotNull
    private String fileType;

    @ColumnInfo(name = OPERATION_TIME)
    private long operationTime;

    @ColumnInfo(name = SPORT_CLIENT_ID_LIST)
    @NotNull
    private String sportClientIdList;

    @ColumnInfo(name = "ssoid")
    @NotNull
    private String ssoid;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DBThirdSportImportRecord> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/thirdsportimport/DBThirdSportImportRecord$Companion;", "", "<init>", "()V", "TABLE_NAME", "", "SSOID", "SPORT_CLIENT_ID_LIST", "FILE_NAME", "FILE_SIZE", "FILE_SOURCE", "BATCH_ID", "FILE_TYPE", "OPERATION_TIME", "SYNC_STATUS", "createTable", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String createTable() {
            String str = "create table if not exists DBThirdSportImportRecord(ssoid TEXT not null,sport_client_id_list TEXT not null,file_name TEXT,file_size INTEGER,file_source INTEGER,batch_id TEXT,file_type TEXT not null,operation_time INTEGER not null,sync_status INTEGER not null default 0,primary key(ssoid" + Consistents.CONTACT_DOS + DBThirdSportImportRecord.OPERATION_TIME + Consistents.CONTACT_DOS + DBThirdSportImportRecord.FILE_TYPE + "))";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DBThirdSportImportRecord> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBThirdSportImportRecord createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DBThirdSportImportRecord(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBThirdSportImportRecord[] newArray(int i) {
            return new DBThirdSportImportRecord[i];
        }
    }

    public DBThirdSportImportRecord() {
        this(null, null, null, null, null, null, null, 0L, 0, 511, null);
    }

    /* renamed from: component1, reason: from getter */
    private final String getSsoid() {
        return this.ssoid;
    }

    public static /* synthetic */ DBThirdSportImportRecord copy$default(DBThirdSportImportRecord dBThirdSportImportRecord, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dBThirdSportImportRecord.ssoid;
        }
        if ((i2 & 2) != 0) {
            str2 = dBThirdSportImportRecord.sportClientIdList;
        }
        if ((i2 & 4) != 0) {
            str3 = dBThirdSportImportRecord.fileName;
        }
        if ((i2 & 8) != 0) {
            num = dBThirdSportImportRecord.fileSize;
        }
        if ((i2 & 16) != 0) {
            num2 = dBThirdSportImportRecord.fileSource;
        }
        if ((i2 & 32) != 0) {
            str4 = dBThirdSportImportRecord.batchId;
        }
        if ((i2 & 64) != 0) {
            str5 = dBThirdSportImportRecord.fileType;
        }
        if ((i2 & 128) != 0) {
            j = dBThirdSportImportRecord.operationTime;
        }
        if ((i2 & 256) != 0) {
            i = dBThirdSportImportRecord.syncStatus;
        }
        int i3 = i;
        long j2 = j;
        String str6 = str4;
        String str7 = str5;
        Integer num3 = num2;
        String str8 = str3;
        return dBThirdSportImportRecord.copy(str, str2, str8, num, num3, str6, str7, j2, i3);
    }

    @JvmStatic
    @NotNull
    public static final String createTable() {
        return INSTANCE.createTable();
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSportClientIdList() {
        return this.sportClientIdList;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getFileSize() {
        return this.fileSize;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Integer getFileSource() {
        return this.fileSource;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getBatchId() {
        return this.batchId;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getFileType() {
        return this.fileType;
    }

    /* renamed from: component8, reason: from getter */
    public final long getOperationTime() {
        return this.operationTime;
    }

    /* renamed from: component9, reason: from getter */
    public final int getSyncStatus() {
        return this.syncStatus;
    }

    @NotNull
    public final DBThirdSportImportRecord copy(@NotNull String ssoid, @NotNull String sportClientIdList, @Nullable String fileName, @Nullable Integer fileSize, @Nullable Integer fileSource, @Nullable String batchId, @NotNull String fileType, long operationTime, int syncStatus) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(sportClientIdList, "sportClientIdList");
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        return new DBThirdSportImportRecord(ssoid, sportClientIdList, fileName, fileSize, fileSource, batchId, fileType, operationTime, syncStatus);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DBThirdSportImportRecord)) {
            return false;
        }
        DBThirdSportImportRecord dBThirdSportImportRecord = (DBThirdSportImportRecord) other;
        return Intrinsics.areEqual(this.ssoid, dBThirdSportImportRecord.ssoid) && Intrinsics.areEqual(this.sportClientIdList, dBThirdSportImportRecord.sportClientIdList) && Intrinsics.areEqual(this.fileName, dBThirdSportImportRecord.fileName) && Intrinsics.areEqual(this.fileSize, dBThirdSportImportRecord.fileSize) && Intrinsics.areEqual(this.fileSource, dBThirdSportImportRecord.fileSource) && Intrinsics.areEqual(this.batchId, dBThirdSportImportRecord.batchId) && Intrinsics.areEqual(this.fileType, dBThirdSportImportRecord.fileType) && this.operationTime == dBThirdSportImportRecord.operationTime && this.syncStatus == dBThirdSportImportRecord.syncStatus;
    }

    @Nullable
    public final String getBatchId() {
        return this.batchId;
    }

    @Nullable
    public final String getFileName() {
        return this.fileName;
    }

    @Nullable
    public final Integer getFileSize() {
        return this.fileSize;
    }

    @Nullable
    public final Integer getFileSource() {
        return this.fileSource;
    }

    @NotNull
    public final String getFileType() {
        return this.fileType;
    }

    public final long getOperationTime() {
        return this.operationTime;
    }

    @NotNull
    public final String getSportClientIdList() {
        return this.sportClientIdList;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    public final int getSyncStatus() {
        return this.syncStatus;
    }

    public int hashCode() {
        int iHashCode = ((this.ssoid.hashCode() * 31) + this.sportClientIdList.hashCode()) * 31;
        String str = this.fileName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.fileSize;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.fileSource;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.batchId;
        return ((((((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.fileType.hashCode()) * 31) + Long.hashCode(this.operationTime)) * 31) + Integer.hashCode(this.syncStatus);
    }

    public final void setBatchId(@Nullable String str) {
        this.batchId = str;
    }

    public final void setFileName(@Nullable String str) {
        this.fileName = str;
    }

    public final void setFileSize(@Nullable Integer num) {
        this.fileSize = num;
    }

    public final void setFileSource(@Nullable Integer num) {
        this.fileSource = num;
    }

    public final void setFileType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fileType = str;
    }

    public final void setOperationTime(long j) {
        this.operationTime = j;
    }

    public final void setSportClientIdList(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sportClientIdList = str;
    }

    public final void setSsoid(@NotNull String mSsoid) {
        Intrinsics.checkNotNullParameter(mSsoid, "mSsoid");
        this.ssoid = mSsoid;
    }

    public final void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "DBThirdSportImportRecord(ssoid=" + this.ssoid + ", sportClientIdList=" + this.sportClientIdList + ", fileName=" + this.fileName + ", fileSize=" + this.fileSize + ", fileSource=" + this.fileSource + ", batchId=" + this.batchId + ", fileType=" + this.fileType + ", operationTime=" + this.operationTime + ", syncStatus=" + this.syncStatus + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.sportClientIdList);
        dest.writeString(this.fileName);
        Integer num = this.fileSize;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.fileSource;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.batchId);
        dest.writeString(this.fileType);
        dest.writeLong(this.operationTime);
        dest.writeInt(this.syncStatus);
    }

    public /* synthetic */ DBThirdSportImportRecord(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, long j, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? HttpUrl.PATH_SEGMENT_ENCODE_SET_URI : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : num2, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? 0L : j, (i2 & 256) != 0 ? 0 : i);
    }

    public DBThirdSportImportRecord(@NotNull String ssoid, @NotNull String sportClientIdList, @Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable String str2, @NotNull String fileType, long j, int i) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(sportClientIdList, "sportClientIdList");
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        this.ssoid = ssoid;
        this.sportClientIdList = sportClientIdList;
        this.fileName = str;
        this.fileSize = num;
        this.fileSource = num2;
        this.batchId = str2;
        this.fileType = fileType;
        this.operationTime = j;
        this.syncStatus = i;
    }
}
