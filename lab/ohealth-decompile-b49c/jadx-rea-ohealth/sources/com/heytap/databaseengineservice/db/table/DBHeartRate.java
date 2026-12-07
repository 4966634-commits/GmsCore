package com.heytap.databaseengineservice.db.table;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Entity(primaryKeys = {"ssoid", "device_unique_id", "data_created_timestamp", DBTableConstants.DBHeartRateTable.HEART_RATE_TYPE}, tableName = DBTableConstants.DBHeartRateTable.TABLE_NAME)
@Keep
/* loaded from: classes8.dex */
public class DBHeartRate extends SportHealthData implements Parcelable {
    public static final Parcelable.Creator<DBHeartRate> CREATOR = new Parcelable.Creator<DBHeartRate>() { // from class: com.heytap.databaseengineservice.db.table.DBHeartRate.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBHeartRate createFromParcel(Parcel parcel) {
            return new DBHeartRate(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBHeartRate[] newArray(int i) {
            return new DBHeartRate[i];
        }
    };

    @ColumnInfo(name = "client_data_id")
    private String clientDataId;

    @ColumnInfo(name = "data_created_timestamp")
    private long dataCreatedTimestamp;

    @ColumnInfo(name = "device_type")
    private Integer deviceType;

    @NonNull
    @ColumnInfo(name = "device_unique_id")
    private String deviceUniqueId;

    @ColumnInfo(name = "display")
    private int display;

    @ColumnInfo(name = "_id")
    private long heartRateDataId;

    @ColumnInfo(name = DBTableConstants.DBHeartRateTable.HEART_RATE_TYPE)
    private int heartRateType;

    @ColumnInfo(name = DBTableConstants.DBHeartRateTable.HEART_RATE_VALUE)
    private int heartRateValue;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = "reliability")
    private Integer reliability;

