package com.heytap.databaseengineservice.db.table.sleepdaystat;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b@\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \\2\u00020\u00012\u00020\u0002:\u0001\\Bñ\u0001\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\b\b\u0002\u0010\u001a\u001a\u00020\t\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001c\u001a\u00020\t\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010P\u001a\u00020\u0004H\u0016J\b\u0010Q\u001a\u00020\u0004H\u0016J\u0010\u0010R\u001a\u00020S2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\b\u0010T\u001a\u00020\u0007H\u0016J\u000e\u0010U\u001a\u00020S2\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010V\u001a\u00020\u0004H\u0016J\u0006\u0010W\u001a\u00020\u0007J\u0016\u0010X\u001a\u00020S2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\u0007R\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001e\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010\f\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)R\u001e\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R\u001e\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010'\"\u0004\b/\u0010)R\u001e\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010'\"\u0004\b1\u0010)R\u001e\u0010\u0010\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010'\"\u0004\b3\u0010)R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001e\u0010\u0013\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010'\"\u0004\b9\u0010)R \u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R \u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010;\"\u0004\b?\u0010=R\u001e\u0010\u0016\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010'\"\u0004\bA\u0010)R\u001e\u0010\u0017\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010'\"\u0004\bC\u0010)R\u001e\u0010\u0018\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010'\"\u0004\bE\u0010)R\u001e\u0010\u0019\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010!\"\u0004\bG\u0010#R\u001e\u0010\u001a\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010!\"\u0004\bI\u0010#R\u001e\u0010\u001b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010'\"\u0004\bK\u0010)R\u001e\u0010\u001c\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010!\"\u0004\bM\u0010#R\u001e\u0010\u001d\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010'\"\u0004\bO\u0010)¨\u0006]"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/sleepdaystat/DBSleepDayStat;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "deviceUniqueId", "date", "", "sleepInTime", "", "sleepOutTime", "totalSleepTime", "totalDeepSleepTime", "totalLightlySleepTime", "totalREMSleepTime", "totalWakeTime", "wakeCount", DBTableConstants.DBSleepDataStatTable.CALIBRATED, "", "score", "sleepMainData", "sleepDayFrgDataList", "dataVersion", "source", "standardTime", "restInTime", "restOutTime", "syncStatus", "modifiedTimestamp", "updated", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJJIIIIIIZILjava/lang/String;Ljava/lang/String;IIIJJIJI)V", "getSleepInTime", "()J", "setSleepInTime", "(J)V", "getSleepOutTime", "setSleepOutTime", "getTotalSleepTime", "()I", "setTotalSleepTime", "(I)V", "getTotalDeepSleepTime", "setTotalDeepSleepTime", "getTotalLightlySleepTime", "setTotalLightlySleepTime", "getTotalREMSleepTime", "setTotalREMSleepTime", "getTotalWakeTime", "setTotalWakeTime", "getWakeCount", "setWakeCount", "getCalibrated", "()Z", "setCalibrated", "(Z)V", "getScore", "setScore", "getSleepMainData", "()Ljava/lang/String;", "setSleepMainData", "(Ljava/lang/String;)V", "getSleepDayFrgDataList", "setSleepDayFrgDataList", "getDataVersion", "setDataVersion", "getSource", "setSource", "getStandardTime", "setStandardTime", "getRestInTime", "setRestInTime", "getRestOutTime", "setRestOutTime", "getSyncStatus", "setSyncStatus", "getModifiedTimestamp", "setModifiedTimestamp", "getUpdated", "setUpdated", "getSsoid", "getDeviceUniqueId", "setSsoid", "", "getDate", "setDate", "toString", "describeContents", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Entity(primaryKeys = {"ssoid", "date"}, tableName = DBTableConstants.DBSleepDataStatTable.DAY_TABLE_NAME)
/* loaded from: classes8.dex */
public final class DBSleepDayStat extends SportHealthData implements Parcelable {

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.CALIBRATED)
    private boolean calibrated;

    @ColumnInfo(name = "data_version")
    private int dataVersion;

    @ColumnInfo(name = "date")
    private int date;

    @ColumnInfo(name = "device_unique_id")
    @NotNull
    private String deviceUniqueId;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.REST_IN_TIMESTAMP)
    private long restInTime;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.REST_OUT_TIMESTAMP)
    private long restOutTime;

    @ColumnInfo(name = "sleep_score")
    private int score;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.SLEEP_FRG_DATA)
    @Nullable
    private String sleepDayFrgDataList;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.SLEEP_IN_TIMESTAMP)
    private long sleepInTime;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.SLEEP_MAIN_DATA)
    @Nullable
    private String sleepMainData;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_TIMESTAMP)
    private long sleepOutTime;

    @ColumnInfo(name = "source")
    private int source;

    @ColumnInfo(name = "ssoid")
    @NotNull
    private String ssoid;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.STANDARD_TIME)
    private int standardTime;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = "total_deep_sleep_time")
    private int totalDeepSleepTime;

    @ColumnInfo(name = "total_lightly_sleep_time")
    private int totalLightlySleepTime;

    @ColumnInfo(name = "total_rem_time")
    private int totalREMSleepTime;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME)
    private int totalSleepTime;

    @ColumnInfo(name = "total_wake_up_time")
    private int totalWakeTime;

    @ColumnInfo(name = "updated")
    private int updated;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.WAKE_COUNT)
    private int wakeCount;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DBSleepDayStat> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/sleepdaystat/DBSleepDayStat$Companion;", "", "<init>", "()V", "createTable", "", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String createTable() {
            String str = "create table if not exists DBSleepDayStat(ssoid TEXT not null,device_unique_id TEXT not null,date INTEGER not null,sleep_in_timestamp INTEGER not null,sleep_out_timestamp INTEGER not null,total_sleep_time INTEGER not null,total_deep_sleep_time INTEGER not null,total_lightly_sleep_time INTEGER not null,total_rem_time INTEGER not null,total_wake_up_time INTEGER not null,wake_count INTEGER not null,calibrated INTEGER not null,sleep_score INTEGER not null,sleep_main_data TEXT,sleep_frg_data TEXT,data_version INTEGER not null,source INTEGER not null,standard_time INTEGER not null,rest_in_timestamp INTEGER not null,rest_out_timestamp INTEGER not null,sync_status INTEGER not null,modified_timestamp INTEGER not null,updated INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "date))";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DBSleepDayStat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBSleepDayStat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DBSleepDayStat(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readLong(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBSleepDayStat[] newArray(int i) {
            return new DBSleepDayStat[i];
        }
    }

    public DBSleepDayStat() {
        this(null, null, 0, 0L, 0L, 0, 0, 0, 0, 0, 0, false, 0, null, null, 0, 0, 0, 0L, 0L, 0, 0L, 0, 8388607, null);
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

    public final boolean getCalibrated() {
        return this.calibrated;
    }

    public final int getDataVersion() {
        return this.dataVersion;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public int getDate() {
        return this.date;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final long getRestInTime() {
        return this.restInTime;
    }

    public final long getRestOutTime() {
        return this.restOutTime;
    }

    public final int getScore() {
        return this.score;
    }

    @Nullable
    public final String getSleepDayFrgDataList() {
        return this.sleepDayFrgDataList;
    }

    public final long getSleepInTime() {
        return this.sleepInTime;
    }

    @Nullable
    public final String getSleepMainData() {
        return this.sleepMainData;
    }

    public final long getSleepOutTime() {
        return this.sleepOutTime;
    }

    public final int getSource() {
        return this.source;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    public final int getStandardTime() {
        return this.standardTime;
    }

    public final int getSyncStatus() {
        return this.syncStatus;
    }

    public final int getTotalDeepSleepTime() {
        return this.totalDeepSleepTime;
    }

    public final int getTotalLightlySleepTime() {
        return this.totalLightlySleepTime;
    }

    public final int getTotalREMSleepTime() {
        return this.totalREMSleepTime;
    }

    public final int getTotalSleepTime() {
        return this.totalSleepTime;
    }

    public final int getTotalWakeTime() {
        return this.totalWakeTime;
    }

    public final int getUpdated() {
        return this.updated;
    }

    public final int getWakeCount() {
        return this.wakeCount;
    }

    public final void setCalibrated(boolean z) {
        this.calibrated = z;
    }

    public final void setDataVersion(int i) {
        this.dataVersion = i;
    }

    public final void setDate(int date) {
        this.date = date;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setRestInTime(long j) {
        this.restInTime = j;
    }

    public final void setRestOutTime(long j) {
        this.restOutTime = j;
    }

    public final void setScore(int i) {
        this.score = i;
    }

    public final void setSleepDayFrgDataList(@Nullable String str) {
        this.sleepDayFrgDataList = str;
    }

    public final void setSleepInTime(long j) {
        this.sleepInTime = j;
    }

    public final void setSleepMainData(@Nullable String str) {
        this.sleepMainData = str;
    }

    public final void setSleepOutTime(long j) {
        this.sleepOutTime = j;
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public final void setSsoid(@Nullable String ssoid) {
        if (ssoid == null) {
            ssoid = "";
        }
        this.ssoid = ssoid;
    }

    public final void setStandardTime(int i) {
        this.standardTime = i;
    }

    public final void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public final void setTotalDeepSleepTime(int i) {
        this.totalDeepSleepTime = i;
    }

    public final void setTotalLightlySleepTime(int i) {
        this.totalLightlySleepTime = i;
    }

    public final void setTotalREMSleepTime(int i) {
        this.totalREMSleepTime = i;
    }

    public final void setTotalSleepTime(int i) {
        this.totalSleepTime = i;
    }

    public final void setTotalWakeTime(int i) {
        this.totalWakeTime = i;
    }

    public final void setUpdated(int i) {
        this.updated = i;
    }

    public final void setWakeCount(int i) {
        this.wakeCount = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "DBSleepDayStat(ssoid=" + this.ssoid + ", deviceUniqueId=" + this.deviceUniqueId + ", date=" + this.date + ", sleepInTime=" + this.sleepInTime + ", sleepOutTime=" + this.sleepOutTime + ", totalSleepTime=" + this.totalSleepTime + ", totalDeepSleepTime=" + this.totalDeepSleepTime + ", totalLightlySleepTime=" + this.totalLightlySleepTime + ", totalREMSleepTime=" + this.totalREMSleepTime + ", totalWakeTime=" + this.totalWakeTime + ", wakeCount=" + this.wakeCount + ", calibrated=" + this.calibrated + ", score=" + this.score + ", sleepMainData=" + this.sleepMainData + ", sleepDayFrgDataList=" + this.sleepDayFrgDataList + ", dataVersion=" + this.dataVersion + ", source=" + this.source + ", standardTime=" + this.standardTime + ", restInTime=" + this.restInTime + ", restOutTime=" + this.restOutTime + ", syncStatus=" + this.syncStatus + ", modifiedTimestamp=" + this.modifiedTimestamp + ", updated=" + this.updated + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.deviceUniqueId);
        dest.writeInt(this.date);
        dest.writeLong(this.sleepInTime);
        dest.writeLong(this.sleepOutTime);
        dest.writeInt(this.totalSleepTime);
        dest.writeInt(this.totalDeepSleepTime);
        dest.writeInt(this.totalLightlySleepTime);
        dest.writeInt(this.totalREMSleepTime);
        dest.writeInt(this.totalWakeTime);
        dest.writeInt(this.wakeCount);
        dest.writeInt(this.calibrated ? 1 : 0);
        dest.writeInt(this.score);
        dest.writeString(this.sleepMainData);
        dest.writeString(this.sleepDayFrgDataList);
        dest.writeInt(this.dataVersion);
        dest.writeInt(this.source);
        dest.writeInt(this.standardTime);
        dest.writeLong(this.restInTime);
        dest.writeLong(this.restOutTime);
        dest.writeInt(this.syncStatus);
        dest.writeLong(this.modifiedTimestamp);
        dest.writeInt(this.updated);
    }

    public /* synthetic */ DBSleepDayStat(String str, String str2, int i, long j, long j2, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, int i8, String str3, String str4, int i9, int i10, int i11, long j3, long j4, int i12, long j5, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) == 0 ? str2 : "", (i14 & 4) != 0 ? 0 : i, (i14 & 8) != 0 ? 0L : j, (i14 & 16) != 0 ? 0L : j2, (i14 & 32) != 0 ? 0 : i2, (i14 & 64) != 0 ? 0 : i3, (i14 & 128) != 0 ? 0 : i4, (i14 & 256) != 0 ? 0 : i5, (i14 & 512) != 0 ? 0 : i6, (i14 & 1024) != 0 ? 0 : i7, (i14 & 2048) != 0 ? true : z, (i14 & 4096) != 0 ? 0 : i8, (i14 & 8192) != 0 ? null : str3, (i14 & 16384) == 0 ? str4 : null, (32768 & i14) != 0 ? 0 : i9, (i14 & 65536) != 0 ? 1 : i10, (i14 & 131072) != 0 ? 0 : i11, (i14 & 262144) != 0 ? 0L : j3, (i14 & 524288) != 0 ? 0L : j4, (i14 & 1048576) != 0 ? 0 : i12, (i14 & 2097152) != 0 ? 0L : j5, (i14 & 4194304) != 0 ? 0 : i13);
    }

    public DBSleepDayStat(@NonNull @NotNull String ssoid, @NonNull @NotNull String deviceUniqueId, int i, long j, long j2, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, int i8, @Nullable String str, @Nullable String str2, int i9, int i10, int i11, long j3, long j4, int i12, long j5, int i13) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
        this.ssoid = ssoid;
        this.deviceUniqueId = deviceUniqueId;
        this.date = i;
        this.sleepInTime = j;
        this.sleepOutTime = j2;
        this.totalSleepTime = i2;
        this.totalDeepSleepTime = i3;
        this.totalLightlySleepTime = i4;
        this.totalREMSleepTime = i5;
        this.totalWakeTime = i6;
        this.wakeCount = i7;
        this.calibrated = z;
        this.score = i8;
        this.sleepMainData = str;
        this.sleepDayFrgDataList = str2;
        this.dataVersion = i9;
        this.source = i10;
        this.standardTime = i11;
        this.restInTime = j3;
        this.restOutTime = j4;
        this.syncStatus = i12;
        this.modifiedTimestamp = j5;
        this.updated = i13;
    }
}
