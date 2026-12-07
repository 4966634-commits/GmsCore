package com.heytap.databaseengineservice.db.table.weight;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Objects;

@Entity(primaryKeys = {"ssoid", "user_tag_id", DBTableConstants.DBWeightBodyFatTable.WEIGHT_ID}, tableName = DBTableConstants.DBWeightBodyFatTable.TABLE_NAME)
@Keep
/* loaded from: classes8.dex */
public class DBWeightBodyFat extends SportHealthData implements Parcelable {
    public static final Parcelable.Creator<DBWeightBodyFat> CREATOR = new Parcelable.Creator<DBWeightBodyFat>() { // from class: com.heytap.databaseengineservice.db.table.weight.DBWeightBodyFat.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBWeightBodyFat createFromParcel(Parcel parcel) {
            return new DBWeightBodyFat(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBWeightBodyFat[] newArray(int i) {
            return new DBWeightBodyFat[i];
        }
    };

    @ColumnInfo(name = DBTableConstants.DBWeightBodyFatTable.BIND_CHANNEL)
    private int bindChannel;

    @ColumnInfo(name = "bmi")
    private String bmi;

    @ColumnInfo(name = "body_advice_text")
    private String bodyAdviceText;

    @ColumnInfo(name = "body_style_text")
    private String bodyStyleText;

    @ColumnInfo(name = "deleted")
    private int deleted;

    @NonNull
    @ColumnInfo(name = "device_unique_id")
    private String deviceUniqueId;

    @ColumnInfo(name = DBTableConstants.DBWeightBodyFatTable.MEASUREMENT_TIMESTAMP)
    private long measurementTime;

    @ColumnInfo(name = "metadata")
    private String metadata;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTime;

    @NonNull
    @ColumnInfo(name = DBTableConstants.DBWeightBodyFatTable.OLD_USER_TAG_ID)
    private String oldUserTagId;

    @ColumnInfo(name = DBTableConstants.DBWeightBodyFatTable.OPEN_ID)
    private String openId;

    @ColumnInfo(name = DBTableConstants.DBWeightBodyFatTable.RESISTANCE)
    private String resistance;

    @ColumnInfo(name = DBTableConstants.DBWeightBodyFatTable.SN)
    private String sn;

    @NonNull
    @ColumnInfo(name = "ssoid")
    private String ssoid;

    @ColumnInfo(name = "sub_account")
    private int subAccount;

    @NonNull
    @ColumnInfo(name = "user_tag_id")
    private String userTagId;

    @ColumnInfo(name = "weight")
    private String weight;

    @NonNull
    @ColumnInfo(name = DBTableConstants.DBWeightBodyFatTable.WEIGHT_ID)
    private String weightId;

    @ColumnInfo(name = DBTableConstants.DBWeightBodyFatTable.WEIGHT_STATUS)
    private int weightStatus;

    public DBWeightBodyFat() {
        this.ssoid = "";
        this.deviceUniqueId = "";
        this.userTagId = "";
        this.oldUserTagId = "";
        this.weightId = "";
    }

    public static String createWeightBodyFatTableSQL() {
        return "create table if not exists DBWeightBodyFatTable(ssoid TEXT not null,device_unique_id TEXT not null,sn TEXT,open_id TEXT,bind_channel INTEGER not null,measurement_timestamp INTEGER not null,resistance TEXT,sub_account INTEGER not null,user_tag_id TEXT not null,old_user_tag_id TEXT not null,deleted INTEGER not null,weight TEXT,weight_id TEXT not null,bmi TEXT,weight_status INTEGER not null,body_style_text TEXT,body_advice_text TEXT,metadata TEXT,modified_timestamp INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "user_tag_id" + Consistents.CONTACT_DOS + DBTableConstants.DBWeightBodyFatTable.WEIGHT_ID + "))";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getBindChannel() {
        return this.bindChannel;
    }

    public String getBmi() {
        return this.bmi;
    }

    public String getBodyAdviceText() {
        return this.bodyAdviceText;
    }

    public String getBodyStyleText() {
        return this.bodyStyleText;
    }

    public int getDeleted() {
        return this.deleted;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NonNull
    public String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public long getMeasurementTime() {
        return this.measurementTime;
    }

    public String getMetadata() {
        return this.metadata;
    }

    public long getModifiedTime() {
        return this.modifiedTime;
    }

    @NonNull
    public String getOldUserTagId() {
        return this.oldUserTagId;
    }

    public String getOpenId() {
        return this.openId;
    }

    public String getResistance() {
        return this.resistance;
    }

    public String getSn() {
        return this.sn;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NonNull
    public String getSsoid() {
        return this.ssoid;
    }

    public int getSubAccount() {
        return this.subAccount;
    }

    @NonNull
    public String getUserTagId() {
        return this.userTagId;
    }

    public String getWeight() {
        return this.weight;
    }

    @NonNull
    public String getWeightId() {
        return this.weightId;
    }

    public int getWeightStatus() {
        return this.weightStatus;
    }

    public void setBindChannel(int i) {
        this.bindChannel = i;
    }

    public void setBmi(String str) {
        this.bmi = str;
    }

    public void setBodyAdviceText(String str) {
        this.bodyAdviceText = str;
    }

    public void setBodyStyleText(String str) {
        this.bodyStyleText = str;
    }

    public void setDeleted(int i) {
        this.deleted = i;
    }

    public void setDeviceUniqueId(@NonNull String str) {
        this.deviceUniqueId = str;
    }

    public void setMeasurementTime(long j) {
        this.measurementTime = j;
    }

    public void setMetadata(String str) {
        this.metadata = str;
    }

    public void setModifiedTime(long j) {
        this.modifiedTime = j;
    }

    public void setOldUserTagId(@NonNull String str) {
        this.oldUserTagId = str;
    }

    public void setOpenId(String str) {
        this.openId = str;
    }

    public void setResistance(String str) {
        this.resistance = str;
    }

    public void setSn(String str) {
        this.sn = str;
    }

    public void setSsoid(@NonNull String str) {
        this.ssoid = str;
    }

    public void setSubAccount(int i) {
        this.subAccount = i;
    }

    public void setUserTagId(@NonNull String str) {
        this.userTagId = str;
    }

    public void setWeight(String str) {
        this.weight = str;
    }

    public void setWeightId(@NonNull String str) {
        this.weightId = str;
    }

    public void setWeightStatus(int i) {
        this.weightStatus = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public String toString() {
        return "DBWeightBodyFat{ssoid='" + this.ssoid + "', deviceUniqueId='" + this.deviceUniqueId + "', sn='" + this.sn + "', openId='" + this.openId + "', bindChannel=" + this.bindChannel + ", resistance='" + this.resistance + "', measurementTimestamp=" + this.measurementTime + ", subAccount=" + this.subAccount + ", userTagId='" + this.userTagId + "', oldUserTagId='" + this.oldUserTagId + "', deleted=" + this.deleted + ", weight='" + this.weight + "', weightId='" + this.weightId + "', bmi='" + this.bmi + "', weightStatus=" + this.weightStatus + ", bodyStyleText='" + this.bodyStyleText + "', bodyAdviceText='" + this.bodyAdviceText + "', metadata='" + this.metadata + "', modifiedTimestamp=" + this.modifiedTime + "} ";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.ssoid);
        parcel.writeString(this.deviceUniqueId);
        parcel.writeString(this.sn);
        parcel.writeString(this.openId);
        parcel.writeInt(this.bindChannel);
        parcel.writeString(this.resistance);
        parcel.writeLong(this.measurementTime);
        parcel.writeInt(this.subAccount);
        parcel.writeString(this.userTagId);
        parcel.writeString(this.oldUserTagId);
        parcel.writeInt(this.deleted);
        parcel.writeString(this.weight);
        parcel.writeString(this.weightId);
        parcel.writeString(this.bmi);
        parcel.writeInt(this.weightStatus);
        parcel.writeString(this.bodyStyleText);
        parcel.writeString(this.bodyAdviceText);
        parcel.writeString(this.metadata);
        parcel.writeLong(this.modifiedTime);
    }

    public DBWeightBodyFat(Parcel parcel) {
        this.ssoid = "";
        this.deviceUniqueId = "";
        this.userTagId = "";
        this.oldUserTagId = "";
        this.weightId = "";
        String string = parcel.readString();
        Objects.requireNonNull(string);
        this.ssoid = string;
        String string2 = parcel.readString();
        Objects.requireNonNull(string2);
        this.deviceUniqueId = string2;
        this.sn = parcel.readString();
        this.openId = parcel.readString();
        this.bindChannel = parcel.readInt();
        this.resistance = parcel.readString();
        this.measurementTime = parcel.readLong();
        this.subAccount = parcel.readInt();
        String string3 = parcel.readString();
        Objects.requireNonNull(string3);
        this.userTagId = string3;
        String string4 = parcel.readString();
        Objects.requireNonNull(string4);
        this.oldUserTagId = string4;
        this.deleted = parcel.readInt();
        this.weight = parcel.readString();
        String string5 = parcel.readString();
        Objects.requireNonNull(string5);
        this.weightId = string5;
        this.bmi = parcel.readString();
        this.weightStatus = parcel.readInt();
        this.bodyStyleText = parcel.readString();
        this.bodyAdviceText = parcel.readString();
        this.metadata = parcel.readString();
        this.modifiedTime = parcel.readLong();
    }
}
