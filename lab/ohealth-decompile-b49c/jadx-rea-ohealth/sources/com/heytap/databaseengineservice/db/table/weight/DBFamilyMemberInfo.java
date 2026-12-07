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

@Entity(primaryKeys = {"ssoid", "user_tag_id"}, tableName = DBTableConstants.DBFamilyMemberInfoTable.TABLE_NAME)
@Keep
/* loaded from: classes8.dex */
public class DBFamilyMemberInfo extends SportHealthData implements Parcelable {
    public static final Parcelable.Creator<DBFamilyMemberInfo> CREATOR = new Parcelable.Creator<DBFamilyMemberInfo>() { // from class: com.heytap.databaseengineservice.db.table.weight.DBFamilyMemberInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBFamilyMemberInfo createFromParcel(Parcel parcel) {
            return new DBFamilyMemberInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBFamilyMemberInfo[] newArray(int i) {
            return new DBFamilyMemberInfo[i];
        }
    };

    @ColumnInfo(name = DBTableConstants.DBFamilyMemberInfoTable.AVATAR)
    private String avatar;

    @ColumnInfo(name = DBTableConstants.DBFamilyMemberInfoTable.BIRTHDAY)
    private String birthday;

    @ColumnInfo(name = DBTableConstants.DBFamilyMemberInfoTable.CREATED_TIMESTAMP)
    private long createTimestamp;

    @ColumnInfo(name = "deleted")
    private int deleted;

    @ColumnInfo(name = DBTableConstants.DBFamilyMemberInfoTable.HEIGHT)
    private String height;

    @ColumnInfo(name = DBTableConstants.DBFamilyMemberInfoTable.LAST_WEIGHT)
    private int lastWeight;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = DBTableConstants.DBFamilyMemberInfoTable.SEX)
    private String sex;

    @NonNull
    @ColumnInfo(name = "ssoid")
    private String ssoid;

    @ColumnInfo(name = "sub_account")
    private int subAccount;

    @ColumnInfo(name = DBTableConstants.DBFamilyMemberInfoTable.USER_NAME)
    private String userName;

    @NonNull
    @ColumnInfo(name = "user_tag_id")
    private String userTagId;

    public DBFamilyMemberInfo() {
        this.ssoid = "";
        this.userName = "";
        this.userTagId = "";
    }

    public static String createFamilyMemberInfoTableSQL() {
        return "create table if not exists DBFamilyMemberInfoTable(ssoid TEXT not null,user_name TEXT,sub_account INTEGER not null,user_tag_id TEXT not null,deleted INTEGER not null,sex TEXT,height TEXT,birthday TEXT,avatar TEXT,last_weight INTEGER not null,created_timestamp INTEGER not null,modified_timestamp INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "user_tag_id))";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getBirthday() {
        return this.birthday;
    }

    public long getCreateTimestamp() {
        return this.createTimestamp;
    }

    public int getDeleted() {
        return this.deleted;
    }

    public String getHeight() {
        return this.height;
    }

    public int getLastWeight() {
        return this.lastWeight;
    }

    public long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public String getSex() {
        return this.sex;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public String getSsoid() {
        return this.ssoid;
    }

    public int getSubAccount() {
        return this.subAccount;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getUserTagId() {
        return this.userTagId;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setBirthday(String str) {
        this.birthday = str;
    }

    public void setCreateTimestamp(long j) {
        this.createTimestamp = j;
    }

    public void setDeleted(int i) {
        this.deleted = i;
    }

    public void setHeight(String str) {
        this.height = str;
    }

    public void setLastWeight(int i) {
        this.lastWeight = i;
    }

    public void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public void setSex(String str) {
        this.sex = str;
    }

    public void setSsoid(String str) {
        this.ssoid = str;
    }

    public void setSubAccount(int i) {
        this.subAccount = i;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public void setUserTagId(String str) {
        this.userTagId = str;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public String toString() {
        return "DBFamilyMemberInfo{  userName='" + this.userName + "', subAccount=" + this.subAccount + ", userTagId='" + this.userTagId + "', sex='" + this.sex + "', deleted=" + this.deleted + ", height'=" + this.height + "', birthday='" + this.birthday + "', avatar='" + this.avatar + "', lastWeight=" + this.lastWeight + ", createTimestamp=" + this.createTimestamp + ", modifiedTimestamp=" + this.modifiedTimestamp + "} ";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.ssoid);
        parcel.writeString(this.userName);
        parcel.writeInt(this.subAccount);
        parcel.writeString(this.userTagId);
        parcel.writeInt(this.deleted);
        parcel.writeString(this.sex);
        parcel.writeString(this.height);
        parcel.writeString(this.birthday);
        parcel.writeString(this.avatar);
        parcel.writeInt(this.lastWeight);
        parcel.writeLong(this.createTimestamp);
        parcel.writeLong(this.modifiedTimestamp);
    }

    public DBFamilyMemberInfo(Parcel parcel) {
        this.ssoid = "";
        this.userName = "";
        this.userTagId = "";
        String string = parcel.readString();
        Objects.requireNonNull(string);
        this.ssoid = string;
        this.userName = parcel.readString();
        this.subAccount = parcel.readInt();
        String string2 = parcel.readString();
        Objects.requireNonNull(string2);
        this.userTagId = string2;
        this.deleted = parcel.readInt();
        this.sex = parcel.readString();
        this.height = parcel.readString();
        this.birthday = parcel.readString();
        this.avatar = parcel.readString();
        this.lastWeight = parcel.readInt();
        this.createTimestamp = parcel.readLong();
        this.modifiedTimestamp = parcel.readLong();
    }
}
