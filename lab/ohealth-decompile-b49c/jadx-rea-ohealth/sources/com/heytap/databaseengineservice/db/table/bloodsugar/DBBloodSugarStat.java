package com.heytap.databaseengineservice.db.table.bloodsugar;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.camera.video.AudioStats;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.sporthealth.blib.Consistents;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b4\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 T2\u00020\u00012\u00020\u0002:\u0001TBÏ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010I\u001a\u00020\u0004H\u0016J\b\u0010J\u001a\u00020\bH\u0016J\u000e\u0010K\u001a\u00020L2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010M\u001a\u00020L2\u0006\u0010\u0003\u001a\u00020\u0004J\b\u0010N\u001a\u00020\u0004H\u0016J\u0006\u0010O\u001a\u00020\bJ\u0016\u0010P\u001a\u00020L2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020\bR\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u0012\u0010\u0007\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\"\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\"\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b+\u0010%\"\u0004\b,\u0010'R\u001e\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\u001e\u0010\u0010\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R\u001e\u0010\u0011\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R\u001e\u0010\u0012\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010.\"\u0004\b8\u00100R\u001e\u0010\u0013\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001e\u0010\u0014\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010:\"\u0004\b>\u0010<R\u001e\u0010\u0015\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010.\"\u0004\b@\u00100R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001e\u0010\u0018\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010.\"\u0004\bF\u00100R\u001e\u0010\u0019\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010B\"\u0004\bH\u0010D¨\u0006U"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarStat;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "dataClient", "clientModel", "date", "", "timezone", Element.ELEMENT_NAME_AVERAGE, "", "min", "max", "warningCounts", "highCounts", "normalCounts", "lowCounts", "normalPercent", "lowThreshold", "highThreshold", "goalAchieved", "deviceActiveTime", "", "syncStatus", "modifiedTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;IIIIIDDIJIJ)V", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "getClientModel", "setClientModel", "getTimezone", "setTimezone", "getAverage", "()Ljava/lang/Double;", "setAverage", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getMin", "setMin", "getMax", "setMax", "getWarningCounts", "()I", "setWarningCounts", "(I)V", "getHighCounts", "setHighCounts", "getNormalCounts", "setNormalCounts", "getLowCounts", "setLowCounts", "getNormalPercent", "setNormalPercent", "getLowThreshold", "()D", "setLowThreshold", "(D)V", "getHighThreshold", "setHighThreshold", "getGoalAchieved", "setGoalAchieved", "getDeviceActiveTime", "()J", "setDeviceActiveTime", "(J)V", "getSyncStatus", "setSyncStatus", "getModifiedTimestamp", "setModifiedTimestamp", "getSsoid", "getDate", "setDate", "", "setSsoid", "toString", "describeContents", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Entity(primaryKeys = {"ssoid", "date"}, tableName = DBBloodSugarStat.TABLE_NAME)
/* loaded from: classes8.dex */
public final class DBBloodSugarStat extends SportHealthData implements Parcelable {

    @NotNull
    public static final String AVG = "avg_value";

    @NotNull
    public static final String CLIENT_MODEL = "client_model";

    @NotNull
    public static final String DATA_CLIENT = "data_client";

    @NotNull
    public static final String DATE = "date";

    @NotNull
    public static final String DEVICE_ACTIVE_TIMESTAMP = "device_active_timestamp";

    @NotNull
    public static final String GOAL_ACHIEVED = "goal_achieved";

    @NotNull
    public static final String HIGH_COUNTS = "high_counts";

    @NotNull
    public static final String HIGH_THRESHOLD = "high_threshold";

    @NotNull
    public static final String LOW_COUNTS = "low_counts";

    @NotNull
    public static final String LOW_THRESHOLD = "low_threshold";

    @NotNull
    public static final String MAX = "max_value";

    @NotNull
    public static final String MIN = "min_value";

    @NotNull
    public static final String MODIFIED_TIMESTAMP = "modified_timestamp";

    @NotNull
    public static final String NORMAL_COUNTS = "normal_counts";

    @NotNull
    public static final String NORMAL_PERCENT = "normal_percent";

    @NotNull
    public static final String SSOID = "ssoid";

    @NotNull
    public static final String SYNC_STATUS = "sync_status";

    @NotNull
    public static final String TABLE_NAME = "DBBloodSugarStat";

    @NotNull
    public static final String TIMEZONE = "timezone";

    @NotNull
    public static final String WARNING_COUNTS = "warning_counts";

    @ColumnInfo(name = AVG)
    @Nullable
    private Double average;

    @ColumnInfo(name = "client_model")
    @Nullable
    private String clientModel;

    @ColumnInfo(name = "data_client")
    @Nullable
    private String dataClient;

