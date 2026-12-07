package com.heytap.databaseengineservice.db.table.snore;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sporthealth.blib.Consistents;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(primaryKeys = {"ssoid", "device_unique_id", DBTableConstants.SnoreFeatureTable.SNORE_START_TIMESTAMP}, tableName = DBTableConstants.SnoreFeatureTable.TABLE_NAME)
@Keep
/* loaded from: classes8.dex */
public class DBSnoreFeature extends SportHealthData implements Parcelable {
    public static final Parcelable.Creator<DBSnoreFeature> CREATOR = new Parcelable.Creator<DBSnoreFeature>() { // from class: com.heytap.databaseengineservice.db.table.snore.DBSnoreFeature.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBSnoreFeature createFromParcel(Parcel parcel) {
            return new DBSnoreFeature(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBSnoreFeature[] newArray(int i) {
            return new DBSnoreFeature[i];
        }
    };

    @ColumnInfo(name = "device_id")
    private String clientId;

    @NonNull
    @ColumnInfo(name = "device_unique_id")
    private String deviceUniqueId;

    @ColumnInfo(name = "display")
    private int display;

    @ColumnInfo(name = "features")
    private String features;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = "record_end_timestamp")
    private Long recordEndTimestamp;

    @ColumnInfo(name = "record_start_timestamp")
    private Long recordStartTimestamp;

    @ColumnInfo(name = DBTableConstants.SnoreFeatureTable.SNORE_END_TIMESTAMP)
    private long snoreEndTimestamp;

    @ColumnInfo(name = DBTableConstants.SnoreFeatureTable.SNORE_START_TIMESTAMP)
    private long snoreStartTimestamp;

    @NonNull
    @ColumnInfo(name = "ssoid")
    private String ssoid;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = "updated")
    private int updated;

    public DBSnoreFeature() {
        this.ssoid = "";
        this.deviceUniqueId = "";
        this.display = 1;
    }

    public static String createSnoreFeatureTable() {
        return "create table if not exists DBSnoreFeature(ssoid TEXT not null,device_unique_id TEXT not null,device_id TEXT,record_start_timestamp INTEGER,record_end_timestamp INTEGER,snore_start_timestamp INTEGER not null,snore_end_timestamp INTEGER not null,features TEXT,display INTEGER not null,sync_status INTEGER not null,modified_timestamp INTEGER not null,updated INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "device_unique_id" + Consistents.CONTACT_DOS + DBTableConstants.SnoreFeatureTable.SNORE_START_TIMESTAMP + "))";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getClientId() {
        return this.clientId;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public int getDisplay() {
        return this.display;
    }

    public String getFeatures() {
        return this.features;
    }

    public long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public Long getRecordEndTimestamp() {
        return this.recordEndTimestamp;
    }

    public Long getRecordStartTimestamp() {
        return this.recordStartTimestamp;
    }

    public long getSnoreEndTimestamp() {
        return this.snoreEndTimestamp;
    }

    public long getSnoreStartTimestamp() {
        return this.snoreStartTimestamp;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public String getSsoid() {
        return this.ssoid;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public long getStartTimestamp() {
        return this.snoreStartTimestamp;
    }

    public int getSyncStatus() {
        return this.syncStatus;
    }

    public int getUpdated() {
        return this.updated;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setDeviceUniqueId(String str) {
        this.deviceUniqueId = str;
    }

    public void setDisplay(int i) {
        this.display = i;
    }

    public void setFeatures(String str) {
        this.features = str;
    }

    public void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public void setRecordEndTimestamp(Long l) {
        this.recordEndTimestamp = l;
    }

    public void setRecordStartTimestamp(Long l) {
        this.recordStartTimestamp = l;
    }

    public void setSnoreEndTimestamp(long j) {
        this.snoreEndTimestamp = j;
    }

    public void setSnoreStartTimestamp(long j) {
        this.snoreStartTimestamp = j;
    }

    public void setSsoid(String str) {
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
        return "DBSnoreFeature{ssoid='" + this.ssoid + "', deviceUniqueId='" + this.deviceUniqueId + "', deviceId='" + this.clientId + "', recordStartTimestamp=" + this.recordStartTimestamp + ", recordEndTimestamp=" + this.recordEndTimestamp + ", snoreStartTimestamp=" + this.snoreStartTimestamp + ", snoreEndTimestamp=" + this.snoreEndTimestamp + ", features='" + this.features + "', display=" + this.display + ", syncStatus=" + this.syncStatus + ", modifiedTimestamp=" + this.modifiedTimestamp + ", updated=" + this.updated + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.ssoid);
        parcel.writeString(this.deviceUniqueId);
        parcel.writeString(this.clientId);
        parcel.writeValue(this.recordStartTimestamp);
        parcel.writeValue(this.recordEndTimestamp);
        parcel.writeLong(this.snoreStartTimestamp);
        parcel.writeLong(this.snoreEndTimestamp);
        parcel.writeString(this.features);
        parcel.writeInt(this.display);
        parcel.writeInt(this.syncStatus);
        parcel.writeLong(this.modifiedTimestamp);
        parcel.writeInt(this.updated);
    }

    public DBSnoreFeature(Parcel parcel) {
        this.ssoid = "";
        this.deviceUniqueId = "";
        this.display = 1;
        this.ssoid = parcel.readString();
        this.deviceUniqueId = parcel.readString();
        this.clientId = parcel.readString();
        this.recordStartTimestamp = (Long) parcel.readValue(Long.class.getClassLoader());
        this.recordEndTimestamp = (Long) parcel.readValue(Long.class.getClassLoader());
        this.snoreStartTimestamp = parcel.readLong();
        this.snoreEndTimestamp = parcel.readLong();
        this.features = parcel.readString();
        this.display = parcel.readInt();
        this.syncStatus = parcel.readInt();
        this.modifiedTimestamp = parcel.readLong();
        this.updated = parcel.readInt();
    }
}
