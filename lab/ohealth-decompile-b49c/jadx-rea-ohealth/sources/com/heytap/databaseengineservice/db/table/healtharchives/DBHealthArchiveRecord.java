package com.heytap.databaseengineservice.db.table.healtharchives;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\bf\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u0082\u00012\u00020\u00012\u00020\u0002:\u0002\u0082\u0001B§\u0002\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u001c\u001a\u00020\b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\b\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b \u0010!J\b\u0010Z\u001a\u00020\u0004H\u0016J\b\u0010[\u001a\u00020\u0004H\u0016J\t\u0010\\\u001a\u00020\u0004HÂ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010^\u001a\u00020\u0004HÆ\u0003J\t\u0010_\u001a\u00020\bHÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010a\u001a\u00020\bHÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010h\u001a\u00020\u0012HÆ\u0003J\t\u0010i\u001a\u00020\u0012HÆ\u0003J\t\u0010j\u001a\u00020\bHÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010o\u001a\u00020\u0012HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010r\u001a\u00020\bHÆ\u0003J\t\u0010s\u001a\u00020\bHÆ\u0003J\t\u0010t\u001a\u00020\bHÆ\u0003J\t\u0010u\u001a\u00020\u0012HÆ\u0003J©\u0002\u0010v\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00122\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u001d\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\b2\b\b\u0002\u0010\u001f\u001a\u00020\u0012HÆ\u0001J\u0006\u0010w\u001a\u00020\bJ\u0013\u0010x\u001a\u00020y2\b\u0010z\u001a\u0004\u0018\u00010{HÖ\u0003J\t\u0010|\u001a\u00020\bHÖ\u0001J\u0018\u0010}\u001a\u00020~2\u0007\u0010\u007f\u001a\u00030\u0080\u00012\u0007\u0010\u0081\u0001\u001a\u00020\bR\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010#\"\u0004\b-\u0010%R\u001e\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R \u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010#\"\u0004\b1\u0010%R \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010#\"\u0004\b3\u0010%R \u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010#\"\u0004\b5\u0010%R \u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010#\"\u0004\b7\u0010%R \u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010#\"\u0004\b9\u0010%R \u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010#\"\u0004\b;\u0010%R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001e\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010=\"\u0004\bA\u0010?R\u001e\u0010\u0014\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010)\"\u0004\bC\u0010+R \u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010#\"\u0004\bE\u0010%R \u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010#\"\u0004\bG\u0010%R \u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010#\"\u0004\bI\u0010%R \u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010#\"\u0004\bK\u0010%R\u001e\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010=\"\u0004\bM\u0010?R \u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010#\"\u0004\bO\u0010%R \u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010#\"\u0004\bQ\u0010%R\u001e\u0010\u001c\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010)\"\u0004\bS\u0010+R\u001e\u0010\u001d\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010)\"\u0004\bU\u0010+R\u001e\u0010\u001e\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010)\"\u0004\bW\u0010+R\u001e\u0010\u001f\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010=\"\u0004\bY\u0010?¨\u0006\u0083\u0001"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthArchiveRecord;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "name", "docId", "fileSource", "", "type", "archiveType", "owner", "age", DBTableConstants.DBFamilyMemberInfoTable.SEX, "institute", "structData", "clientFileList", "dataCreatedTimestamp", "", "uploadTimestamp", "tag", "originalTitle", "simplifyTitle", "imgUrl", "analysis", "analysisTimestamp", "suggestion", "guessQuestions", "syncStatus", "updated", "deleted", "modifiedTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;IIIJ)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getDocId", "setDocId", "getFileSource", "()I", "setFileSource", "(I)V", "getType", "setType", "getArchiveType", "setArchiveType", "getOwner", "setOwner", "getAge", "setAge", "getSex", "setSex", "getInstitute", "setInstitute", "getStructData", "setStructData", "getClientFileList", "setClientFileList", "getDataCreatedTimestamp", "()J", "setDataCreatedTimestamp", "(J)V", "getUploadTimestamp", "setUploadTimestamp", "getTag", "setTag", "getOriginalTitle", "setOriginalTitle", "getSimplifyTitle", "setSimplifyTitle", "getImgUrl", "setImgUrl", "getAnalysis", "setAnalysis", "getAnalysisTimestamp", "setAnalysisTimestamp", "getSuggestion", "setSuggestion", "getGuessQuestions", "setGuessQuestions", "getSyncStatus", "setSyncStatus", "getUpdated", "setUpdated", "getDeleted", "setDeleted", "getModifiedTimestamp", "setModifiedTimestamp", "getSsoid", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Entity(primaryKeys = {"ssoid", "doc_id"}, tableName = "DBHealthArchiveRecord")
/* loaded from: classes8.dex */
public final /* data */ class DBHealthArchiveRecord extends SportHealthData implements Parcelable {

    @NotNull
    public static final String AGE = "age";

    @NotNull
    public static final String ANALYSIS = "analysis";

    @NotNull
    public static final String ANALYSIS_TIMESTAMP = "analysis_timestamp";

    @NotNull
    public static final String ARCHIVE_TYPE = "archive_type";

    @NotNull
    public static final String CLIENT_FILE_LIST = "client_file_list";

    @NotNull
    public static final String DATA_CREATED_TIMESTAMP = "data_created_timestamp";

    @NotNull
    public static final String DELETED = "deleted";

    @NotNull
    public static final String DOC_ID = "doc_id";

    @NotNull
    public static final String FILE_SOURCE = "file_source";

    @NotNull
    public static final String GUESS_QUESTIONS = "guess_questions";

    @NotNull
    public static final String IMAGE_URL = "image_url";

    @NotNull
    public static final String INSTITUTE = "institute";

    @NotNull
    public static final String MODIFIED_TIMESTAMP = "modified_timestamp";

    @NotNull
    public static final String NAME = "name";

    @NotNull
    public static final String ORIGINAL_TITLE = "original_title";

    @NotNull
    public static final String OWNER = "owner";

    @NotNull
    public static final String SEX = "gender";

    @NotNull
    public static final String SIMPLIFY_TITLE = "simplify_title";

    @NotNull
    public static final String SSOID = "ssoid";

    @NotNull
    public static final String STRUCT_DATA = "struct_data";

    @NotNull
    public static final String SUGGESTION = "suggestion";

    @NotNull
    public static final String SYNC_STATUS = "sync_status";

    @NotNull
    public static final String TABLE_NAME = "DBHealthArchiveRecord";

    @NotNull
    public static final String TAG = "tag";

    @NotNull
    public static final String TYPE = "type";

    @NotNull
    public static final String UPDATED = "updated";

    @NotNull
    public static final String UPLOAD_TIMESTAMP = "upload_timestamp";

    @ColumnInfo(name = "age")
    @Nullable
    private String age;

    @ColumnInfo(name = "analysis")
    @Nullable
    private String analysis;

    @ColumnInfo(name = "analysis_timestamp")
    private long analysisTimestamp;

    @ColumnInfo(name = ARCHIVE_TYPE)
    private int archiveType;

    @ColumnInfo(name = "client_file_list")
    @Nullable
    private String clientFileList;

    @ColumnInfo(name = "data_created_timestamp")
    private long dataCreatedTimestamp;

    @ColumnInfo(name = "deleted")
    private int deleted;

    @ColumnInfo(name = "doc_id")
    @NotNull
    private String docId;

    @ColumnInfo(name = "file_source")
    private int fileSource;

    @ColumnInfo(name = "guess_questions")
    @Nullable
    private String guessQuestions;

    @ColumnInfo(name = "image_url")
    @Nullable
    private String imgUrl;

    @ColumnInfo(name = "institute")
    @Nullable
    private String institute;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = "name")
    @Nullable
    private String name;

    @ColumnInfo(name = "original_title")
    @Nullable
    private String originalTitle;

    @ColumnInfo(name = "owner")
    @Nullable
    private String owner;

    @ColumnInfo(name = "gender")
    @Nullable
    private String sex;

    @ColumnInfo(name = "simplify_title")
    @Nullable
    private String simplifyTitle;

    @ColumnInfo(name = "ssoid")
    @NotNull
    private String ssoid;

    @ColumnInfo(name = "struct_data")
    @Nullable
    private String structData;

    @ColumnInfo(name = "suggestion")
    @Nullable
    private String suggestion;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = "tag")
    private int tag;

    @ColumnInfo(name = "type")
    @Nullable
    private String type;

    @ColumnInfo(name = "updated")
    private int updated;

    @ColumnInfo(name = "upload_timestamp")
    private long uploadTimestamp;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DBHealthArchiveRecord> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010 \u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthArchiveRecord$Companion;", "", "<init>", "()V", "TABLE_NAME", "", "SSOID", "NAME", "DOC_ID", "FILE_SOURCE", "TYPE", "ARCHIVE_TYPE", "OWNER", "AGE", "SEX", "INSTITUTE", "STRUCT_DATA", "CLIENT_FILE_LIST", "DATA_CREATED_TIMESTAMP", "UPLOAD_TIMESTAMP", "TAG", "IMAGE_URL", "ORIGINAL_TITLE", "SIMPLIFY_TITLE", "ANALYSIS", "ANALYSIS_TIMESTAMP", "SUGGESTION", "GUESS_QUESTIONS", "SYNC_STATUS", "UPDATED", "DELETED", "MODIFIED_TIMESTAMP", "createTable", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String createTable() {
            String str = "create table if not exists DBHealthArchiveRecord(ssoid TEXT not null,name TEXT,doc_id TEXT not null,file_source INTEGER not null,type TEXT,owner TEXT,age TEXT,gender TEXT,institute TEXT,struct_data TEXT,client_file_list TEXT,data_created_timestamp INTEGER NOT NULL,upload_timestamp INTEGER NOT NULL,tag INTEGER NOT NULL,image_url TEXT,analysis TEXT,analysis_timestamp INTEGER not null,suggestion TEXT,guess_questions TEXT,sync_status INTEGER NOT NULL,updated INTEGER NOT NULL,deleted INTEGER NOT NULL,modified_timestamp INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "doc_id))";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DBHealthArchiveRecord> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBHealthArchiveRecord createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DBHealthArchiveRecord(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBHealthArchiveRecord[] newArray(int i) {
            return new DBHealthArchiveRecord[i];
        }
    }

    public DBHealthArchiveRecord() {
        this(null, null, null, 0, null, 0, null, null, null, null, null, null, 0L, 0L, 0, null, null, null, null, 0L, null, null, 0, 0, 0, 0L, 67108863, null);
    }

    /* renamed from: component1, reason: from getter */
    private final String getSsoid() {
        return this.ssoid;
    }

    public static /* synthetic */ DBHealthArchiveRecord copy$default(DBHealthArchiveRecord dBHealthArchiveRecord, String str, String str2, String str3, int i, String str4, int i2, String str5, String str6, String str7, String str8, String str9, String str10, long j, long j2, int i3, String str11, String str12, String str13, String str14, long j3, String str15, String str16, int i4, int i5, int i6, long j4, int i7, Object obj) {
        long j5;
        int i8;
        String str17;
        String str18 = (i7 & 1) != 0 ? dBHealthArchiveRecord.ssoid : str;
        String str19 = (i7 & 2) != 0 ? dBHealthArchiveRecord.name : str2;
        String str20 = (i7 & 4) != 0 ? dBHealthArchiveRecord.docId : str3;
        int i9 = (i7 & 8) != 0 ? dBHealthArchiveRecord.fileSource : i;
        String str21 = (i7 & 16) != 0 ? dBHealthArchiveRecord.type : str4;
        int i10 = (i7 & 32) != 0 ? dBHealthArchiveRecord.archiveType : i2;
        String str22 = (i7 & 64) != 0 ? dBHealthArchiveRecord.owner : str5;
        String str23 = (i7 & 128) != 0 ? dBHealthArchiveRecord.age : str6;
        String str24 = (i7 & 256) != 0 ? dBHealthArchiveRecord.sex : str7;
        String str25 = (i7 & 512) != 0 ? dBHealthArchiveRecord.institute : str8;
        String str26 = (i7 & 1024) != 0 ? dBHealthArchiveRecord.structData : str9;
        String str27 = (i7 & 2048) != 0 ? dBHealthArchiveRecord.clientFileList : str10;
        long j6 = (i7 & 4096) != 0 ? dBHealthArchiveRecord.dataCreatedTimestamp : j;
        String str28 = str18;
        String str29 = str19;
        long j7 = (i7 & 8192) != 0 ? dBHealthArchiveRecord.uploadTimestamp : j2;
        int i11 = (i7 & 16384) != 0 ? dBHealthArchiveRecord.tag : i3;
        String str30 = (32768 & i7) != 0 ? dBHealthArchiveRecord.originalTitle : str11;
        String str31 = (i7 & 65536) != 0 ? dBHealthArchiveRecord.simplifyTitle : str12;
        String str32 = (i7 & 131072) != 0 ? dBHealthArchiveRecord.imgUrl : str13;
        String str33 = (i7 & 262144) != 0 ? dBHealthArchiveRecord.analysis : str14;
        int i12 = i11;
        long j8 = (i7 & 524288) != 0 ? dBHealthArchiveRecord.analysisTimestamp : j3;
        String str34 = (i7 & 1048576) != 0 ? dBHealthArchiveRecord.suggestion : str15;
        String str35 = (i7 & 2097152) != 0 ? dBHealthArchiveRecord.guessQuestions : str16;
        String str36 = str34;
        int i13 = (i7 & 4194304) != 0 ? dBHealthArchiveRecord.syncStatus : i4;
        int i14 = (i7 & 8388608) != 0 ? dBHealthArchiveRecord.updated : i5;
        int i15 = (i7 & 16777216) != 0 ? dBHealthArchiveRecord.deleted : i6;
        if ((i7 & 33554432) != 0) {
            str17 = str35;
            i8 = i15;
            j5 = dBHealthArchiveRecord.modifiedTimestamp;
        } else {
            j5 = j4;
            i8 = i15;
            str17 = str35;
        }
        return dBHealthArchiveRecord.copy(str28, str29, str20, i9, str21, i10, str22, str23, str24, str25, str26, str27, j6, j7, i12, str30, str31, str32, str33, j8, str36, str17, i13, i14, i8, j5);
    }

    @JvmStatic
    @NotNull
    public static final String createTable() {
        return INSTANCE.createTable();
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getInstitute() {
        return this.institute;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getStructData() {
        return this.structData;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getClientFileList() {
        return this.clientFileList;
    }

    /* renamed from: component13, reason: from getter */
    public final long getDataCreatedTimestamp() {
        return this.dataCreatedTimestamp;
    }

    /* renamed from: component14, reason: from getter */
    public final long getUploadTimestamp() {
        return this.uploadTimestamp;
    }

    /* renamed from: component15, reason: from getter */
    public final int getTag() {
        return this.tag;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getOriginalTitle() {
        return this.originalTitle;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final String getSimplifyTitle() {
        return this.simplifyTitle;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final String getAnalysis() {
        return this.analysis;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component20, reason: from getter */
    public final long getAnalysisTimestamp() {
        return this.analysisTimestamp;
    }

    @Nullable
    /* renamed from: component21, reason: from getter */
    public final String getSuggestion() {
        return this.suggestion;
    }

    @Nullable
    /* renamed from: component22, reason: from getter */
    public final String getGuessQuestions() {
        return this.guessQuestions;
    }

    /* renamed from: component23, reason: from getter */
    public final int getSyncStatus() {
        return this.syncStatus;
    }

    /* renamed from: component24, reason: from getter */
    public final int getUpdated() {
        return this.updated;
    }

    /* renamed from: component25, reason: from getter */
    public final int getDeleted() {
        return this.deleted;
    }

    /* renamed from: component26, reason: from getter */
    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDocId() {
        return this.docId;
    }

    /* renamed from: component4, reason: from getter */
    public final int getFileSource() {
        return this.fileSource;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component6, reason: from getter */
    public final int getArchiveType() {
        return this.archiveType;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getOwner() {
        return this.owner;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getAge() {
        return this.age;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getSex() {
        return this.sex;
    }

    @NotNull
    public final DBHealthArchiveRecord copy(@NonNull @NotNull String ssoid, @Nullable String name, @NonNull @NotNull String docId, int fileSource, @Nullable String type, int archiveType, @Nullable String owner, @Nullable String age, @Nullable String sex, @Nullable String institute, @Nullable String structData, @Nullable String clientFileList, long dataCreatedTimestamp, long uploadTimestamp, int tag, @Nullable String originalTitle, @Nullable String simplifyTitle, @Nullable String imgUrl, @Nullable String analysis, long analysisTimestamp, @Nullable String suggestion, @Nullable String guessQuestions, int syncStatus, int updated, int deleted, long modifiedTimestamp) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(docId, "docId");
        return new DBHealthArchiveRecord(ssoid, name, docId, fileSource, type, archiveType, owner, age, sex, institute, structData, clientFileList, dataCreatedTimestamp, uploadTimestamp, tag, originalTitle, simplifyTitle, imgUrl, analysis, analysisTimestamp, suggestion, guessQuestions, syncStatus, updated, deleted, modifiedTimestamp);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DBHealthArchiveRecord)) {
            return false;
        }
        DBHealthArchiveRecord dBHealthArchiveRecord = (DBHealthArchiveRecord) other;
        return Intrinsics.areEqual(this.ssoid, dBHealthArchiveRecord.ssoid) && Intrinsics.areEqual(this.name, dBHealthArchiveRecord.name) && Intrinsics.areEqual(this.docId, dBHealthArchiveRecord.docId) && this.fileSource == dBHealthArchiveRecord.fileSource && Intrinsics.areEqual(this.type, dBHealthArchiveRecord.type) && this.archiveType == dBHealthArchiveRecord.archiveType && Intrinsics.areEqual(this.owner, dBHealthArchiveRecord.owner) && Intrinsics.areEqual(this.age, dBHealthArchiveRecord.age) && Intrinsics.areEqual(this.sex, dBHealthArchiveRecord.sex) && Intrinsics.areEqual(this.institute, dBHealthArchiveRecord.institute) && Intrinsics.areEqual(this.structData, dBHealthArchiveRecord.structData) && Intrinsics.areEqual(this.clientFileList, dBHealthArchiveRecord.clientFileList) && this.dataCreatedTimestamp == dBHealthArchiveRecord.dataCreatedTimestamp && this.uploadTimestamp == dBHealthArchiveRecord.uploadTimestamp && this.tag == dBHealthArchiveRecord.tag && Intrinsics.areEqual(this.originalTitle, dBHealthArchiveRecord.originalTitle) && Intrinsics.areEqual(this.simplifyTitle, dBHealthArchiveRecord.simplifyTitle) && Intrinsics.areEqual(this.imgUrl, dBHealthArchiveRecord.imgUrl) && Intrinsics.areEqual(this.analysis, dBHealthArchiveRecord.analysis) && this.analysisTimestamp == dBHealthArchiveRecord.analysisTimestamp && Intrinsics.areEqual(this.suggestion, dBHealthArchiveRecord.suggestion) && Intrinsics.areEqual(this.guessQuestions, dBHealthArchiveRecord.guessQuestions) && this.syncStatus == dBHealthArchiveRecord.syncStatus && this.updated == dBHealthArchiveRecord.updated && this.deleted == dBHealthArchiveRecord.deleted && this.modifiedTimestamp == dBHealthArchiveRecord.modifiedTimestamp;
    }

    @Nullable
    public final String getAge() {
        return this.age;
    }

    @Nullable
    public final String getAnalysis() {
        return this.analysis;
    }

    public final long getAnalysisTimestamp() {
        return this.analysisTimestamp;
    }

    public final int getArchiveType() {
        return this.archiveType;
    }

    @Nullable
    public final String getClientFileList() {
        return this.clientFileList;
    }

    public final long getDataCreatedTimestamp() {
        return this.dataCreatedTimestamp;
    }

    public final int getDeleted() {
        return this.deleted;
    }

    @NotNull
    public final String getDocId() {
        return this.docId;
    }

    public final int getFileSource() {
        return this.fileSource;
    }

    @Nullable
    public final String getGuessQuestions() {
        return this.guessQuestions;
    }

    @Nullable
    public final String getImgUrl() {
        return this.imgUrl;
    }

    @Nullable
    public final String getInstitute() {
        return this.institute;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getOriginalTitle() {
        return this.originalTitle;
    }

    @Nullable
    public final String getOwner() {
        return this.owner;
    }

    @Nullable
    public final String getSex() {
        return this.sex;
    }

    @Nullable
    public final String getSimplifyTitle() {
        return this.simplifyTitle;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    @Nullable
    public final String getStructData() {
        return this.structData;
    }

    @Nullable
    public final String getSuggestion() {
        return this.suggestion;
    }

    public final int getSyncStatus() {
        return this.syncStatus;
    }

    public final int getTag() {
        return this.tag;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public final int getUpdated() {
        return this.updated;
    }

    public final long getUploadTimestamp() {
        return this.uploadTimestamp;
    }

    public int hashCode() {
        int iHashCode = this.ssoid.hashCode() * 31;
        String str = this.name;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.docId.hashCode()) * 31) + Integer.hashCode(this.fileSource)) * 31;
        String str2 = this.type;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.archiveType)) * 31;
        String str3 = this.owner;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.age;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sex;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.institute;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.structData;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.clientFileList;
        int iHashCode9 = (((((((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31) + Long.hashCode(this.dataCreatedTimestamp)) * 31) + Long.hashCode(this.uploadTimestamp)) * 31) + Integer.hashCode(this.tag)) * 31;
        String str9 = this.originalTitle;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.simplifyTitle;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.imgUrl;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.analysis;
        int iHashCode13 = (((iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31) + Long.hashCode(this.analysisTimestamp)) * 31;
        String str13 = this.suggestion;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.guessQuestions;
        return ((((((((iHashCode14 + (str14 != null ? str14.hashCode() : 0)) * 31) + Integer.hashCode(this.syncStatus)) * 31) + Integer.hashCode(this.updated)) * 31) + Integer.hashCode(this.deleted)) * 31) + Long.hashCode(this.modifiedTimestamp);
    }

    public final void setAge(@Nullable String str) {
        this.age = str;
    }

    public final void setAnalysis(@Nullable String str) {
        this.analysis = str;
    }

    public final void setAnalysisTimestamp(long j) {
        this.analysisTimestamp = j;
    }

    public final void setArchiveType(int i) {
        this.archiveType = i;
    }

    public final void setClientFileList(@Nullable String str) {
        this.clientFileList = str;
    }

    public final void setDataCreatedTimestamp(long j) {
        this.dataCreatedTimestamp = j;
    }

    public final void setDeleted(int i) {
        this.deleted = i;
    }

    public final void setDocId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.docId = str;
    }

    public final void setFileSource(int i) {
        this.fileSource = i;
    }

    public final void setGuessQuestions(@Nullable String str) {
        this.guessQuestions = str;
    }

    public final void setImgUrl(@Nullable String str) {
        this.imgUrl = str;
    }

    public final void setInstitute(@Nullable String str) {
        this.institute = str;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setOriginalTitle(@Nullable String str) {
        this.originalTitle = str;
    }

    public final void setOwner(@Nullable String str) {
        this.owner = str;
    }

    public final void setSex(@Nullable String str) {
        this.sex = str;
    }

    public final void setSimplifyTitle(@Nullable String str) {
        this.simplifyTitle = str;
    }

    public final void setStructData(@Nullable String str) {
        this.structData = str;
    }

    public final void setSuggestion(@Nullable String str) {
        this.suggestion = str;
    }

    public final void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public final void setTag(int i) {
        this.tag = i;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    public final void setUpdated(int i) {
        this.updated = i;
    }

    public final void setUploadTimestamp(long j) {
        this.uploadTimestamp = j;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "DBHealthArchiveRecord(ssoid='" + this.ssoid + "', name='" + this.name + "', docId='" + this.docId + "', fileSource='" + this.fileSource + "', type='" + this.type + "', archiveType='" + this.archiveType + "', owner='" + this.owner + "', age='" + this.age + "', sex='" + this.sex + "', institute='" + this.institute + "', structData='" + this.structData + "', clientFileList='" + this.clientFileList + "',dataCreatedTimestamp='" + this.dataCreatedTimestamp + "', uploadTimestamp='" + this.uploadTimestamp + "' tag='" + this.tag + "', imgUrl='" + this.imgUrl + "', syncStatus='" + this.syncStatus + "', updated='" + this.updated + "', deleted='" + this.deleted + "', modifiedTimestamp='" + this.modifiedTimestamp + "', analysis='" + this.analysis + "', analysisTimestamp='" + this.analysisTimestamp + "', suggestion='" + this.suggestion + "', guessQuestions='" + this.guessQuestions + "')";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.name);
        dest.writeString(this.docId);
        dest.writeInt(this.fileSource);
        dest.writeString(this.type);
        dest.writeInt(this.archiveType);
        dest.writeString(this.owner);
        dest.writeString(this.age);
        dest.writeString(this.sex);
        dest.writeString(this.institute);
        dest.writeString(this.structData);
        dest.writeString(this.clientFileList);
        dest.writeLong(this.dataCreatedTimestamp);
        dest.writeLong(this.uploadTimestamp);
        dest.writeInt(this.tag);
        dest.writeString(this.originalTitle);
        dest.writeString(this.simplifyTitle);
        dest.writeString(this.imgUrl);
        dest.writeString(this.analysis);
        dest.writeLong(this.analysisTimestamp);
        dest.writeString(this.suggestion);
        dest.writeString(this.guessQuestions);
        dest.writeInt(this.syncStatus);
        dest.writeInt(this.updated);
        dest.writeInt(this.deleted);
        dest.writeLong(this.modifiedTimestamp);
    }

    public /* synthetic */ DBHealthArchiveRecord(String str, String str2, String str3, int i, String str4, int i2, String str5, String str6, String str7, String str8, String str9, String str10, long j, long j2, int i3, String str11, String str12, String str13, String str14, long j3, String str15, String str16, int i4, int i5, int i6, long j4, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? null : str2, (i7 & 4) == 0 ? str3 : "", (i7 & 8) != 0 ? 0 : i, (i7 & 16) != 0 ? null : str4, (i7 & 32) != 0 ? -1 : i2, (i7 & 64) != 0 ? null : str5, (i7 & 128) != 0 ? null : str6, (i7 & 256) != 0 ? null : str7, (i7 & 512) != 0 ? null : str8, (i7 & 1024) != 0 ? null : str9, (i7 & 2048) != 0 ? null : str10, (i7 & 4096) != 0 ? 0L : j, (i7 & 8192) != 0 ? 0L : j2, (i7 & 16384) != 0 ? 0 : i3, (i7 & 32768) != 0 ? null : str11, (i7 & 65536) != 0 ? null : str12, (i7 & 131072) != 0 ? null : str13, (i7 & 262144) != 0 ? null : str14, (i7 & 524288) != 0 ? 0L : j3, (i7 & 1048576) != 0 ? null : str15, (i7 & 2097152) == 0 ? str16 : null, (i7 & 4194304) != 0 ? 0 : i4, (i7 & 8388608) != 0 ? 0 : i5, (i7 & 16777216) == 0 ? i6 : 0, (i7 & 33554432) != 0 ? 0L : j4);
    }

    public DBHealthArchiveRecord(@NonNull @NotNull String ssoid, @Nullable String str, @NonNull @NotNull String docId, int i, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, long j, long j2, int i3, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, long j3, @Nullable String str13, @Nullable String str14, int i4, int i5, int i6, long j4) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(docId, "docId");
        this.ssoid = ssoid;
        this.name = str;
        this.docId = docId;
        this.fileSource = i;
        this.type = str2;
        this.archiveType = i2;
        this.owner = str3;
        this.age = str4;
        this.sex = str5;
        this.institute = str6;
        this.structData = str7;
        this.clientFileList = str8;
        this.dataCreatedTimestamp = j;
        this.uploadTimestamp = j2;
        this.tag = i3;
        this.originalTitle = str9;
        this.simplifyTitle = str10;
        this.imgUrl = str11;
        this.analysis = str12;
        this.analysisTimestamp = j3;
        this.suggestion = str13;
        this.guessQuestions = str14;
        this.syncStatus = i4;
        this.updated = i5;
        this.deleted = i6;
        this.modifiedTimestamp = j4;
    }
}