    @NonNull
    @ColumnInfo(name = "ssoid")
    private String ssoid;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = "updated")
    private int updated;

    public DBHeartRate() {
        this.ssoid = "";
        this.deviceUniqueId = "";
    }

    public static void changePrimaryKey(SupportSQLiteDatabase supportSQLiteDatabase) {
        StringBuilder sb = new StringBuilder();
        sb.append("create table if not exists DBHeartRate_copy(");
        sb.append("_id INTEGER not null,");
        sb.append("client_data_id TEXT,");
        sb.append("ssoid TEXT not null,");
        sb.append("device_unique_id TEXT not null,");
        sb.append("data_created_timestamp INTEGER not null,");
        sb.append("heart_rate_type INTEGER not null,");
        sb.append("heart_rate_value INTEGER not null,");
        sb.append("display INTEGER not null,");
        sb.append("sync_status INTEGER not null,");
        sb.append("modified_timestamp INTEGER not null,");
        sb.append("updated INTEGER not null,");
        sb.append("PRIMARY KEY (ssoid, device_unique_id, data_created_timestamp, heart_rate_type)");
        sb.append(");");
        supportSQLiteDatabase.execSQL(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("INSERT INTO DBHeartRate_copy (");
        sb2.append(params());
        sb2.append(") SELECT ");
        sb2.append(params());
        sb2.append(" FROM ");
        sb2.append(DBTableConstants.DBHeartRateTable.TABLE_NAME);
        sb2.append(" where display = 1");
        sb2.append(" GROUP BY ");
        sb2.append("ssoid, device_unique_id, data_created_timestamp, heart_rate_type, display;");
        supportSQLiteDatabase.execSQL(sb2.toString());
        supportSQLiteDatabase.execSQL("DROP TABLE " + DBTableConstants.DBHeartRateTable.TABLE_NAME + ";");
        supportSQLiteDatabase.execSQL("ALTER TABLE DBHeartRate_copy RENAME TO " + DBTableConstants.DBHeartRateTable.TABLE_NAME + ";");
    }

    public static String createHeartRateTableSQL() {
        return "create table if not exists DBHeartRate(_id INTEGER primary key autoincrement not null,client_data_id TEXT,ssoid TEXT not null,device_unique_id TEXT not null,data_created_timestamp INTEGER not null,heart_rate_type INTEGER not null,heart_rate_value INTEGER not null,display INTEGER not null,sync_status INTEGER not null,modified_timestamp INTEGER not null,updated INTEGER not null)";
    }

    private static String params() {
        return "_id" + Consistents.SPLIT_DOS + "client_data_id" + Consistents.SPLIT_DOS + "ssoid" + Consistents.SPLIT_DOS + "device_unique_id" + Consistents.SPLIT_DOS + "data_created_timestamp" + Consistents.SPLIT_DOS + DBTableConstants.DBHeartRateTable.HEART_RATE_TYPE + Consistents.SPLIT_DOS + DBTableConstants.DBHeartRateTable.HEART_RATE_VALUE + Consistents.SPLIT_DOS + "display" + Consistents.SPLIT_DOS + "sync_status" + Consistents.SPLIT_DOS + "modified_timestamp" + Consistents.SPLIT_DOS + "updated";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getClientDataId() {
        return this.clientDataId;
    }

    public long getDataCreatedTimestamp() {
        return this.dataCreatedTimestamp;
    }

    public Integer getDeviceType() {
        return this.deviceType;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public int getDisplay() {
        return this.display;
    }

    public long getHeartRateDataId() {
        return this.heartRateDataId;
    }

    public int getHeartRateType() {
        return this.heartRateType;
    }

    public int getHeartRateValue() {
        return this.heartRateValue;
    }

    public long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public Integer getReliability() {
        return this.reliability;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public long getStartTimestamp() {
        return this.dataCreatedTimestamp;
    }

    public int getSyncStatus() {
        return this.syncStatus;
    }

    public int getUpdated() {
        return this.updated;
    }

    public void setClientDataId(String str) {
        this.clientDataId = str;
    }

    public void setDataCreatedTimestamp(long j) {
        this.dataCreatedTimestamp = j;
    }

    public void setDeviceType(Integer num) {
        this.deviceType = num;
    }

    public void setDeviceUniqueId(@NotNull String str) {
        this.deviceUniqueId = str;
    }

    public void setDisplay(int i) {
        this.display = i;
    }

    public void setHeartRateDataId(long j) {
        this.heartRateDataId = j;
    }

    public void setHeartRateType(int i) {
        this.heartRateType = i;
    }

    public void setHeartRateValue(int i) {
        this.heartRateValue = i;
    }

    public void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public void setReliability(Integer num) {
        this.reliability = num;
    }

    public void setSsoid(@NotNull String str) {
        this.ssoid = str;
    }

    public void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public void setUpdated(int i) {
        this.updated = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public String toString() {
        return "DBHeartRate{heartRateDataId=" + this.heartRateDataId + ", clientDataId='" + this.clientDataId + "', ssoid='" + this.ssoid + "', deviceType=" + this.deviceType + ", deviceUniqueId='" + this.deviceUniqueId + "', dataCreatedTimestamp=" + this.dataCreatedTimestamp + ", heartRateType=" + this.heartRateType + ", heartRateValue=" + this.heartRateValue + ", reliability=" + this.reliability + ", display=" + this.display + ", syncStatus=" + this.syncStatus + ", modifiedTimestamp=" + this.modifiedTimestamp + ", updated=" + this.updated + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.clientDataId);
        parcel.writeString(this.ssoid);
        parcel.writeValue(this.deviceType);
        parcel.writeString(this.deviceUniqueId);
        parcel.writeLong(this.dataCreatedTimestamp);
        parcel.writeInt(this.heartRateType);
        parcel.writeInt(this.heartRateValue);
        parcel.writeValue(this.reliability);
        parcel.writeInt(this.display);
        parcel.writeInt(this.syncStatus);
        parcel.writeLong(this.modifiedTimestamp);
        parcel.writeInt(this.updated);
    }

    public DBHeartRate(Parcel parcel) {
        this.ssoid = "";
        this.deviceUniqueId = "";
        this.clientDataId = parcel.readString();
        String string = parcel.readString();
        Objects.requireNonNull(string);
        this.ssoid = string;
        this.deviceType = (Integer) parcel.readValue(Integer.class.getClassLoader());
        String string2 = parcel.readString();
        Objects.requireNonNull(string2);
        this.deviceUniqueId = string2;
        this.dataCreatedTimestamp = parcel.readLong();
        this.heartRateType = parcel.readInt();
        this.heartRateValue = parcel.readInt();
        this.reliability = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.display = parcel.readInt();
        this.syncStatus = parcel.readInt();
        this.modifiedTimestamp = parcel.readLong();
        this.updated = parcel.readInt();
    }
}
