package com.heytap.databaseengineservice.db.table;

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
import org.jetbrains.annotations.NotNull;

@Entity(primaryKeys = {"ssoid", "device_unique_id", "sport_mode", "start_timestamp"}, tableName = DBTableConstants.RecoveryHeartRate.TABLE_NAME)
@Keep
/* loaded from: classes8.dex */
public class DBRecoveryHeartRate extends SportHealthData implements Parcelable {
    public static final Parcelable.Creator<DBRecoveryHeartRate> CREATOR = new Parcelable.Creator<DBRecoveryHeartRate>() { // from class: com.heytap.databaseengineservice.db.table.DBRecoveryHeartRate.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBRecoveryHeartRate createFromParcel(Parcel parcel) {
            return new DBRecoveryHeartRate(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBRecoveryHeartRate[] newArray(int i) {
            return new DBRecoveryHeartRate[i];
        }
    };

    @ColumnInfo(name = "device_category")
    private String deviceCategory;

    @NonNull
    @ColumnInfo(name = "device_unique_id")
    private String deviceUniqueId;

    @ColumnInfo(name = "end_timestamp")
    private long endTimestamp;

    @ColumnInfo(name = DBTableConstants.RecoveryHeartRate.RECOVERY_HEART_RATE)
    private String recoveryHeartRate;

    @ColumnInfo(name = "sport_mode")
    private int sportMode;

    @NonNull
    @ColumnInfo(name = "ssoid")
    private String ssoid;

    @ColumnInfo(name = "start_timestamp")
    private long startTimestamp;

    @ColumnInfo(name = "version")
    private int version;

    public DBRecoveryHeartRate() {
        this.ssoid = "";
        this.deviceUniqueId = "";
    }

    public static String createRecoveryHeartRateTable() {
        return "create table if not exists DBRecoveryHeartRate(ssoid TEXT not null,device_unique_id TEXT not null,device_category TEXT,sport_mode INTEGER not null,start_timestamp INTEGER not null,end_timestamp INTEGER not null,recovery_heart_rate TEXT,version INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "device_unique_id" + Consistents.CONTACT_DOS + "sport_mode" + Consistents.CONTACT_DOS + "start_timestamp))";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDeviceCategory() {
        return this.deviceCategory;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public long getEndTimestamp() {
        return this.endTimestamp;
    }

    public String getRecoveryHeartRate() {
        return this.recoveryHeartRate;
    }

    public int getSportMode() {
        return this.sportMode;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public long getStartTimestamp() {
        return this.startTimestamp;
    }

    public int getVersion() {
        return this.version;
    }

    public void setDeviceCategory(String str) {
        this.deviceCategory = str;
    }

    public void setDeviceUniqueId(@NotNull String str) {
        this.deviceUniqueId = str;
    }

    public void setEndTimestamp(long j) {
        this.endTimestamp = j;
    }

    public void setRecoveryHeartRate(String str) {
        this.recoveryHeartRate = str;
    }

    public void setSportMode(int i) {
        this.sportMode = i;
    }

    public void setSsoid(@NotNull String str) {
        this.ssoid = str;
    }

    public void setStartTimestamp(long j) {
        this.startTimestamp = j;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public String toString() {
        return "DBRecoveryHeartRate{, deviceCategory='" + this.deviceCategory + "', sportMode=" + this.sportMode + ", startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ", recoveryHeartRate='" + this.recoveryHeartRate + "', version=" + this.version + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.ssoid);
        parcel.writeString(this.deviceUniqueId);
        parcel.writeString(this.deviceCategory);
        parcel.writeInt(this.sportMode);
        parcel.writeLong(this.startTimestamp);
        parcel.writeLong(this.endTimestamp);
        parcel.writeString(this.recoveryHeartRate);
        parcel.writeInt(this.version);
    }

    public DBRecoveryHeartRate(Parcel parcel) {
        this.ssoid = "";
        this.deviceUniqueId = "";
        this.ssoid = parcel.readString();
        this.deviceUniqueId = parcel.readString();
        this.deviceCategory = parcel.readString();
        this.sportMode = parcel.readInt();
        this.startTimestamp = parcel.readLong();
        this.endTimestamp = parcel.readLong();
        this.recoveryHeartRate = parcel.readString();
        this.version = parcel.readInt();
    }
}
