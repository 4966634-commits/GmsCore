package com.heytap.databaseengineservice.db.table.healtharchives;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.health.connect.client.records.Vo2MaxRecord;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b,\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 F2\u00020\u00012\u00020\u0002:\u0001FB\u007f\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0003\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010-\u001a\u00020\u0004H\u0016J\b\u0010.\u001a\u00020\u0004H\u0016J\t\u0010/\u001a\u00020\u0004HÂ\u0003J\t\u00100\u001a\u00020\u0004HÆ\u0003J\t\u00101\u001a\u00020\u0004HÆ\u0003J\t\u00102\u001a\u00020\u0004HÆ\u0003J\t\u00103\u001a\u00020\tHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u00109\u001a\u00020\u0010HÆ\u0003J\u0081\u0001\u0010:\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00042\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0006\u0010;\u001a\u00020\tJ\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010?HÖ\u0003J\t\u0010@\u001a\u00020\tHÖ\u0001J\u0016\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\tR\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001e\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R \u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R \u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R \u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u0016R\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006G"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthArchiveFile;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "fileClintID", "fileName", "docId", "index", "", "originalUrl", "localPath", "cropUrl", "enhanceUrl", "imageUrl", "modifiedTimestamp", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getFileClintID", "()Ljava/lang/String;", "setFileClintID", "(Ljava/lang/String;)V", "getFileName", "setFileName", "getDocId", "setDocId", "getIndex", "()I", "setIndex", "(I)V", "getOriginalUrl", "setOriginalUrl", "getLocalPath", "setLocalPath", "getCropUrl", "setCropUrl", "getEnhanceUrl", "setEnhanceUrl", "getImageUrl", "setImageUrl", "getModifiedTimestamp", "()J", "setModifiedTimestamp", "(J)V", "getSsoid", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Entity(primaryKeys = {"ssoid", DBHealthArchiveFile.CLIENT_FILE_ID}, tableName = DBHealthArchiveFile.TABLE_NAME)
/* loaded from: classes8.dex */
public final /* data */ class DBHealthArchiveFile extends SportHealthData implements Parcelable {

    @NotNull
    public static final String CLIENT_FILE_ID = "client_file_id";

    @NotNull
    public static final String CROP_URI = "crop_uri";

    @NotNull
    public static final String DOC_ID = "doc_id";

    @NotNull
    public static final String ENHANCE_URI = "enhance_uri";

    @NotNull
    public static final String FILE_NAME = "file_name";

    @NotNull
    public static final String IMAGE_URI = "image_uri";

    @NotNull
    public static final String INDEX = "file_index";

    @NotNull
    public static final String LOCAL_PATH = "local_path";

    @NotNull
    public static final String MODIFIED_TIMESTAMP = "modified_timestamp";

    @NotNull
    public static final String ORIGINAL_URI = "original_uri";

    @NotNull
    public static final String SSOID = "ssoid";

    @NotNull
    public static final String TABLE_NAME = "DBHealthArchiveFile";

    @ColumnInfo(name = CROP_URI)
    @Nullable
    private String cropUrl;

    @ColumnInfo(name = "doc_id")
    @NotNull
    private String docId;

    @ColumnInfo(name = ENHANCE_URI)
    @Nullable
    private String enhanceUrl;

    @ColumnInfo(name = CLIENT_FILE_ID)
    @NotNull
    private String fileClintID;

    @ColumnInfo(name = "file_name")
    @NotNull
    private String fileName;

    @ColumnInfo(name = IMAGE_URI)
    @Nullable
    private String imageUrl;

    @ColumnInfo(name = "file_index")
    private int index;

    @ColumnInfo(name = LOCAL_PATH)
    @Nullable
    private String localPath;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = ORIGINAL_URI)
    @Nullable
    private String originalUrl;

    @ColumnInfo(name = "ssoid")
    @NotNull
    private String ssoid;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DBHealthArchiveFile> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthArchiveFile$Companion;", "", "<init>", "()V", "TABLE_NAME", "", "SSOID", "CLIENT_FILE_ID", "FILE_NAME", "DOC_ID", "INDEX", "ORIGINAL_URI", "LOCAL_PATH", "CROP_URI", "ENHANCE_URI", "IMAGE_URI", "MODIFIED_TIMESTAMP", "createTable", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String createTable() {
            String str = "create table if not exists DBHealthArchiveFile(ssoid TEXT not null,client_file_id TEXT not null,file_name TEXT not null,doc_id TEXT not null,file_index INTEGER not null,original_uri TEXT,local_path TEXT,crop_uri TEXT,enhance_uri TEXT,image_uri TEXT,modified_timestamp INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + DBHealthArchiveFile.CLIENT_FILE_ID + "))";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DBHealthArchiveFile> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBHealthArchiveFile createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DBHealthArchiveFile(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBHealthArchiveFile[] newArray(int i) {
            return new DBHealthArchiveFile[i];
        }
    }

    public DBHealthArchiveFile() {
        this(null, null, null, null, 0, null, null, null, null, null, 0L, 2047, null);
    }

    /* renamed from: component1, reason: from getter */
    private final String getSsoid() {
        return this.ssoid;
    }

    public static /* synthetic */ DBHealthArchiveFile copy$default(DBHealthArchiveFile dBHealthArchiveFile, String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, String str8, String str9, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dBHealthArchiveFile.ssoid;
        }
        if ((i2 & 2) != 0) {
            str2 = dBHealthArchiveFile.fileClintID;
        }
        if ((i2 & 4) != 0) {
            str3 = dBHealthArchiveFile.fileName;
        }
        if ((i2 & 8) != 0) {
            str4 = dBHealthArchiveFile.docId;
        }
        if ((i2 & 16) != 0) {
            i = dBHealthArchiveFile.index;
        }
        if ((i2 & 32) != 0) {
            str5 = dBHealthArchiveFile.originalUrl;
        }
        if ((i2 & 64) != 0) {
            str6 = dBHealthArchiveFile.localPath;
        }
        if ((i2 & 128) != 0) {
            str7 = dBHealthArchiveFile.cropUrl;
        }
        if ((i2 & 256) != 0) {
            str8 = dBHealthArchiveFile.enhanceUrl;
        }
        if ((i2 & 512) != 0) {
            str9 = dBHealthArchiveFile.imageUrl;
        }
        if ((i2 & 1024) != 0) {
            j = dBHealthArchiveFile.modifiedTimestamp;
        }
        long j2 = j;
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        int i3 = i;
        String str14 = str5;
        return dBHealthArchiveFile.copy(str, str2, str3, str4, i3, str14, str12, str13, str10, str11, j2);
    }

    @JvmStatic
    @NotNull
    public static final String createTable() {
        return INSTANCE.createTable();
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* renamed from: component11, reason: from getter */
    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getFileClintID() {
        return this.fileClintID;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getDocId() {
        return this.docId;
    }

    /* renamed from: component5, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getOriginalUrl() {
        return this.originalUrl;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getLocalPath() {
        return this.localPath;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getCropUrl() {
        return this.cropUrl;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getEnhanceUrl() {
        return this.enhanceUrl;
    }

    @NotNull
    public final DBHealthArchiveFile copy(@NonNull @NotNull String ssoid, @NonNull @NotNull String fileClintID, @NonNull @NotNull String fileName, @NonNull @NotNull String docId, @NonNull int index, @Nullable String originalUrl, @Nullable String localPath, @Nullable String cropUrl, @Nullable String enhanceUrl, @Nullable String imageUrl, long modifiedTimestamp) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(fileClintID, "fileClintID");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(docId, "docId");
        return new DBHealthArchiveFile(ssoid, fileClintID, fileName, docId, index, originalUrl, localPath, cropUrl, enhanceUrl, imageUrl, modifiedTimestamp);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DBHealthArchiveFile)) {
            return false;
        }
        DBHealthArchiveFile dBHealthArchiveFile = (DBHealthArchiveFile) other;
        return Intrinsics.areEqual(this.ssoid, dBHealthArchiveFile.ssoid) && Intrinsics.areEqual(this.fileClintID, dBHealthArchiveFile.fileClintID) && Intrinsics.areEqual(this.fileName, dBHealthArchiveFile.fileName) && Intrinsics.areEqual(this.docId, dBHealthArchiveFile.docId) && this.index == dBHealthArchiveFile.index && Intrinsics.areEqual(this.originalUrl, dBHealthArchiveFile.originalUrl) && Intrinsics.areEqual(this.localPath, dBHealthArchiveFile.localPath) && Intrinsics.areEqual(this.cropUrl, dBHealthArchiveFile.cropUrl) && Intrinsics.areEqual(this.enhanceUrl, dBHealthArchiveFile.enhanceUrl) && Intrinsics.areEqual(this.imageUrl, dBHealthArchiveFile.imageUrl) && this.modifiedTimestamp == dBHealthArchiveFile.modifiedTimestamp;
    }

    @Nullable
    public final String getCropUrl() {
        return this.cropUrl;
    }

    @NotNull
    public final String getDocId() {
        return this.docId;
    }

    @Nullable
    public final String getEnhanceUrl() {
        return this.enhanceUrl;
    }

    @NotNull
    public final String getFileClintID() {
        return this.fileClintID;
    }

    @NotNull
    public final String getFileName() {
        return this.fileName;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final int getIndex() {
        return this.index;
    }

    @Nullable
    public final String getLocalPath() {
        return this.localPath;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @Nullable
    public final String getOriginalUrl() {
        return this.originalUrl;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.ssoid.hashCode() * 31) + this.fileClintID.hashCode()) * 31) + this.fileName.hashCode()) * 31) + this.docId.hashCode()) * 31) + Integer.hashCode(this.index)) * 31;
        String str = this.originalUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.localPath;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cropUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.enhanceUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.imageUrl;
        return ((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + Long.hashCode(this.modifiedTimestamp);
    }

    public final void setCropUrl(@Nullable String str) {
        this.cropUrl = str;
    }

    public final void setDocId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.docId = str;
    }

    public final void setEnhanceUrl(@Nullable String str) {
        this.enhanceUrl = str;
    }

    public final void setFileClintID(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fileClintID = str;
    }

    public final void setFileName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fileName = str;
    }

    public final void setImageUrl(@Nullable String str) {
        this.imageUrl = str;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setLocalPath(@Nullable String str) {
        this.localPath = str;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setOriginalUrl(@Nullable String str) {
        this.originalUrl = str;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "DBHealthArchiveFile(ssoid='" + this.ssoid + "', fileClintID='" + this.fileClintID + "', fileName='" + this.fileName + "', docId='" + this.docId + "', index='" + this.index + "', originalUrl='" + this.originalUrl + "', localPath=" + this.localPath + ", cropUrl='" + this.cropUrl + "', enhanceUrl='" + this.enhanceUrl + "', imageUrl='" + this.imageUrl + "', modifiedTimestamp='" + this.modifiedTimestamp + "')";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.fileClintID);
        dest.writeString(this.fileName);
        dest.writeString(this.docId);
        dest.writeInt(this.index);
        dest.writeString(this.originalUrl);
        dest.writeString(this.localPath);
        dest.writeString(this.cropUrl);
        dest.writeString(this.enhanceUrl);
        dest.writeString(this.imageUrl);
        dest.writeLong(this.modifiedTimestamp);
    }

    public /* synthetic */ DBHealthArchiveFile(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, String str8, String str9, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : str7, (i2 & 256) != 0 ? null : str8, (i2 & 512) != 0 ? null : str9, (i2 & 1024) != 0 ? 0L : j);
    }

    public DBHealthArchiveFile(@NonNull @NotNull String ssoid, @NonNull @NotNull String fileClintID, @NonNull @NotNull String fileName, @NonNull @NotNull String docId, @NonNull int i, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, long j) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(fileClintID, "fileClintID");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(docId, "docId");
        this.ssoid = ssoid;
        this.fileClintID = fileClintID;
        this.fileName = fileName;
        this.docId = docId;
        this.index = i;
        this.originalUrl = str;
        this.localPath = str2;
        this.cropUrl = str3;
        this.enhanceUrl = str4;
        this.imageUrl = str5;
        this.modifiedTimestamp = j;
    }
}
