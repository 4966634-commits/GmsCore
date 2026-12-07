package com.heytap.databaseengineservice.db.table.stress;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(tableName = DBTableConstants.DBStressDataStatTable.TABLE_NAME)
@Keep
/* loaded from: classes8.dex */
public class DBStressDataStat extends SportHealthData implements Parcelable {
    public static final Parcelable.Creator<DBStressDataStat> CREATOR = new Parcelable.Creator<DBStressDataStat>() { // from class: com.heytap.databaseengineservice.db.table.stress.DBStressDataStat.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBStressDataStat createFromParcel(Parcel parcel) {
            return new DBStressDataStat(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBStressDataStat[] newArray(int i) {
            return new DBStressDataStat[i];
        }
    };

    @ColumnInfo(name = "average_hr")
    private int averageStress;

    @ColumnInfo(name = "client_data_id")
    private String clientDataId;

    @ColumnInfo(name = "date")
    private int date;

    @ColumnInfo(name = "device_unique_id")
    private String deviceUniqueId;

    @ColumnInfo(name = DBTableConstants.DBStressDataStatTable.HIGH_STRESS_TOTAL_TIME)
    private int highStressTotalTime;

    @ColumnInfo(name = "max_hr")
    private int maxStress;

    @ColumnInfo(name = "max_stress_timestamp")
    private long maxStressTimestamp;

    @ColumnInfo(name = "metadata")
    private String metadata;

    @ColumnInfo(name = DBTableConstants.DBStressDataStatTable.MIDDLE_STRESS_TOTAL_TIME)
    private int middleStressTotalTime;

    @ColumnInfo(name = "min_hr")
    private int minStress;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = DBTableConstants.DBStressDataStatTable.NORMAL_STRESS_TOTAL_TIME)
    private int normalStressTotalTime;

    @ColumnInfo(name = DBTableConstants.DBStressDataStatTable.RELAX_STRESS_TOTAL_TIME)
    private int relaxStressTotalTime;

