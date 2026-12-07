package com.heytap.databaseengineservice.db.table.bloodoxygensaturation;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.h55;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(tableName = DBTableConstants.DBBloodOxygenSaturationDataStatTable.TABLE_NAME)
@Keep
/* loaded from: classes8.dex */
public class DBBloodOxygenSaturationDataStat extends SportHealthData implements Parcelable {
    public static final Parcelable.Creator<DBBloodOxygenSaturationDataStat> CREATOR = new Parcelable.Creator<DBBloodOxygenSaturationDataStat>() { // from class: com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturationDataStat.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBBloodOxygenSaturationDataStat createFromParcel(Parcel parcel) {
            return new DBBloodOxygenSaturationDataStat(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBBloodOxygenSaturationDataStat[] newArray(int i) {
            return new DBBloodOxygenSaturationDataStat[i];
        }
    };

    @ColumnInfo(name = DBTableConstants.DBBloodOxygenSaturationDataStatTable.AVERAGE_BLOOD_OXYGEN_SATURATION)
    private int averageBloodOxygenSaturation;

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private long bloodOxygenSaturationDataStatId;

    @ColumnInfo(name = DBTableConstants.DBBloodOxygenSaturationDataStatTable.BLOOD_OXYGEN_SATURATION_DROP)
    private int bloodOxygenSaturationDrop;

    @ColumnInfo(name = "client_data_id")
    private String clientDataId;

    @ColumnInfo(name = "date")
    private int date;

    @ColumnInfo(name = "device_unique_id")
    private String deviceUniqueId;

    @ColumnInfo(name = DBTableConstants.DBBloodOxygenSaturationDataStatTable.LOW_BLOOD_OXYGEN_SATURATION_DAY)
    private int lowBloodOxygenSaturationDay;

    @ColumnInfo(name = DBTableConstants.DBBloodOxygenSaturationDataStatTable.LOW_BLOOD_OXYGEN_SATURATION_TOTAL_TIME)
    private long lowBloodOxygenSaturationTotalTime;

    @ColumnInfo(name = DBTableConstants.DBBloodOxygenSaturationDataStatTable.MAX_BLOOD_OXYGEN_SATURATION)
    private int maxBloodOxygenSaturation;

    @ColumnInfo(name = "metadata")
    private String metadata;

    @ColumnInfo(name = DBTableConstants.DBBloodOxygenSaturationDataStatTable.MIN_BLOOD_OXYGEN_SATURATION)
    private int minBloodOxygenSaturation;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = "ssoid")
    private String ssoid;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = "timezone")
    private String timezone;

    @ColumnInfo(name = "updated")
    private int updated;

    public DBBloodOxygenSaturationDataStat() {
        this.timezone = h55.s(null);
    }

    public static String createBloodOxygenSaturationDataStatTableSQL() {
        return "create table if not exists DBBloodOxygenSaturationDataStat(_id INTEGER primary key autoincrement not null,client_data_id TEXT,ssoid TEXT,device_unique_id TEXT,date INTEGER not null,timezone TEXT,max_blood_oxygen_saturation INTEGER not null,min_blood_oxygen_saturation INTEGER not null,average_blood_oxygen_saturation INTEGER not null,blood_oxygen_saturation_drop INTEGER not null,low_blood_oxygen_saturation_total_time INTEGER not null,low_blood_oxygen_saturation_day INTEGER not null,metadata TEXT,sync_status INTEGER not null,modified_timestamp INTEGER not null,updated INTEGER not null)";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAverageBloodOxygenSaturation() {
        return this.averageBloodOxygenSaturation;
    }

    public long getBloodOxygenSaturationDataStatId() {
        return this.bloodOxygenSaturationDataStatId;
    }

    public int getBloodOxygenSaturationDrop() {
        return this.bloodOxygenSaturationDrop;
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

    public int getLowBloodOxygenSaturationDay() {
        return this.lowBloodOxygenSaturationDay;
    }

    public long getLowBloodOxygenSaturationTotalTime() {
        return this.lowBloodOxygenSaturationTotalTime;
    }

    public int getMaxBloodOxygenSaturation() {
        return this.maxBloodOxygenSaturation;
    }

    public String getMetadata() {
        return this.metadata;
    }

    public int getMinBloodOxygenSaturation() {
        return this.minBloodOxygenSaturation;
    }

    public long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public String getSsoid() {
        return this.ssoid;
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

    public void setAverageBloodOxygenSaturation(int i) {
        this.averageBloodOxygenSaturation = i;
    }

    public void setBloodOxygenSaturationDataStatId(long j) {
        this.bloodOxygenSaturationDataStatId = j;
    }

    public void setBloodOxygenSaturationDrop(int i) {
        this.bloodOxygenSaturationDrop = i;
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

    public void setLowBloodOxygenSaturationDay(int i) {
        this.lowBloodOxygenSaturationDay = i;
    }

    public void setLowBloodOxygenSaturationTotalTime(long j) {
        this.lowBloodOxygenSaturationTotalTime = j;
    }

    public void setMaxBloodOxygenSaturation(int i) {
        this.maxBloodOxygenSaturation = i;
    }

    public void setMetadata(String str) {
        this.metadata = str;
    }

    public void setMinBloodOxygenSaturation(int i) {
        this.minBloodOxygenSaturation = i;
    }

    public void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public void setSsoid(String str) {
        this.ssoid = str;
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
        return "DBBloodOxygenSaturationDataStat{bloodOxygenSaturationDataStatId=" + this.bloodOxygenSaturationDataStatId + ", clientDataId='" + this.clientDataId + "', ssoid='" + this.ssoid + "', deviceUniqueId='" + this.deviceUniqueId + "', date=" + this.date + ", timezone='" + this.timezone + "', maxBloodOxygenSaturation=" + this.maxBloodOxygenSaturation + ", minBloodOxygenSaturation=" + this.minBloodOxygenSaturation + ", averageBloodOxygenSaturation=" + this.averageBloodOxygenSaturation + ", bloodOxygenSaturationDrop=" + this.bloodOxygenSaturationDrop + ", lowBloodOxygenSaturationTotalTime=" + this.lowBloodOxygenSaturationTotalTime + ", lowBloodOxygenSaturationDay=" + this.lowBloodOxygenSaturationDay + ", metadata='" + this.metadata + "', syncStatus=" + this.syncStatus + ", modifiedTimestamp=" + this.modifiedTimestamp + ", updated=" + this.updated + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.clientDataId);
        parcel.writeString(this.ssoid);
        parcel.writeString(this.deviceUniqueId);
        parcel.writeInt(this.date);
        parcel.writeString(this.timezone);
        parcel.writeInt(this.maxBloodOxygenSaturation);
        parcel.writeInt(this.minBloodOxygenSaturation);
        parcel.writeInt(this.averageBloodOxygenSaturation);
        parcel.writeInt(this.bloodOxygenSaturationDrop);
        parcel.writeLong(this.lowBloodOxygenSaturationTotalTime);
        parcel.writeInt(this.lowBloodOxygenSaturationDay);
        parcel.writeString(this.metadata);
        parcel.writeInt(this.syncStatus);
        parcel.writeLong(this.modifiedTimestamp);
        parcel.writeInt(this.updated);
    }

    public DBBloodOxygenSaturationDataStat(Parcel parcel) {
        this.timezone = h55.s(null);
        this.clientDataId = parcel.readString();
        this.ssoid = parcel.readString();
        this.deviceUniqueId = parcel.readString();
        this.date = parcel.readInt();
        this.timezone = parcel.readString();
        this.maxBloodOxygenSaturation = parcel.readInt();
        this.minBloodOxygenSaturation = parcel.readInt();
        this.averageBloodOxygenSaturation = parcel.readInt();
        this.bloodOxygenSaturationDrop = parcel.readInt();
        this.lowBloodOxygenSaturationTotalTime = parcel.readLong();
        this.lowBloodOxygenSaturationDay = parcel.readInt();
        this.metadata = parcel.readString();
        this.syncStatus = parcel.readInt();
        this.modifiedTimestamp = parcel.readLong();
        this.updated = parcel.readInt();
    }
}
