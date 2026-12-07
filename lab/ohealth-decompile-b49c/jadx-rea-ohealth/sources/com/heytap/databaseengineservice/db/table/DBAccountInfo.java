package com.heytap.databaseengineservice.db.table;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.google.android.gms.internal.wear_companion.zzfjs;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(tableName = "DBAccountInfo")
@Keep
/* loaded from: classes8.dex */
public class DBAccountInfo implements Parcelable {
    public static final Parcelable.Creator<DBAccountInfo> CREATOR = new Parcelable.Creator<DBAccountInfo>() { // from class: com.heytap.databaseengineservice.db.table.DBAccountInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBAccountInfo createFromParcel(Parcel parcel) {
            return new DBAccountInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBAccountInfo[] newArray(int i) {
            return new DBAccountInfo[i];
        }
    };

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private long accountInfoId;

    @ColumnInfo(name = "create_time")
    private long createTime;

    @ColumnInfo(name = "isLogin")
    private boolean login;

    @ColumnInfo(name = "ssoid")
    private String ssoid;

    @ColumnInfo(name = zzfjs.zzad)
    private String token;

    public DBAccountInfo() {
        this.createTime = System.currentTimeMillis();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getAccountInfoId() {
        return this.accountInfoId;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public boolean getLogin() {
        return this.login;
    }

    public String getSsoid() {
        return this.ssoid;
    }

    public String getToken() {
        return this.token;
    }

    public void setAccountInfoId(long j) {
        this.accountInfoId = j;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setLogin(boolean z) {
        this.login = z;
    }

    public void setSsoid(String str) {
        this.ssoid = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String toString() {
        return "DBAccountInfo{accountInfoId=" + this.accountInfoId + ", ssoid='" + this.ssoid + "', createTime=" + this.createTime + ", login=" + this.login + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.ssoid);
        parcel.writeString(this.token);
        parcel.writeLong(this.createTime);
        parcel.writeByte(this.login ? (byte) 1 : (byte) 0);
    }

    public DBAccountInfo(Parcel parcel) {
        this.createTime = System.currentTimeMillis();
        this.ssoid = parcel.readString();
        this.token = parcel.readString();
        this.createTime = parcel.readLong();
        this.login = parcel.readByte() != 0;
    }
}
