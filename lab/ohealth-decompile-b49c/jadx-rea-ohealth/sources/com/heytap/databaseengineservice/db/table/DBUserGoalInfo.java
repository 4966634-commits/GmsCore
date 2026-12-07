package com.heytap.databaseengineservice.db.table;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(tableName = "DBUserGoalInfo")
@Keep
/* loaded from: classes8.dex */
public class DBUserGoalInfo implements Parcelable {
    public static final Parcelable.Creator<DBUserGoalInfo> CREATOR = new Parcelable.Creator<DBUserGoalInfo>() { // from class: com.heytap.databaseengineservice.db.table.DBUserGoalInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBUserGoalInfo createFromParcel(Parcel parcel) {
            return new DBUserGoalInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBUserGoalInfo[] newArray(int i) {
            return new DBUserGoalInfo[i];
        }
    };

    @ColumnInfo(name = "dead_line")
    private int deadLine;

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private long goalInfoId;

    @ColumnInfo(name = "modified_time")
    private long modifiedTime;

    @ColumnInfo(name = "ssoid")
    private String ssoid;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = "type")
    private int type;

    @ColumnInfo(name = "value")
    private String value;

    public DBUserGoalInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDeadLine() {
        return this.deadLine;
    }

    public long getGoalInfoId() {
        return this.goalInfoId;
    }

    public long getModifiedTime() {
        return this.modifiedTime;
    }

    public String getSsoid() {
        return this.ssoid;
    }

    public int getSyncStatus() {
        return this.syncStatus;
    }

    public int getType() {
        return this.type;
    }

    public String getValue() {
        return this.value;
    }

    public void setDeadLine(int i) {
        this.deadLine = i;
    }

    public void setGoalInfoId(long j) {
        this.goalInfoId = j;
    }

    public void setModifiedTime(long j) {
        this.modifiedTime = j;
    }

    public void setSsoid(String str) {
        this.ssoid = str;
    }

    public void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        return "DBUserGoal{goalInfoId=" + this.goalInfoId + ", type=" + this.type + ", value='" + this.value + "', deadLine=" + this.deadLine + ", syncStatus=" + this.syncStatus + ", modifiedTime=" + this.modifiedTime + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.ssoid);
        parcel.writeInt(this.type);
        parcel.writeString(this.value);
        parcel.writeInt(this.deadLine);
        parcel.writeInt(this.syncStatus);
        parcel.writeLong(this.modifiedTime);
    }

    public DBUserGoalInfo(Parcel parcel) {
        this.ssoid = parcel.readString();
        this.type = parcel.readInt();
        this.value = parcel.readString();
        this.deadLine = parcel.readInt();
        this.syncStatus = parcel.readInt();
        this.modifiedTime = parcel.readLong();
    }
}
