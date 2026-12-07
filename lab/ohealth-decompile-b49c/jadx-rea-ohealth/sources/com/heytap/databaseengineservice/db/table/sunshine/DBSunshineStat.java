package com.heytap.databaseengineservice.db.table.sunshine;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b,\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \\2\u00020\u00012\u00020\u0002:\u0001\\B\u009f\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016B\t\b\u0016¢\u0006\u0004\b\u0015\u0010\u0017J\b\u00108\u001a\u00020\u0004H\u0016J\b\u00109\u001a\u00020\u0004H\u0016J\u000e\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u0004J\b\u0010=\u001a\u00020\bH\u0016J\u000e\u0010>\u001a\u00020;2\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u0000J\b\u0010B\u001a\u00020\u0004H\u0016J\t\u0010C\u001a\u00020\u0004HÂ\u0003J\t\u0010D\u001a\u00020\u0004HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010F\u001a\u00020\bHÂ\u0003J\t\u0010G\u001a\u00020\bHÆ\u0003J\t\u0010H\u001a\u00020\bHÆ\u0003J\t\u0010I\u001a\u00020\bHÆ\u0003J\t\u0010J\u001a\u00020\bHÆ\u0003J\t\u0010K\u001a\u00020\u000eHÆ\u0003J\t\u0010L\u001a\u00020\bHÆ\u0003J\t\u0010M\u001a\u00020\bHÆ\u0003J\t\u0010N\u001a\u00020\bHÆ\u0003J\t\u0010O\u001a\u00020\bHÆ\u0003J\t\u0010P\u001a\u00020\bHÆ\u0003J\t\u0010Q\u001a\u00020\u000eHÆ\u0003J¡\u0001\u0010R\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u000eHÆ\u0001J\u0006\u0010S\u001a\u00020\bJ\u0013\u0010T\u001a\u00020@2\b\u0010U\u001a\u0004\u0018\u00010VHÖ\u0003J\t\u0010W\u001a\u00020\bHÖ\u0001J\u0016\u0010X\u001a\u00020;2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\bR\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u0012\u0010\u0007\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\u001e\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R\u001e\u0010\f\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R\u001e\u0010\u0010\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001f\"\u0004\b/\u0010!R\u001e\u0010\u0011\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010!R\u001e\u0010\u0012\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001f\"\u0004\b3\u0010!R\u001e\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001f\"\u0004\b5\u0010!R\u001e\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010)\"\u0004\b7\u0010+¨\u0006]"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/sunshine/DBSunshineStat;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "dataClient", "clientModel", "date", "", "totalDuration", "targetDuration", "vitaminD", "vitaminDIngestion", "vitaminDIngestionTime", "", "avgVD", "goalComplete", "favoriteTime", "sunshineType", "syncStatus", "modifiedTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIIJIIIIIJ)V", "()V", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "getClientModel", "setClientModel", "getTotalDuration", "()I", "setTotalDuration", "(I)V", "getTargetDuration", "setTargetDuration", "getVitaminD", "setVitaminD", "getVitaminDIngestion", "setVitaminDIngestion", "getVitaminDIngestionTime", "()J", "setVitaminDIngestionTime", "(J)V", "getAvgVD", "setAvgVD", "getGoalComplete", "setGoalComplete", "getFavoriteTime", "setFavoriteTime", "getSunshineType", "setSunshineType", "getSyncStatus", "setSyncStatus", "getModifiedTimestamp", "setModifiedTimestamp", "getSsoid", "getDeviceUniqueId", "setSsoid", "", "mSsoid", "getDate", "setDate", "sameValue", "", "mapValue", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "describeContents", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Entity(primaryKeys = {"ssoid", "data_client", "date"}, tableName = DBSunshineStat.TABLE_NAME)
/* loaded from: classes8.dex */
public final /* data */ class DBSunshineStat extends SportHealthData implements Parcelable {

    @NotNull
    public static final String AVG_V_D = "avg_v_d";

    @NotNull
    public static final String CLIENT_MODEL = "client_model";

    @NotNull
    public static final String DATA_CLIENT = "data_client";

    @NotNull
    public static final String DATE = "date";

    @NotNull
    public static final String FAVORITE_TIME = "favorite_time";

    @NotNull
    public static final String GOAL_COMPLETE = "goal_complete";

    @NotNull
    public static final String MODIFIED_TIMESTAMP = "modified_timestamp";

    @NotNull
    public static final String SSOID = "ssoid";

    @NotNull
    public static final String SUNSHINE_TYPE = "sunshine_type";

    @NotNull
    public static final String SYNC_STATUS = "sync_status";

    @NotNull
    public static final String TABLE_NAME = "DBSunshineStat";

    @NotNull
    public static final String TARGET_DURATION = "target_duration";

    @NotNull
    public static final String TOTAL_DURATION = "total_duration";

    @NotNull
    public static final String VITAMIN_D = "vitamin_d";

    @NotNull
    public static final String VITAMIN_D_INGESTION = "vitamin_d_ingestion";

    @NotNull
    public static final String VITAMIN_D_INGESTION_TIME = "vitamin_d_ingestion_time";

    @ColumnInfo(name = AVG_V_D)
    private int avgVD;

    @ColumnInfo(name = "client_model")
    @Nullable
    private String clientModel;

    @ColumnInfo(name = "data_client")
    @NotNull
    private String dataClient;

    @ColumnInfo(name = "date")
    private int date;

    @ColumnInfo(name = FAVORITE_TIME)
    private int favoriteTime;

    @ColumnInfo(name = GOAL_COMPLETE)
    private int goalComplete;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = "ssoid")
    @NotNull
    private String ssoid;

    @ColumnInfo(name = SUNSHINE_TYPE)
    private int sunshineType;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = TARGET_DURATION)
    private int targetDuration;

    @ColumnInfo(name = "total_duration")
    private int totalDuration;

    @ColumnInfo(name = VITAMIN_D)
    private int vitaminD;

    @ColumnInfo(name = "vitamin_d_ingestion")
    private int vitaminDIngestion;

    @ColumnInfo(name = VITAMIN_D_INGESTION_TIME)
    private long vitaminDIngestionTime;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DBSunshineStat> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0015\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/sunshine/DBSunshineStat$Companion;", "", "<init>", "()V", "TABLE_NAME", "", "SSOID", "DATA_CLIENT", "CLIENT_MODEL", "DATE", "TOTAL_DURATION", "TARGET_DURATION", "VITAMIN_D", "VITAMIN_D_INGESTION", "VITAMIN_D_INGESTION_TIME", "AVG_V_D", "GOAL_COMPLETE", "FAVORITE_TIME", "SUNSHINE_TYPE", "SYNC_STATUS", "MODIFIED_TIMESTAMP", "createTable", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String createTable() {
            String str = "create table if not exists DBSunshineStat(ssoid TEXT not null,data_client TEXT not null,client_model TEXT,date INTEGER not null,total_duration INTEGER not null,target_duration INTEGER not null,vitamin_d INTEGER not null,vitamin_d_ingestion INTEGER not null,vitamin_d_ingestion_time INTEGER not null,avg_v_d INTEGER not null,goal_complete INTEGER not null,favorite_time INTEGER not null,sunshine_type INTEGER not null,sync_status INTEGER not null,modified_timestamp INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "data_client" + Consistents.CONTACT_DOS + "date))";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DBSunshineStat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBSunshineStat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DBSunshineStat(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBSunshineStat[] newArray(int i) {
            return new DBSunshineStat[i];
        }
    }

    public /* synthetic */ DBSunshineStat(String str, String str2, String str3, int i, int i2, int i3, int i4, int i5, long j, int i6, int i7, int i8, int i9, int i10, long j2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) == 0 ? str2 : "", (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? 0 : i, (i11 & 16) != 0 ? 0 : i2, (i11 & 32) != 0 ? 0 : i3, (i11 & 64) != 0 ? 0 : i4, (i11 & 128) != 0 ? 0 : i5, (i11 & 256) != 0 ? 0L : j, (i11 & 512) != 0 ? 0 : i6, (i11 & 1024) != 0 ? 0 : i7, (i11 & 2048) != 0 ? 0 : i8, (i11 & 4096) != 0 ? 0 : i9, (i11 & 8192) != 0 ? 0 : i10, (i11 & 16384) != 0 ? 0L : j2);
    }

    /* renamed from: component1, reason: from getter */
    private final String getSsoid() {
        return this.ssoid;
    }

    /* renamed from: component4, reason: from getter */
    private final int getDate() {
        return this.date;
    }

    public static /* synthetic */ DBSunshineStat copy$default(DBSunshineStat dBSunshineStat, String str, String str2, String str3, int i, int i2, int i3, int i4, int i5, long j, int i6, int i7, int i8, int i9, int i10, long j2, int i11, Object obj) {
        long j3;
        int i12;
        String str4;
        DBSunshineStat dBSunshineStat2;
        String str5;
        String str6;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        long j4;
        int i18;
        int i19;
        int i20;
        int i21;
        String str7 = (i11 & 1) != 0 ? dBSunshineStat.ssoid : str;
        String str8 = (i11 & 2) != 0 ? dBSunshineStat.dataClient : str2;
        String str9 = (i11 & 4) != 0 ? dBSunshineStat.clientModel : str3;
        int i22 = (i11 & 8) != 0 ? dBSunshineStat.date : i;
        int i23 = (i11 & 16) != 0 ? dBSunshineStat.totalDuration : i2;
        int i24 = (i11 & 32) != 0 ? dBSunshineStat.targetDuration : i3;
        int i25 = (i11 & 64) != 0 ? dBSunshineStat.vitaminD : i4;
        int i26 = (i11 & 128) != 0 ? dBSunshineStat.vitaminDIngestion : i5;
        long j5 = (i11 & 256) != 0 ? dBSunshineStat.vitaminDIngestionTime : j;
        int i27 = (i11 & 512) != 0 ? dBSunshineStat.avgVD : i6;
        int i28 = (i11 & 1024) != 0 ? dBSunshineStat.goalComplete : i7;
        int i29 = (i11 & 2048) != 0 ? dBSunshineStat.favoriteTime : i8;
        int i30 = (i11 & 4096) != 0 ? dBSunshineStat.sunshineType : i9;
        String str10 = str7;
        int i31 = (i11 & 8192) != 0 ? dBSunshineStat.syncStatus : i10;
        if ((i11 & 16384) != 0) {
            i12 = i31;
            j3 = dBSunshineStat.modifiedTimestamp;
            str5 = str8;
            str6 = str9;
            i13 = i22;
            i14 = i23;
            i15 = i24;
            i16 = i25;
            i17 = i26;
            j4 = j5;
            i18 = i27;
            i19 = i28;
            i20 = i29;
            i21 = i30;
            str4 = str10;
            dBSunshineStat2 = dBSunshineStat;
        } else {
            j3 = j2;
            i12 = i31;
            str4 = str10;
            dBSunshineStat2 = dBSunshineStat;
            str5 = str8;
            str6 = str9;
            i13 = i22;
            i14 = i23;
            i15 = i24;
            i16 = i25;
            i17 = i26;
            j4 = j5;
            i18 = i27;
            i19 = i28;
            i20 = i29;
            i21 = i30;
        }
        return dBSunshineStat2.copy(str4, str5, str6, i13, i14, i15, i16, i17, j4, i18, i19, i20, i21, i12, j3);
    }

    @JvmStatic
    @NotNull
    public static final String createTable() {
        return INSTANCE.createTable();
    }

    /* renamed from: component10, reason: from getter */
    public final int getAvgVD() {
        return this.avgVD;
    }

    /* renamed from: component11, reason: from getter */
    public final int getGoalComplete() {
        return this.goalComplete;
    }

    /* renamed from: component12, reason: from getter */
    public final int getFavoriteTime() {
        return this.favoriteTime;
    }

    /* renamed from: component13, reason: from getter */
    public final int getSunshineType() {
        return this.sunshineType;
    }

    /* renamed from: component14, reason: from getter */
    public final int getSyncStatus() {
        return this.syncStatus;
    }

    /* renamed from: component15, reason: from getter */
    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDataClient() {
        return this.dataClient;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getClientModel() {
        return this.clientModel;
    }

    /* renamed from: component5, reason: from getter */
    public final int getTotalDuration() {
        return this.totalDuration;
    }

    /* renamed from: component6, reason: from getter */
    public final int getTargetDuration() {
        return this.targetDuration;
    }

    /* renamed from: component7, reason: from getter */
    public final int getVitaminD() {
        return this.vitaminD;
    }

    /* renamed from: component8, reason: from getter */
    public final int getVitaminDIngestion() {
        return this.vitaminDIngestion;
    }

    /* renamed from: component9, reason: from getter */
    public final long getVitaminDIngestionTime() {
        return this.vitaminDIngestionTime;
    }

    @NotNull
    public final DBSunshineStat copy(@NotNull String ssoid, @NotNull String dataClient, @Nullable String clientModel, int date, int totalDuration, int targetDuration, int vitaminD, int vitaminDIngestion, long vitaminDIngestionTime, int avgVD, int goalComplete, int favoriteTime, int sunshineType, int syncStatus, long modifiedTimestamp) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        return new DBSunshineStat(ssoid, dataClient, clientModel, date, totalDuration, targetDuration, vitaminD, vitaminDIngestion, vitaminDIngestionTime, avgVD, goalComplete, favoriteTime, sunshineType, syncStatus, modifiedTimestamp);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DBSunshineStat)) {
            return false;
        }
        DBSunshineStat dBSunshineStat = (DBSunshineStat) other;
        return Intrinsics.areEqual(this.ssoid, dBSunshineStat.ssoid) && Intrinsics.areEqual(this.dataClient, dBSunshineStat.dataClient) && Intrinsics.areEqual(this.clientModel, dBSunshineStat.clientModel) && this.date == dBSunshineStat.date && this.totalDuration == dBSunshineStat.totalDuration && this.targetDuration == dBSunshineStat.targetDuration && this.vitaminD == dBSunshineStat.vitaminD && this.vitaminDIngestion == dBSunshineStat.vitaminDIngestion && this.vitaminDIngestionTime == dBSunshineStat.vitaminDIngestionTime && this.avgVD == dBSunshineStat.avgVD && this.goalComplete == dBSunshineStat.goalComplete && this.favoriteTime == dBSunshineStat.favoriteTime && this.sunshineType == dBSunshineStat.sunshineType && this.syncStatus == dBSunshineStat.syncStatus && this.modifiedTimestamp == dBSunshineStat.modifiedTimestamp;
    }

    public final int getAvgVD() {
        return this.avgVD;
    }

    @Nullable
    public final String getClientModel() {
        return this.clientModel;
    }

    @NotNull
    public final String getDataClient() {
        return this.dataClient;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public int getDate() {
        return this.date;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getDeviceUniqueId() {
        return this.dataClient;
    }

    public final int getFavoriteTime() {
        return this.favoriteTime;
    }

    public final int getGoalComplete() {
        return this.goalComplete;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    public final int getSunshineType() {
        return this.sunshineType;
    }

    public final int getSyncStatus() {
        return this.syncStatus;
    }

    public final int getTargetDuration() {
        return this.targetDuration;
    }

    public final int getTotalDuration() {
        return this.totalDuration;
    }

    public final int getVitaminD() {
        return this.vitaminD;
    }

    public final int getVitaminDIngestion() {
        return this.vitaminDIngestion;
    }

    public final long getVitaminDIngestionTime() {
        return this.vitaminDIngestionTime;
    }

    public int hashCode() {
        int iHashCode = ((this.ssoid.hashCode() * 31) + this.dataClient.hashCode()) * 31;
        String str = this.clientModel;
        return ((((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.date)) * 31) + Integer.hashCode(this.totalDuration)) * 31) + Integer.hashCode(this.targetDuration)) * 31) + Integer.hashCode(this.vitaminD)) * 31) + Integer.hashCode(this.vitaminDIngestion)) * 31) + Long.hashCode(this.vitaminDIngestionTime)) * 31) + Integer.hashCode(this.avgVD)) * 31) + Integer.hashCode(this.goalComplete)) * 31) + Integer.hashCode(this.favoriteTime)) * 31) + Integer.hashCode(this.sunshineType)) * 31) + Integer.hashCode(this.syncStatus)) * 31) + Long.hashCode(this.modifiedTimestamp);
    }

    public final boolean sameValue(@Nullable DBSunshineStat mapValue) {
        return mapValue != null && this.totalDuration == mapValue.totalDuration && this.targetDuration == mapValue.targetDuration && this.vitaminD == mapValue.vitaminD && this.vitaminDIngestion == mapValue.vitaminDIngestion && this.vitaminDIngestionTime == mapValue.vitaminDIngestionTime && this.avgVD == mapValue.avgVD && this.goalComplete == mapValue.goalComplete && this.favoriteTime == mapValue.favoriteTime && this.sunshineType == mapValue.sunshineType;
    }

    public final void setAvgVD(int i) {
        this.avgVD = i;
    }

    public final void setClientModel(@Nullable String str) {
        this.clientModel = str;
    }

    public final void setDataClient(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dataClient = str;
    }

    public final void setDate(int date) {
        this.date = date;
    }

    public final void setFavoriteTime(int i) {
        this.favoriteTime = i;
    }

    public final void setGoalComplete(int i) {
        this.goalComplete = i;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setSsoid(@NotNull String mSsoid) {
        Intrinsics.checkNotNullParameter(mSsoid, "mSsoid");
        this.ssoid = mSsoid;
    }

    public final void setSunshineType(int i) {
        this.sunshineType = i;
    }

    public final void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public final void setTargetDuration(int i) {
        this.targetDuration = i;
    }

    public final void setTotalDuration(int i) {
        this.totalDuration = i;
    }

    public final void setVitaminD(int i) {
        this.vitaminD = i;
    }

    public final void setVitaminDIngestion(int i) {
        this.vitaminDIngestion = i;
    }

    public final void setVitaminDIngestionTime(long j) {
        this.vitaminDIngestionTime = j;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "DBSunshineStat(ssoid='" + this.ssoid + "', dataClient='" + this.dataClient + "', clientModel=" + this.clientModel + ", date=" + this.date + ", totalDuration=" + this.totalDuration + ", targetDuration=" + this.targetDuration + ", vitaminD=" + this.vitaminD + ", vitaminDIngestion=" + this.vitaminDIngestion + ", vitaminDIngestionTime=" + this.vitaminDIngestionTime + ", avgVD=" + this.avgVD + ", goalComplete=" + this.goalComplete + ", favoriteTime=" + this.favoriteTime + ", sunshineType=" + this.sunshineType + ", syncStatus=" + this.syncStatus + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.dataClient);
        dest.writeString(this.clientModel);
        dest.writeInt(this.date);
        dest.writeInt(this.totalDuration);
        dest.writeInt(this.targetDuration);
        dest.writeInt(this.vitaminD);
        dest.writeInt(this.vitaminDIngestion);
        dest.writeLong(this.vitaminDIngestionTime);
        dest.writeInt(this.avgVD);
        dest.writeInt(this.goalComplete);
        dest.writeInt(this.favoriteTime);
        dest.writeInt(this.sunshineType);
        dest.writeInt(this.syncStatus);
        dest.writeLong(this.modifiedTimestamp);
    }

    public DBSunshineStat(@NotNull String ssoid, @NotNull String dataClient, @Nullable String str, int i, int i2, int i3, int i4, int i5, long j, int i6, int i7, int i8, int i9, int i10, long j2) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        this.ssoid = ssoid;
        this.dataClient = dataClient;
        this.clientModel = str;
        this.date = i;
        this.totalDuration = i2;
        this.targetDuration = i3;
        this.vitaminD = i4;
        this.vitaminDIngestion = i5;
        this.vitaminDIngestionTime = j;
        this.avgVD = i6;
        this.goalComplete = i7;
        this.favoriteTime = i8;
        this.sunshineType = i9;
        this.syncStatus = i10;
        this.modifiedTimestamp = j2;
    }

    public DBSunshineStat() {
        this("", "", null, 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0, 0, 0L);
    }
}
