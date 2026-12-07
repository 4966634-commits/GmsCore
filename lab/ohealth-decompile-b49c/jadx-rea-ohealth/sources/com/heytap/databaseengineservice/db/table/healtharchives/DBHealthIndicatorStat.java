package com.heytap.databaseengineservice.db.table.healtharchives;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.sqlite.db.SupportSQLiteDatabase;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\bV\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 r2\u00020\u00012\u00020\u0002:\u0001rBõ\u0001\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0018\u001a\u00020\f\u0012\b\b\u0002\u0010\u0019\u001a\u00020\f\u0012\b\b\u0002\u0010\u001a\u001a\u00020\f\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010N\u001a\u00020\u0004H\u0016J\b\u0010O\u001a\u00020\u0004H\u0016J\t\u0010P\u001a\u00020\u0004HÂ\u0003J\t\u0010Q\u001a\u00020\u0004HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010U\u001a\u00020\u0004HÆ\u0003J\t\u0010V\u001a\u00020\u0004HÆ\u0003J\t\u0010W\u001a\u00020\fHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010Y\u001a\u00020\fHÆ\u0003J\t\u0010Z\u001a\u00020\u0004HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\\\u001a\u00020\u0012HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010`\u001a\u00020\u0012HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010b\u001a\u00020\fHÆ\u0003J\t\u0010c\u001a\u00020\fHÆ\u0003J\t\u0010d\u001a\u00020\fHÆ\u0003J\t\u0010e\u001a\u00020\u0012HÆ\u0003J÷\u0001\u0010f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00042\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u0012HÆ\u0001J\u0006\u0010g\u001a\u00020\fJ\u0013\u0010h\u001a\u00020i2\b\u0010j\u001a\u0004\u0018\u00010kHÖ\u0003J\t\u0010l\u001a\u00020\fHÖ\u0001J\u0016\u0010m\u001a\u00020n2\u0006\u0010o\u001a\u00020p2\u0006\u0010q\u001a\u00020\fR\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R \u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R \u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!R\u001e\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001f\"\u0004\b+\u0010!R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R \u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010!R\u001e\u0010\u000e\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/R\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001f\"\u0004\b5\u0010!R \u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001f\"\u0004\b7\u0010!R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R \u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001f\"\u0004\b=\u0010!R \u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u001f\"\u0004\b?\u0010!R \u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001f\"\u0004\bA\u0010!R\u001e\u0010\u0016\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u00109\"\u0004\bC\u0010;R \u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u001f\"\u0004\bE\u0010!R\u001e\u0010\u0018\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010-\"\u0004\bG\u0010/R\u001e\u0010\u0019\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010-\"\u0004\bI\u0010/R\u001e\u0010\u001a\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010-\"\u0004\bK\u0010/R\u001e\u0010\u001b\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u00109\"\u0004\bM\u0010;¨\u0006s"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthIndicatorStat;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "indicatorName", "type", "bodySystem", "category", "trendList", "owner", "state", "", "uniformValueType", "tag", "trendTag", "analysis", "analysisTimestamp", "", "suggestion", "guessQuestions", "explain", "dataUpdateTime", "dataExtends", "syncStatus", "updated", "deleted", "modifiedTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;IIIJ)V", "getIndicatorName", "()Ljava/lang/String;", "setIndicatorName", "(Ljava/lang/String;)V", "getType", "setType", "getBodySystem", "setBodySystem", "getCategory", "setCategory", "getTrendList", "setTrendList", "getOwner", "setOwner", "getState", "()I", "setState", "(I)V", "getUniformValueType", "setUniformValueType", "getTag", "setTag", "getTrendTag", "setTrendTag", "getAnalysis", "setAnalysis", "getAnalysisTimestamp", "()J", "setAnalysisTimestamp", "(J)V", "getSuggestion", "setSuggestion", "getGuessQuestions", "setGuessQuestions", "getExplain", "setExplain", "getDataUpdateTime", "setDataUpdateTime", "getDataExtends", "setDataExtends", "getSyncStatus", "setSyncStatus", "getUpdated", "setUpdated", "getDeleted", "setDeleted", "getModifiedTimestamp", "setModifiedTimestamp", "getSsoid", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Entity(primaryKeys = {"ssoid", "indicator_name", "owner"}, tableName = "DBHealthIndicatorStat")
/* loaded from: classes8.dex */
public final /* data */ class DBHealthIndicatorStat extends SportHealthData implements Parcelable {

    @NotNull
    public static final String ANALYSIS = "analysis";

    @NotNull
    public static final String ANALYSIS_TIMESTAMP = "analysis_timestamp";

    @NotNull
    public static final String BODY_SYSTEM = "body_system";

    @NotNull
    public static final String CATEGORY = "category";

    @NotNull
    public static final String DATA_EXTENDS = "data_extends";

    @NotNull
    public static final String DATA_UPDATE_TIME = "data_update_time";

    @NotNull
    public static final String DELETED = "deleted";

    @NotNull
    public static final String GUESS_QUESTIONS = "guess_questions";

    @NotNull
    public static final String INDICATOR_EXPLAIN = "explain";

    @NotNull
    public static final String INDICATOR_NAME = "indicator_name";

    @NotNull
    public static final String INDICATOR_TYPE = "type";

    @NotNull
    public static final String MODIFIED_TIMESTAMP = "modified_timestamp";

    @NotNull
    public static final String OWNER = "owner";

    @NotNull
    public static final String SSOID = "ssoid";

    @NotNull
    public static final String STATE = "state";

    @NotNull
    public static final String SUGGESTION = "suggestion";

    @NotNull
    public static final String SYNC_STATUS = "sync_status";

    @NotNull
    public static final String TABLE_NAME = "DBHealthIndicatorStat";

    @NotNull
    public static final String TAG = "tag";

    @NotNull
    public static final String TREND_LIST = "trend_list";

    @NotNull
    public static final String TREND_TAG = "trend_tag";

    @NotNull
    public static final String UNIFORM_VALUE_TYPE = "uniform_value_type";

    @NotNull
    public static final String UPDATED = "updated";

    /* renamed from: analysis, reason: from kotlin metadata and from toString */
    @ColumnInfo(name = "analysis")
    @Nullable
    private String analyze;

    @ColumnInfo(name = "analysis_timestamp")
    private long analysisTimestamp;

    @ColumnInfo(name = "body_system")
    @Nullable
    private String bodySystem;

    @ColumnInfo(name = "category")
    @Nullable
    private String category;

    @ColumnInfo(name = "data_extends")
    @Nullable
    private String dataExtends;

    /* renamed from: dataUpdateTime, reason: from kotlin metadata and from toString */
    @ColumnInfo(name = DATA_UPDATE_TIME)
    private long updateTime;

    @ColumnInfo(name = "deleted")
    private int deleted;

    @ColumnInfo(name = "explain")
    @Nullable
    private String explain;

    @ColumnInfo(name = "guess_questions")
    @Nullable
    private String guessQuestions;

    @ColumnInfo(name = "indicator_name")
    @NotNull
    private String indicatorName;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = "owner")
    @NotNull
    private String owner;

    @ColumnInfo(name = "ssoid")
    @NotNull
    private String ssoid;

    @ColumnInfo(name = "state")
    private int state;

    @ColumnInfo(name = "suggestion")
    @Nullable
    private String suggestion;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = "tag")
    private int tag;

    @ColumnInfo(name = "trend_list")
    @NotNull
    private String trendList;

    @ColumnInfo(name = TREND_TAG)
    @NotNull
    private String trendTag;

    @ColumnInfo(name = "type")
    @Nullable
    private String type;

    @ColumnInfo(name = "uniform_value_type")
    @Nullable
    private String uniformValueType;

    @ColumnInfo(name = "updated")
    private int updated;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DBHealthIndicatorStat> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001c\u001a\u00020\u0005H\u0007J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthIndicatorStat$Companion;", "", "<init>", "()V", "TABLE_NAME", "", "SSOID", "TREND_LIST", "STATE", "OWNER", "INDICATOR_NAME", "INDICATOR_TYPE", "BODY_SYSTEM", "CATEGORY", "UNIFORM_VALUE_TYPE", "TAG", "TREND_TAG", "ANALYSIS", "ANALYSIS_TIMESTAMP", "SUGGESTION", "GUESS_QUESTIONS", "INDICATOR_EXPLAIN", "DATA_UPDATE_TIME", "DATA_EXTENDS", "SYNC_STATUS", "UPDATED", "DELETED", "MODIFIED_TIMESTAMP", "createTable", "changePrimaryKey", "", "db", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void changePrimaryKey(@NotNull SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            String str = "DROP TABLE DBHealthIndicatorStat;";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            db.execSQL(str);
            String str2 = "create table if not exists DBHealthIndicatorStat(ssoid TEXT not null,indicator_name TEXT not null,type TEXT,body_system TEXT,category TEXT,trend_list TEXT not null,tag INTEGER not null,owner TEXT not null,uniform_value_type TEXT,state INTEGER NOT NULL,analysis TEXT,analysis_timestamp INTEGER NOT NULL,suggestion TEXT,guess_questions TEXT,data_extends TEXT,sync_status INTEGER NOT NULL,updated INTEGER NOT NULL,deleted INTEGER NOT NULL,modified_timestamp INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "indicator_name" + Consistents.CONTACT_DOS + "owner))";
            Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
            db.execSQL(str2);
        }

        @JvmStatic
        @NotNull
        public final String createTable() {
            String str = "create table if not exists DBHealthIndicatorStat(ssoid TEXT not null,indicator_name TEXT not null,type TEXT,body_system TEXT,category TEXT,trend_list TEXT not null,tag INTEGER not null,owner TEXT,uniform_value_type TEXT,state INTEGER NOT NULL,analysis TEXT,analysis_timestamp INTEGER NOT NULL,suggestion TEXT,guess_questions TEXT,data_extends TEXT,sync_status INTEGER NOT NULL,updated INTEGER NOT NULL,deleted INTEGER NOT NULL,modified_timestamp INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "indicator_name))";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DBHealthIndicatorStat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBHealthIndicatorStat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DBHealthIndicatorStat(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBHealthIndicatorStat[] newArray(int i) {
            return new DBHealthIndicatorStat[i];
        }
    }

    public DBHealthIndicatorStat() {
        this(null, null, null, null, null, null, null, 0, null, 0, null, null, 0L, null, null, null, 0L, null, 0, 0, 0, 0L, 4194303, null);
    }

    @JvmStatic
    public static final void changePrimaryKey(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
        INSTANCE.changePrimaryKey(supportSQLiteDatabase);
    }

    /* renamed from: component1, reason: from getter */
    private final String getSsoid() {
        return this.ssoid;
    }

    public static /* synthetic */ DBHealthIndicatorStat copy$default(DBHealthIndicatorStat dBHealthIndicatorStat, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, int i2, String str9, String str10, long j, String str11, String str12, String str13, long j2, String str14, int i3, int i4, int i5, long j3, int i6, Object obj) {
        long j4;
        int i7;
        int i8;
        String str15 = (i6 & 1) != 0 ? dBHealthIndicatorStat.ssoid : str;
        String str16 = (i6 & 2) != 0 ? dBHealthIndicatorStat.indicatorName : str2;
        String str17 = (i6 & 4) != 0 ? dBHealthIndicatorStat.type : str3;
        String str18 = (i6 & 8) != 0 ? dBHealthIndicatorStat.bodySystem : str4;
        String str19 = (i6 & 16) != 0 ? dBHealthIndicatorStat.category : str5;
        String str20 = (i6 & 32) != 0 ? dBHealthIndicatorStat.trendList : str6;
        String str21 = (i6 & 64) != 0 ? dBHealthIndicatorStat.owner : str7;
        int i9 = (i6 & 128) != 0 ? dBHealthIndicatorStat.state : i;
        String str22 = (i6 & 256) != 0 ? dBHealthIndicatorStat.uniformValueType : str8;
        int i10 = (i6 & 512) != 0 ? dBHealthIndicatorStat.tag : i2;
        String str23 = (i6 & 1024) != 0 ? dBHealthIndicatorStat.trendTag : str9;
        String str24 = (i6 & 2048) != 0 ? dBHealthIndicatorStat.analyze : str10;
        long j5 = (i6 & 4096) != 0 ? dBHealthIndicatorStat.analysisTimestamp : j;
        String str25 = str15;
        String str26 = (i6 & 8192) != 0 ? dBHealthIndicatorStat.suggestion : str11;
        String str27 = (i6 & 16384) != 0 ? dBHealthIndicatorStat.guessQuestions : str12;
        String str28 = (i6 & 32768) != 0 ? dBHealthIndicatorStat.explain : str13;
        String str29 = str27;
        long j6 = (i6 & 65536) != 0 ? dBHealthIndicatorStat.updateTime : j2;
        String str30 = (i6 & 131072) != 0 ? dBHealthIndicatorStat.dataExtends : str14;
        int i11 = (i6 & 262144) != 0 ? dBHealthIndicatorStat.syncStatus : i3;
        String str31 = str30;
        int i12 = (i6 & 524288) != 0 ? dBHealthIndicatorStat.updated : i4;
        int i13 = (i6 & 1048576) != 0 ? dBHealthIndicatorStat.deleted : i5;
        if ((i6 & 2097152) != 0) {
            i8 = i11;
            i7 = i13;
            j4 = dBHealthIndicatorStat.modifiedTimestamp;
        } else {
            j4 = j3;
            i7 = i13;
            i8 = i11;
        }
        return dBHealthIndicatorStat.copy(str25, str16, str17, str18, str19, str20, str21, i9, str22, i10, str23, str24, j5, str26, str29, str28, j6, str31, i8, i12, i7, j4);
    }

    @JvmStatic
    @NotNull
    public static final String createTable() {
        return INSTANCE.createTable();
    }

    /* renamed from: component10, reason: from getter */
    public final int getTag() {
        return this.tag;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final String getTrendTag() {
        return this.trendTag;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getAnalyze() {
        return this.analyze;
    }

    /* renamed from: component13, reason: from getter */
    public final long getAnalysisTimestamp() {
        return this.analysisTimestamp;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getSuggestion() {
        return this.suggestion;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final String getGuessQuestions() {
        return this.guessQuestions;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getExplain() {
        return this.explain;
    }

    /* renamed from: component17, reason: from getter */
    public final long getUpdateTime() {
        return this.updateTime;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final String getDataExtends() {
        return this.dataExtends;
    }

    /* renamed from: component19, reason: from getter */
    public final int getSyncStatus() {
        return this.syncStatus;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getIndicatorName() {
        return this.indicatorName;
    }

    /* renamed from: component20, reason: from getter */
    public final int getUpdated() {
        return this.updated;
    }

    /* renamed from: component21, reason: from getter */
    public final int getDeleted() {
        return this.deleted;
    }

    /* renamed from: component22, reason: from getter */
    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getBodySystem() {
        return this.bodySystem;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getTrendList() {
        return this.trendList;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getOwner() {
        return this.owner;
    }

    /* renamed from: component8, reason: from getter */
    public final int getState() {
        return this.state;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getUniformValueType() {
        return this.uniformValueType;
    }

    @NotNull
    public final DBHealthIndicatorStat copy(@NonNull @NotNull String ssoid, @NonNull @NotNull String indicatorName, @Nullable String type, @Nullable String bodySystem, @Nullable String category, @NonNull @NotNull String trendList, @NotNull String owner, int state, @Nullable String uniformValueType, int tag, @NotNull String trendTag, @Nullable String analysis, long analysisTimestamp, @Nullable String suggestion, @Nullable String guessQuestions, @Nullable String explain, long dataUpdateTime, @Nullable String dataExtends, int syncStatus, int updated, int deleted, long modifiedTimestamp) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(indicatorName, "indicatorName");
        Intrinsics.checkNotNullParameter(trendList, "trendList");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(trendTag, "trendTag");
        return new DBHealthIndicatorStat(ssoid, indicatorName, type, bodySystem, category, trendList, owner, state, uniformValueType, tag, trendTag, analysis, analysisTimestamp, suggestion, guessQuestions, explain, dataUpdateTime, dataExtends, syncStatus, updated, deleted, modifiedTimestamp);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DBHealthIndicatorStat)) {
            return false;
        }
        DBHealthIndicatorStat dBHealthIndicatorStat = (DBHealthIndicatorStat) other;
        return Intrinsics.areEqual(this.ssoid, dBHealthIndicatorStat.ssoid) && Intrinsics.areEqual(this.indicatorName, dBHealthIndicatorStat.indicatorName) && Intrinsics.areEqual(this.type, dBHealthIndicatorStat.type) && Intrinsics.areEqual(this.bodySystem, dBHealthIndicatorStat.bodySystem) && Intrinsics.areEqual(this.category, dBHealthIndicatorStat.category) && Intrinsics.areEqual(this.trendList, dBHealthIndicatorStat.trendList) && Intrinsics.areEqual(this.owner, dBHealthIndicatorStat.owner) && this.state == dBHealthIndicatorStat.state && Intrinsics.areEqual(this.uniformValueType, dBHealthIndicatorStat.uniformValueType) && this.tag == dBHealthIndicatorStat.tag && Intrinsics.areEqual(this.trendTag, dBHealthIndicatorStat.trendTag) && Intrinsics.areEqual(this.analyze, dBHealthIndicatorStat.analyze) && this.analysisTimestamp == dBHealthIndicatorStat.analysisTimestamp && Intrinsics.areEqual(this.suggestion, dBHealthIndicatorStat.suggestion) && Intrinsics.areEqual(this.guessQuestions, dBHealthIndicatorStat.guessQuestions) && Intrinsics.areEqual(this.explain, dBHealthIndicatorStat.explain) && this.updateTime == dBHealthIndicatorStat.updateTime && Intrinsics.areEqual(this.dataExtends, dBHealthIndicatorStat.dataExtends) && this.syncStatus == dBHealthIndicatorStat.syncStatus && this.updated == dBHealthIndicatorStat.updated && this.deleted == dBHealthIndicatorStat.deleted && this.modifiedTimestamp == dBHealthIndicatorStat.modifiedTimestamp;
    }

    @Nullable
    public final String getAnalysis() {
        return this.analyze;
    }

    public final long getAnalysisTimestamp() {
        return this.analysisTimestamp;
    }

    @Nullable
    public final String getBodySystem() {
        return this.bodySystem;
    }

    @Nullable
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    public final String getDataExtends() {
        return this.dataExtends;
    }

    public final long getDataUpdateTime() {
        return this.updateTime;
    }

    public final int getDeleted() {
        return this.deleted;
    }

    @Nullable
    public final String getExplain() {
        return this.explain;
    }

    @Nullable
    public final String getGuessQuestions() {
        return this.guessQuestions;
    }

    @NotNull
    public final String getIndicatorName() {
        return this.indicatorName;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @NotNull
    public final String getOwner() {
        return this.owner;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    public final int getState() {
        return this.state;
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

    @NotNull
    public final String getTrendList() {
        return this.trendList;
    }

    @NotNull
    public final String getTrendTag() {
        return this.trendTag;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getUniformValueType() {
        return this.uniformValueType;
    }

    public final int getUpdated() {
        return this.updated;
    }

    public int hashCode() {
        int iHashCode = ((this.ssoid.hashCode() * 31) + this.indicatorName.hashCode()) * 31;
        String str = this.type;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bodySystem;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.category;
        int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.trendList.hashCode()) * 31) + this.owner.hashCode()) * 31) + Integer.hashCode(this.state)) * 31;
        String str4 = this.uniformValueType;
        int iHashCode5 = (((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Integer.hashCode(this.tag)) * 31) + this.trendTag.hashCode()) * 31;
        String str5 = this.analyze;
        int iHashCode6 = (((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + Long.hashCode(this.analysisTimestamp)) * 31;
        String str6 = this.suggestion;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.guessQuestions;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.explain;
        int iHashCode9 = (((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31) + Long.hashCode(this.updateTime)) * 31;
        String str9 = this.dataExtends;
        return ((((((((iHashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31) + Integer.hashCode(this.syncStatus)) * 31) + Integer.hashCode(this.updated)) * 31) + Integer.hashCode(this.deleted)) * 31) + Long.hashCode(this.modifiedTimestamp);
    }

    public final void setAnalysis(@Nullable String str) {
        this.analyze = str;
    }

    public final void setAnalysisTimestamp(long j) {
        this.analysisTimestamp = j;
    }

    public final void setBodySystem(@Nullable String str) {
        this.bodySystem = str;
    }

    public final void setCategory(@Nullable String str) {
        this.category = str;
    }

    public final void setDataExtends(@Nullable String str) {
        this.dataExtends = str;
    }

    public final void setDataUpdateTime(long j) {
        this.updateTime = j;
    }

    public final void setDeleted(int i) {
        this.deleted = i;
    }

    public final void setExplain(@Nullable String str) {
        this.explain = str;
    }

    public final void setGuessQuestions(@Nullable String str) {
        this.guessQuestions = str;
    }

    public final void setIndicatorName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.indicatorName = str;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setOwner(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.owner = str;
    }

    public final void setState(int i) {
        this.state = i;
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

    public final void setTrendList(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.trendList = str;
    }

    public final void setTrendTag(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.trendTag = str;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    public final void setUniformValueType(@Nullable String str) {
        this.uniformValueType = str;
    }

    public final void setUpdated(int i) {
        this.updated = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "DBHealthIndicatorStat(ssoid='" + this.ssoid + "', indicatorName=" + this.indicatorName + ", type='" + this.type + "', bodySystem='" + this.bodySystem + "', category='" + this.category + "', trendList='" + this.trendList + "', state='" + this.state + "', owner='" + this.owner + "', uniformValueType='" + this.uniformValueType + "', tag='" + this.tag + "', trendTag='" + this.trendTag + "', analyze='" + this.analyze + "', analysisTimestamp='" + this.analysisTimestamp + "', suggestion='" + this.suggestion + "', guessQuestions='" + this.guessQuestions + "', explain='" + this.explain + "', updateTime='" + this.updateTime + "' syncStatus='" + this.syncStatus + "', updated='" + this.updated + "', deleted='" + this.deleted + "',modifiedTimestamp='" + this.modifiedTimestamp + "')";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.indicatorName);
        dest.writeString(this.type);
        dest.writeString(this.bodySystem);
        dest.writeString(this.category);
        dest.writeString(this.trendList);
        dest.writeString(this.owner);
        dest.writeInt(this.state);
        dest.writeString(this.uniformValueType);
        dest.writeInt(this.tag);
        dest.writeString(this.trendTag);
        dest.writeString(this.analyze);
        dest.writeLong(this.analysisTimestamp);
        dest.writeString(this.suggestion);
        dest.writeString(this.guessQuestions);
        dest.writeString(this.explain);
        dest.writeLong(this.updateTime);
        dest.writeString(this.dataExtends);
        dest.writeInt(this.syncStatus);
        dest.writeInt(this.updated);
        dest.writeInt(this.deleted);
        dest.writeLong(this.modifiedTimestamp);
    }

    public /* synthetic */ DBHealthIndicatorStat(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, int i2, String str9, String str10, long j, String str11, String str12, String str13, long j2, String str14, int i3, int i4, int i5, long j3, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? "" : str, (i6 & 2) != 0 ? "" : str2, (i6 & 4) != 0 ? null : str3, (i6 & 8) != 0 ? null : str4, (i6 & 16) != 0 ? null : str5, (i6 & 32) != 0 ? "" : str6, (i6 & 64) != 0 ? "" : str7, (i6 & 128) != 0 ? 0 : i, (i6 & 256) != 0 ? null : str8, (i6 & 512) != 0 ? 0 : i2, (i6 & 1024) == 0 ? str9 : "", (i6 & 2048) != 0 ? null : str10, (i6 & 4096) != 0 ? 0L : j, (i6 & 8192) != 0 ? null : str11, (i6 & 16384) != 0 ? null : str12, (i6 & 32768) != 0 ? null : str13, (i6 & 65536) != 0 ? 0L : j2, (i6 & 131072) != 0 ? null : str14, (i6 & 262144) != 0 ? 0 : i3, (i6 & 524288) != 0 ? 0 : i4, (i6 & 1048576) == 0 ? i5 : 0, (i6 & 2097152) != 0 ? 0L : j3);
    }

    public DBHealthIndicatorStat(@NonNull @NotNull String ssoid, @NonNull @NotNull String indicatorName, @Nullable String str, @Nullable String str2, @Nullable String str3, @NonNull @NotNull String trendList, @NotNull String owner, int i, @Nullable String str4, int i2, @NotNull String trendTag, @Nullable String str5, long j, @Nullable String str6, @Nullable String str7, @Nullable String str8, long j2, @Nullable String str9, int i3, int i4, int i5, long j3) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(indicatorName, "indicatorName");
        Intrinsics.checkNotNullParameter(trendList, "trendList");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(trendTag, "trendTag");
        this.ssoid = ssoid;
        this.indicatorName = indicatorName;
        this.type = str;
        this.bodySystem = str2;
        this.category = str3;
        this.trendList = trendList;
        this.owner = owner;
        this.state = i;
        this.uniformValueType = str4;
        this.tag = i2;
        this.trendTag = trendTag;
        this.analyze = str5;
        this.analysisTimestamp = j;
        this.suggestion = str6;
        this.guessQuestions = str7;
        this.explain = str8;
        this.updateTime = j2;
        this.dataExtends = str9;
        this.syncStatus = i3;
        this.updated = i4;
        this.deleted = i5;
        this.modifiedTimestamp = j3;
    }
}
