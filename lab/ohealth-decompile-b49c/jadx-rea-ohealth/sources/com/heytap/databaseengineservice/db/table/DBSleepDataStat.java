package com.heytap.databaseengineservice.db.table;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sporthealth.blib.Consistents;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(primaryKeys = {"ssoid", "date"}, tableName = DBTableConstants.DBSleepDataStatTable.TABLE_NAME)
@Keep
/* loaded from: classes8.dex */
public class DBSleepDataStat extends SportHealthData implements Parcelable {
    public static final Parcelable.Creator<DBSleepDataStat> CREATOR = new Parcelable.Creator<DBSleepDataStat>() { // from class: com.heytap.databaseengineservice.db.table.DBSleepDataStat.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBSleepDataStat createFromParcel(Parcel parcel) {
            return new DBSleepDataStat(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBSleepDataStat[] newArray(int i) {
            return new DBSleepDataStat[i];
        }
    };

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.CHECKED_SLEEP_SCORE)
    private Integer checkedSleepScore;

    @ColumnInfo(name = "client_data_id")
    private String clientDataId;

    @ColumnInfo(name = "date")
    private int date;

    @NonNull
    @ColumnInfo(name = "device_unique_id")
    private String deviceUniqueId;

    @Ignore
    private int display;

    @ColumnInfo(name = "fall_asleep")
    private long fallAsleep;

