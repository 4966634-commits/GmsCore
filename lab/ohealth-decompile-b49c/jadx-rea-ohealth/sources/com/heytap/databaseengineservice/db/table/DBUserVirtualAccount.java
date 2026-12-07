package com.heytap.databaseengineservice.db.table;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Entity(primaryKeys = {"ssoid", DBTableConstants.UserVirtualAccount.VIRTUAL_SSOID, "device_unique_id"}, tableName = DBTableConstants.UserVirtualAccount.TABLE_NAME)
@Keep
/* loaded from: classes8.dex */
public class DBUserVirtualAccount implements Parcelable {
    public static final Parcelable.Creator<DBUserVirtualAccount> CREATOR = new Parcelable.Creator<DBUserVirtualAccount>() { // from class: com.heytap.databaseengineservice.db.table.DBUserVirtualAccount.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBUserVirtualAccount createFromParcel(Parcel parcel) {
            return new DBUserVirtualAccount(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBUserVirtualAccount[] newArray(int i) {
            return new DBUserVirtualAccount[i];
        }
    };

    @ColumnInfo(name = DBTableConstants.UserVirtualAccount.BIND_STATUS)
    private int bindStatus;

    @ColumnInfo(name = DBTableConstants.UserVirtualAccount.CREATE_TIMESTAMP)
    private long createTime;

    @ColumnInfo(name = "device_name")
    private String deviceName;

    @NonNull
    @ColumnInfo(name = "device_unique_id")
    private String deviceUniqueId;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = DBTableConstants.UserVirtualAccount.NICK_NAME)
    private String nickName;

    @ColumnInfo(name = DBTableConstants.UserVirtualAccount.REAL_SSOID)
    private String realSsoid;

    @NonNull
    @ColumnInfo(name = "ssoid")
    private String ssoid;

    @NonNull
    @ColumnInfo(name = DBTableConstants.UserVirtualAccount.VIRTUAL_SSOID)
    private String virtualSsoid;

    public DBUserVirtualAccount() {
        this.ssoid = "";
        this.virtualSsoid = "";
        this.deviceUniqueId = "";
    }

    public static String createTable() {
        return "create table if not exists DBUserVirtualAccount(ssoid TEXT not null,virtual_ssoid TEXT not null,real_ssoid TEXT,device_name TEXT,device_unique_id TEXT not null,nick_name TEXT,bind_status INTEGER not null,create_timestamp INTEGER not null,modified_timestamp INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + DBTableConstants.UserVirtualAccount.VIRTUAL_SSOID + Consistents.CONTACT_DOS + "device_unique_id))";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getBindStatus() {
        return this.bindStatus;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    @NotNull
    public String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public String getNickName() {
        return this.nickName;
    }

    public String getRealSsoid() {
        return this.realSsoid;
    }

    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    @NotNull
    public String getVirtualSsoid() {
        return this.virtualSsoid;
    }

    public void setBindStatus(int i) {
        this.bindStatus = i;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setDeviceUniqueId(@NotNull String str) {
        this.deviceUniqueId = str;
    }

    public void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public void setRealSsoid(String str) {
        this.realSsoid = str;
    }

    public void setSsoid(@NotNull String str) {
        this.ssoid = str;
    }

    public void setVirtualSsoid(@NotNull String str) {
        this.virtualSsoid = str;
    }

    public String toString() {
        return "DBUserVirtualAccount{ssoid='" + this.ssoid + "', virtualSsoid='" + this.virtualSsoid + "', realSsoid='" + this.realSsoid + "', deviceName='" + this.deviceName + "', deviceUniqueId='" + this.deviceUniqueId + "', nickName='" + this.nickName + "', bindStatus=" + this.bindStatus + ", createTime=" + this.createTime + ", modifiedTimestamp=" + this.modifiedTimestamp + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.ssoid);
        parcel.writeString(this.virtualSsoid);
        parcel.writeString(this.realSsoid);
        parcel.writeString(this.deviceName);
        parcel.writeString(this.deviceUniqueId);
        parcel.writeString(this.nickName);
        parcel.writeInt(this.bindStatus);
        parcel.writeLong(this.createTime);
        parcel.writeLong(this.modifiedTimestamp);
    }

    public DBUserVirtualAccount(Parcel parcel) {
        this.ssoid = "";
        this.virtualSsoid = "";
        this.deviceUniqueId = "";
        String string = parcel.readString();
        Objects.requireNonNull(string);
        this.ssoid = string;
        String string2 = parcel.readString();
        Objects.requireNonNull(string2);
        this.virtualSsoid = string2;
        this.realSsoid = parcel.readString();
        this.deviceName = parcel.readString();
        String string3 = parcel.readString();
        Objects.requireNonNull(string3);
        this.deviceUniqueId = string3;
        this.nickName = parcel.readString();
        this.bindStatus = parcel.readInt();
        this.createTime = parcel.readLong();
        this.modifiedTimestamp = parcel.readLong();
    }
}