    @ColumnInfo(name = "date")
    private int date;

    @ColumnInfo(name = DEVICE_ACTIVE_TIMESTAMP)
    private long deviceActiveTime;

    @ColumnInfo(name = GOAL_ACHIEVED)
    private int goalAchieved;

    @ColumnInfo(name = HIGH_COUNTS)
    private int highCounts;

    @ColumnInfo(name = HIGH_THRESHOLD)
    private double highThreshold;

    @ColumnInfo(name = LOW_COUNTS)
    private int lowCounts;

    @ColumnInfo(name = LOW_THRESHOLD)
    private double lowThreshold;

    @ColumnInfo(name = "max_value")
    @Nullable
    private Double max;

    @ColumnInfo(name = "min_value")
    @Nullable
    private Double min;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = NORMAL_COUNTS)
    private int normalCounts;

    @ColumnInfo(name = NORMAL_PERCENT)
    private int normalPercent;

    @ColumnInfo(name = "ssoid")
    @NotNull
    private String ssoid;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = "timezone")
    @NotNull
    private String timezone;

    @ColumnInfo(name = WARNING_COUNTS)
    private int warningCounts;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DBBloodSugarStat> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0019\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarStat$Companion;", "", "<init>", "()V", "TABLE_NAME", "", "SSOID", "DATA_CLIENT", "CLIENT_MODEL", "DATE", "TIMEZONE", "AVG", "MIN", "MAX", "WARNING_COUNTS", "HIGH_COUNTS", "NORMAL_COUNTS", "LOW_COUNTS", "NORMAL_PERCENT", "LOW_THRESHOLD", "HIGH_THRESHOLD", "GOAL_ACHIEVED", "DEVICE_ACTIVE_TIMESTAMP", "SYNC_STATUS", "MODIFIED_TIMESTAMP", "createTable", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String createTable() {
            String str = "create table if not exists DBBloodSugarStat(ssoid TEXT not null,data_client TEXT,client_model TEXT,date INTEGER not null,timezone TEXT not null,avg_value REAL,min_value REAL,max_value REAL,warning_counts INTEGER not null,high_counts INTEGER not null,normal_counts INTEGER not null,low_counts INTEGER not null,normal_percent INTEGER not null,low_threshold REAL not null,high_threshold REAL not null,goal_achieved INTEGER not null,device_active_timestamp INTEGER not null,sync_status INTEGER not null,modified_timestamp INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "date))";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DBBloodSugarStat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBBloodSugarStat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DBBloodSugarStat(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readDouble(), parcel.readDouble(), parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBBloodSugarStat[] newArray(int i) {
            return new DBBloodSugarStat[i];
        }
    }

    public DBBloodSugarStat() {
        this(null, null, null, 0, null, null, null, null, 0, 0, 0, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 0, 0L, 0, 0L, 524287, null);
    }

    @JvmStatic
    @NotNull
    public static final String createTable() {
        return INSTANCE.createTable();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Nullable
    public final Double getAverage() {
        return this.average;
    }

    @Nullable
    public final String getClientModel() {
        return this.clientModel;
    }

    @Nullable
    public final String getDataClient() {
        return this.dataClient;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public int getDate() {
        return this.date;
    }

    public final long getDeviceActiveTime() {
        return this.deviceActiveTime;
    }

    public final int getGoalAchieved() {
        return this.goalAchieved;
    }

    public final int getHighCounts() {
        return this.highCounts;
    }

    public final double getHighThreshold() {
        return this.highThreshold;
    }

    public final int getLowCounts() {
        return this.lowCounts;
    }

    public final double getLowThreshold() {
        return this.lowThreshold;
    }

    @Nullable
    public final Double getMax() {
        return this.max;
    }

    @Nullable
    public final Double getMin() {
        return this.min;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final int getNormalCounts() {
        return this.normalCounts;
    }

    public final int getNormalPercent() {
        return this.normalPercent;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    public final int getSyncStatus() {
        return this.syncStatus;
    }

    @NotNull
    public final String getTimezone() {
        return this.timezone;
    }

    public final int getWarningCounts() {
        return this.warningCounts;
    }

    public final void setAverage(@Nullable Double d) {
        this.average = d;
    }

    public final void setClientModel(@Nullable String str) {
        this.clientModel = str;
    }

    public final void setDataClient(@Nullable String str) {
        this.dataClient = str;
    }

    public final void setDate(int date) {
        this.date = date;
    }

    public final void setDeviceActiveTime(long j) {
        this.deviceActiveTime = j;
    }

    public final void setGoalAchieved(int i) {
        this.goalAchieved = i;
    }

    public final void setHighCounts(int i) {
        this.highCounts = i;
    }

    public final void setHighThreshold(double d) {
        this.highThreshold = d;
    }

    public final void setLowCounts(int i) {
        this.lowCounts = i;
    }

    public final void setLowThreshold(double d) {
        this.lowThreshold = d;
    }

    public final void setMax(@Nullable Double d) {
        this.max = d;
    }

    public final void setMin(@Nullable Double d) {
        this.min = d;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setNormalCounts(int i) {
        this.normalCounts = i;
    }

    public final void setNormalPercent(int i) {
        this.normalPercent = i;
    }

    public final void setSsoid(@NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        this.ssoid = ssoid;
    }

    public final void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public final void setTimezone(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timezone = str;
    }

    public final void setWarningCounts(int i) {
        this.warningCounts = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "DBBloodSugarStat(ssoid='" + this.ssoid + "', dataClient=" + this.dataClient + ", clientModel=" + this.clientModel + ", date=" + this.date + ", timezone='" + this.timezone + "', average=" + this.average + ", min=" + this.min + ", max=" + this.max + ", warningCounts=" + this.warningCounts + ", highCounts=" + this.highCounts + ", normalCounts=" + this.normalCounts + ", lowCounts=" + this.lowCounts + ", normalPercent=" + this.normalPercent + ", lowThreshold=" + this.lowThreshold + ", highThreshold=" + this.highThreshold + ", goalAchieved=" + this.goalAchieved + ", deviceActiveTime=" + this.deviceActiveTime + ", syncStatus=" + this.syncStatus + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.dataClient);
        dest.writeString(this.clientModel);
        dest.writeInt(this.date);
        dest.writeString(this.timezone);
        Double d = this.average;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        Double d2 = this.min;
        if (d2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
        }
        Double d3 = this.max;
        if (d3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d3.doubleValue());
        }
        dest.writeInt(this.warningCounts);
        dest.writeInt(this.highCounts);
        dest.writeInt(this.normalCounts);
        dest.writeInt(this.lowCounts);
        dest.writeInt(this.normalPercent);
        dest.writeDouble(this.lowThreshold);
        dest.writeDouble(this.highThreshold);
        dest.writeInt(this.goalAchieved);
        dest.writeLong(this.deviceActiveTime);
        dest.writeInt(this.syncStatus);
        dest.writeLong(this.modifiedTimestamp);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DBBloodSugarStat(String str, String str2, String str3, int i, String str4, Double d, Double d2, Double d3, int i2, int i3, int i4, int i5, int i6, double d4, double d5, int i7, long j, int i8, long j2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        String id;
        String str5 = (i9 & 1) != 0 ? "" : str;
        String str6 = (i9 & 2) != 0 ? null : str2;
        String str7 = (i9 & 4) != 0 ? null : str3;
        int i10 = (i9 & 8) != 0 ? 0 : i;
        if ((i9 & 16) != 0) {
            id = ZoneId.systemDefault().getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        } else {
            id = str4;
        }
        this(str5, str6, str7, i10, id, (i9 & 32) != 0 ? null : d, (i9 & 64) != 0 ? null : d2, (i9 & 128) == 0 ? d3 : null, (i9 & 256) != 0 ? 0 : i2, (i9 & 512) != 0 ? 0 : i3, (i9 & 1024) != 0 ? 0 : i4, (i9 & 2048) != 0 ? 0 : i5, (i9 & 4096) != 0 ? 0 : i6, (i9 & 8192) != 0 ? 0.0d : d4, (i9 & 16384) == 0 ? d5 : AudioStats.AUDIO_AMPLITUDE_NONE, (32768 & i9) != 0 ? 0 : i7, (i9 & 65536) != 0 ? 0L : j, (i9 & 131072) == 0 ? i8 : 0, (i9 & 262144) != 0 ? 0L : j2);
    }

    public DBBloodSugarStat(@NotNull String ssoid, @Nullable String str, @Nullable String str2, int i, @NotNull String timezone, @Nullable Double d, @Nullable Double d2, @Nullable Double d3, int i2, int i3, int i4, int i5, int i6, double d4, double d5, int i7, long j, int i8, long j2) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(timezone, "timezone");
        this.ssoid = ssoid;
        this.dataClient = str;
        this.clientModel = str2;
        this.date = i;
        this.timezone = timezone;
        this.average = d;
        this.min = d2;
        this.max = d3;
        this.warningCounts = i2;
        this.highCounts = i3;
        this.normalCounts = i4;
        this.lowCounts = i5;
        this.normalPercent = i6;
        this.lowThreshold = d4;
        this.highThreshold = d5;
        this.goalAchieved = i7;
        this.deviceActiveTime = j;
        this.syncStatus = i8;
        this.modifiedTimestamp = j2;
    }
}