    @ColumnInfo(name = "ssoid")
    private String ssoid;

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private long stressDataStatId;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = "timezone")
    private String timezone;

    @ColumnInfo(name = "updated")
    private int updated;

    public DBStressDataStat() {
    }

    public static String createStressDataStatTableSQL() {
        return "create table if not exists DBStressDataStatTable(_id INTEGER primary key autoincrement not null,client_data_id TEXT,ssoid TEXT,device_unique_id TEXT,date INTEGER not null,timezone TEXT,max_hr INTEGER not null,min_hr INTEGER not null,average_hr INTEGER not null,max_stress_timestamp INTEGER not null,relax_stress_total_time INTEGER not null,normal_stress_total_time INTEGER not null,middle_stress_total_time INTEGER not null,high_stress_total_time INTEGER not null,metadata TEXT,sync_status INTEGER not null,modified_timestamp INTEGER not null,updated INTEGER not null)";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAverageStress() {
        return this.averageStress;
    }

    public String getClientDataId() {
        return this.clientDataId;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public int getDate() {
        return this.date;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public int getHighStressTotalTime() {
        return this.highStressTotalTime;
    }

    public int getMaxStress() {
        return this.maxStress;
    }

    public long getMaxStressTimestamp() {
        return this.maxStressTimestamp;
    }

    public String getMetadata() {
        return this.metadata;
    }

    public int getMiddleStressTotalTime() {
        return this.middleStressTotalTime;
    }

    public int getMinStress() {
        return this.minStress;
    }

    public long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public int getNormalStressTotalTime() {
        return this.normalStressTotalTime;
    }

    public int getRelaxStressTotalTime() {
        return this.relaxStressTotalTime;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public String getSsoid() {
        return this.ssoid;
    }

    public long getStressDataStatId() {
        return this.stressDataStatId;
    }

    public int getSyncStatus() {
        return this.syncStatus;
    }

    public String getTimezone() {
        return this.timezone;
    }

    public int getUpdated() {
        return this.updated;
    }

    public void setAverageStress(int i) {
        this.averageStress = i;
    }

    public void setClientDataId(String str) {
        this.clientDataId = str;
    }

    public void setDate(int i) {
        this.date = i;
    }

    public void setDeviceUniqueId(String str) {
        this.deviceUniqueId = str;
    }

    public void setHighStressTotalTime(int i) {
        this.highStressTotalTime = i;
    }

    public void setMaxStress(int i) {
        this.maxStress = i;
    }

    public void setMaxStressTimestamp(long j) {
        this.maxStressTimestamp = j;
    }

    public void setMetadata(String str) {
        this.metadata = str;
    }

    public void setMiddleStressTotalTime(int i) {
        this.middleStressTotalTime = i;
    }

    public void setMinStress(int i) {
        this.minStress = i;
    }

    public void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public void setNormalStressTotalTime(int i) {
        this.normalStressTotalTime = i;
    }

    public void setRelaxStressTotalTime(int i) {
        this.relaxStressTotalTime = i;
    }

    public void setSsoid(String str) {
        this.ssoid = str;
    }

    public void setStressDataStatId(long j) {
        this.stressDataStatId = j;
    }

    public void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public void setTimezone(String str) {
        this.timezone = str;
    }

    public void setUpdated(int i) {
        this.updated = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public String toString() {
        return "DBStressDataStat{stressDataStatId=" + this.stressDataStatId + ", clientDataId='" + this.clientDataId + "', ssoid='" + this.ssoid + "', deviceUniqueId='" + this.deviceUniqueId + "', date=" + this.date + ", timezone='" + this.timezone + "', maxStress=" + this.maxStress + ", minStress=" + this.minStress + ", averageStress=" + this.averageStress + ", maxStressTimestamp=" + this.maxStressTimestamp + ", relaxStressTotalTime=" + this.relaxStressTotalTime + ", normalStressTotalTime=" + this.normalStressTotalTime + ", middleStressTotalTime=" + this.middleStressTotalTime + ", highStressTotalTime=" + this.highStressTotalTime + ", metadata='" + this.metadata + "', syncStatus=" + this.syncStatus + ", modifiedTimestamp=" + this.modifiedTimestamp + ", updated=" + this.updated + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.stressDataStatId);
        parcel.writeString(this.clientDataId);
        parcel.writeString(this.ssoid);
        parcel.writeString(this.deviceUniqueId);
        parcel.writeInt(this.date);
        parcel.writeString(this.timezone);
        parcel.writeInt(this.maxStress);
        parcel.writeInt(this.minStress);
        parcel.writeInt(this.averageStress);
        parcel.writeLong(this.maxStressTimestamp);
        parcel.writeInt(this.relaxStressTotalTime);
        parcel.writeInt(this.normalStressTotalTime);
        parcel.writeInt(this.middleStressTotalTime);
        parcel.writeInt(this.highStressTotalTime);
        parcel.writeString(this.metadata);
        parcel.writeInt(this.syncStatus);
        parcel.writeLong(this.modifiedTimestamp);
        parcel.writeInt(this.updated);
    }

    public DBStressDataStat(Parcel parcel) {
        this.stressDataStatId = parcel.readLong();
        this.clientDataId = parcel.readString();
        this.ssoid = parcel.readString();
        this.deviceUniqueId = parcel.readString();
        this.date = parcel.readInt();
        this.timezone = parcel.readString();
        this.maxStress = parcel.readInt();
        this.minStress = parcel.readInt();
        this.averageStress = parcel.readInt();
        this.maxStressTimestamp = parcel.readLong();
        this.relaxStressTotalTime = parcel.readInt();
        this.normalStressTotalTime = parcel.readInt();
        this.middleStressTotalTime = parcel.readInt();
        this.highStressTotalTime = parcel.readInt();
        this.metadata = parcel.readString();
        this.syncStatus = parcel.readInt();
        this.modifiedTimestamp = parcel.readLong();
        this.updated = parcel.readInt();
    }
}