    @ColumnInfo(name = "metadata")
    private String metadata;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = "_id")
    private long sleepDataStatId;

    @ColumnInfo(name = "sleep_out")
    private long sleepOut;

    @ColumnInfo(name = "sleep_score")
    private Integer sleepScore;

    @NonNull
    @ColumnInfo(name = "ssoid")
    private String ssoid;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = "timezone")
    private String timezone;

    @ColumnInfo(name = "total_deep_sleep_time")
    private long totalDeepSleepTime;

    @ColumnInfo(name = "total_lightly_sleep_time")
    private long totalLightlySleepTime;

    @ColumnInfo(name = "total_rem_time")
    private long totalRemTime;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME)
    private long totalSleepTime;

    @ColumnInfo(name = "total_wake_up_time")
    private long totalWakeUpTime;

    @ColumnInfo(name = "updated")
    private int updated;

    public DBSleepDataStat() {
        this.ssoid = "";
        this.deviceUniqueId = "";
    }

    public static void changePrimaryKey(SupportSQLiteDatabase supportSQLiteDatabase) {
        StringBuilder sb = new StringBuilder();
        sb.append("create table if not exists DBSleepDataStatTable_copy(");
        sb.append("_id INTEGER not null,");
        sb.append("client_data_id TEXT,");
        sb.append("ssoid TEXT not null,");
        sb.append("device_unique_id TEXT not null,");
        sb.append("date INTEGER not null,");
        sb.append("timezone TEXT,");
        sb.append("fall_asleep INTEGER not null,");
        sb.append("sleep_out INTEGER not null,");
        sb.append("total_sleep_time INTEGER not null,");
        sb.append("total_deep_sleep_time INTEGER not null,");
        sb.append("total_lightly_sleep_time INTEGER not null,");
        sb.append("total_rem_time INTEGER not null,");
        sb.append("total_wake_up_time INTEGER not null,");
        sb.append("sleep_score INTEGER,");
        sb.append("checked_sleep_score INTEGER,");
        sb.append("metadata TEXT,");
        sb.append("sync_status INTEGER not null,");
        sb.append("modified_timestamp INTEGER not null,");
        sb.append("updated INTEGER not null,");
        sb.append("PRIMARY KEY (ssoid, date)");
        sb.append(");");
        supportSQLiteDatabase.execSQL(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("INSERT INTO DBSleepDataStatTable_copy (");
        sb2.append("device_unique_id, ");
        sb2.append(params());
        sb2.append(") SELECT ");
        sb2.append("'' as device_unique_id, ");
        sb2.append(params());
        sb2.append(" FROM ");
        sb2.append(DBTableConstants.DBSleepDataStatTable.TABLE_NAME);
        sb2.append(" where ssoid is not null and ssoid != ''");
        sb2.append(" GROUP BY ");
        sb2.append("ssoid, date;");
        supportSQLiteDatabase.execSQL(sb2.toString());
        supportSQLiteDatabase.execSQL("DROP TABLE " + DBTableConstants.DBSleepDataStatTable.TABLE_NAME + ";");
        supportSQLiteDatabase.execSQL("ALTER TABLE DBSleepDataStatTable_copy RENAME TO " + DBTableConstants.DBSleepDataStatTable.TABLE_NAME + ";");
    }

    public static String createSleepDataStatTableSQL() {
        return "create table if not exists DBSleepDataStatTable(_id INTEGER primary key autoincrement not null,client_data_id TEXT,ssoid TEXT,device_unique_id TEXT,date INTEGER not null,timezone TEXT,fall_asleep INTEGER not null,sleep_out INTEGER not null,total_sleep_time INTEGER not null,total_deep_sleep_time INTEGER not null,total_lightly_sleep_time INTEGER not null,total_rem_time INTEGER not null,total_wake_up_time INTEGER not null,metadata TEXT,sync_status INTEGER not null,modified_timestamp INTEGER not null,updated INTEGER not null)";
    }

    private static String params() {
        return "_id" + Consistents.SPLIT_DOS + "client_data_id" + Consistents.SPLIT_DOS + "ssoid" + Consistents.SPLIT_DOS + "date" + Consistents.SPLIT_DOS + "timezone" + Consistents.SPLIT_DOS + "fall_asleep" + Consistents.SPLIT_DOS + "sleep_out" + Consistents.SPLIT_DOS + DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME + Consistents.SPLIT_DOS + "total_deep_sleep_time" + Consistents.SPLIT_DOS + "total_lightly_sleep_time" + Consistents.SPLIT_DOS + "total_rem_time" + Consistents.SPLIT_DOS + "total_wake_up_time" + Consistents.SPLIT_DOS + "sleep_score" + Consistents.SPLIT_DOS + DBTableConstants.DBSleepDataStatTable.CHECKED_SLEEP_SCORE + Consistents.SPLIT_DOS + "metadata" + Consistents.SPLIT_DOS + "sync_status" + Consistents.SPLIT_DOS + "modified_timestamp" + Consistents.SPLIT_DOS + "updated";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Integer getCheckedSleepScore() {
        return this.checkedSleepScore;
    }

    public String getClientDataId() {
        return this.clientDataId;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public int getDate() {
        return this.date;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NonNull
    public String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public int getDisplay() {
        return this.display;
    }

    public long getFallAsleep() {
        return this.fallAsleep;
    }

    public String getMetadata() {
        return this.metadata;
    }

    public long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public long getSleepDataStatId() {
        return this.sleepDataStatId;
    }

    public long getSleepOut() {
        return this.sleepOut;
    }

    public Integer getSleepScore() {
        return this.sleepScore;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NonNull
    public String getSsoid() {
        return this.ssoid;
    }

    public int getSyncStatus() {
        return this.syncStatus;
    }

    public String getTimezone() {
        return this.timezone;
    }

    public long getTotalDeepSleepTime() {
        return this.totalDeepSleepTime;
    }

    public long getTotalLightlySleepTime() {
        return this.totalLightlySleepTime;
    }

    public long getTotalRemTime() {
        return this.totalRemTime;
    }

    public long getTotalSleepTime() {
        return this.totalSleepTime;
    }

    public long getTotalWakeUpTime() {
        return this.totalWakeUpTime;
    }

    public int getUpdated() {
        return this.updated;
    }

    public void setCheckedSleepScore(Integer num) {
        this.checkedSleepScore = num;
    }

    public void setClientDataId(String str) {
        this.clientDataId = str;
    }

    public void setDate(int i) {
        this.date = i;
    }

    public void setDeviceUniqueId(@NonNull String str) {
        this.deviceUniqueId = str;
    }

    public void setDisplay(int i) {
        this.display = i;
    }

    public void setFallAsleep(long j) {
        this.fallAsleep = j;
    }

    public void setMetadata(String str) {
        this.metadata = str;
    }

    public void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public void setSleepDataStatId(long j) {
        this.sleepDataStatId = j;
    }

    public void setSleepOut(long j) {
        this.sleepOut = j;
    }

    public void setSleepScore(Integer num) {
        this.sleepScore = num;
    }

    public void setSsoid(@NonNull String str) {
        this.ssoid = str;
    }

    public void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public void setTimezone(String str) {
        this.timezone = str;
    }

    public void setTotalDeepSleepTime(long j) {
        this.totalDeepSleepTime = j;
    }

    public void setTotalLightlySleepTime(long j) {
        this.totalLightlySleepTime = j;
    }

    public void setTotalRemTime(long j) {
        this.totalRemTime = j;
    }

    public void setTotalSleepTime(long j) {
        this.totalSleepTime = j;
    }

    public void setTotalWakeUpTime(long j) {
        this.totalWakeUpTime = j;
    }

    public void setUpdated(int i) {
        this.updated = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public String toString() {
        return "DBSleepDataStat{sleepDataStatId=" + this.sleepDataStatId + ", clientDataId='" + this.clientDataId + "', ssoid='" + this.ssoid + "', deviceUniqueId='" + this.deviceUniqueId + "', date=" + this.date + ", timezone='" + this.timezone + "', fallAsleep=" + this.fallAsleep + ", sleepOut=" + this.sleepOut + ", totalSleepTime=" + this.totalSleepTime + ", totalDeepSleepTime=" + this.totalDeepSleepTime + ", totalLightlySleepTime=" + this.totalLightlySleepTime + ", totalRemTime=" + this.totalRemTime + ", totalWakeUpTime=" + this.totalWakeUpTime + ", sleepScore=" + this.sleepScore + ", checkedSleepScore=" + this.checkedSleepScore + ", metadata='" + this.metadata + "', syncStatus=" + this.syncStatus + ", modifiedTimestamp=" + this.modifiedTimestamp + ", updated=" + this.updated + ", display=" + this.display + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.sleepDataStatId);
        parcel.writeString(this.clientDataId);
        parcel.writeString(this.ssoid);
        parcel.writeString(this.deviceUniqueId);
        parcel.writeInt(this.date);
        parcel.writeString(this.timezone);
        parcel.writeLong(this.fallAsleep);
        parcel.writeLong(this.sleepOut);
        parcel.writeLong(this.totalSleepTime);
        parcel.writeLong(this.totalDeepSleepTime);
        parcel.writeLong(this.totalLightlySleepTime);
        parcel.writeLong(this.totalRemTime);
        parcel.writeLong(this.totalWakeUpTime);
        parcel.writeValue(this.sleepScore);
        parcel.writeValue(this.checkedSleepScore);
        parcel.writeString(this.metadata);
        parcel.writeInt(this.syncStatus);
        parcel.writeLong(this.modifiedTimestamp);
        parcel.writeInt(this.updated);
        parcel.writeInt(this.display);
    }

    public DBSleepDataStat(Parcel parcel) {
        this.ssoid = "";
        this.deviceUniqueId = "";
        this.sleepDataStatId = parcel.readLong();
        this.clientDataId = parcel.readString();
        this.ssoid = parcel.readString();
        this.deviceUniqueId = parcel.readString();
        this.date = parcel.readInt();
        this.timezone = parcel.readString();
        this.fallAsleep = parcel.readLong();
        this.sleepOut = parcel.readLong();
        this.totalSleepTime = parcel.readLong();
        this.totalDeepSleepTime = parcel.readLong();
        this.totalLightlySleepTime = parcel.readLong();
        this.totalRemTime = parcel.readLong();
        this.totalWakeUpTime = parcel.readLong();
        this.sleepScore = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.checkedSleepScore = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.metadata = parcel.readString();
        this.syncStatus = parcel.readInt();
        this.modifiedTimestamp = parcel.readLong();
        this.updated = parcel.readInt();
        this.display = parcel.readInt();
    }
}
