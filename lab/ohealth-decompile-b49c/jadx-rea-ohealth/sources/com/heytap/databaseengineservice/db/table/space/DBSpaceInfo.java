package com.heytap.databaseengineservice.db.table.space;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(tableName = DBTableConstants.DBSpaceInfoTable.TABLE_NAME)
@Keep
/* loaded from: classes8.dex */
public class DBSpaceInfo implements Parcelable {
    public static final Parcelable.Creator<DBSpaceInfo> CREATOR = new Parcelable.Creator<DBSpaceInfo>() { // from class: com.heytap.databaseengineservice.db.table.space.DBSpaceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBSpaceInfo createFromParcel(Parcel parcel) {
            return new DBSpaceInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBSpaceInfo[] newArray(int i) {
            return new DBSpaceInfo[i];
        }
    };

    @ColumnInfo(name = DBTableConstants.DBSpaceInfoTable.CARD_CODE)
    private String cardCode;

    @ColumnInfo(name = DBTableConstants.DBSpaceInfoTable.CONTAINER_CODE)
    private String containerCode;

    @ColumnInfo(name = DBTableConstants.DBSpaceInfoTable.CONTAINER_TITLE)
    private String containerTitle;

    @ColumnInfo(name = DBTableConstants.DBSpaceInfoTable.CONTAINER_TYPE)
    private int containerType;

    @ColumnInfo(name = DBTableConstants.DBSpaceInfoTable.DISPLAY_ENDTIME)
    private long displayEndTime;

    @ColumnInfo(name = DBTableConstants.DBSpaceInfoTable.DISPLAY_STARTTIME)
    private long displayStatTime;

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private long id;

    @ColumnInfo(name = DBTableConstants.DBSpaceInfoTable.MATERIELLIST)
    private String materielList;

    @ColumnInfo(name = DBTableConstants.DBSpaceInfoTable.MORE_JUMPURL)
    private String moreJumplUrl;

    @ColumnInfo(name = DBTableConstants.DBSpaceInfoTable.MORE_TITLE)
    private String moreTitle;

    @ColumnInfo(name = DBTableConstants.DBSpaceInfoTable.PAGE_CODE)
    private String pageCode;

    @ColumnInfo(name = "priority")
    private int priority;

    @ColumnInfo(name = DBTableConstants.DBSpaceInfoTable.STRATEGY_CODE)
    private String strategyCode;

    public DBSpaceInfo() {
    }

    public static String createSpaceInfoTableSQL() {
        return "create table if not exists DBSpaceInfo(_id INTEGER primary key autoincrement not null,strategy_code TEXT,container_type INTEGER not null,container_code TEXT,page_code TEXT,card_code TEXT,container_title TEXT,more_title TEXT,more_jumpUrl TEXT,display_startTime INTEGER not null,display_endTime INTEGER not null,priority INTEGER not null,materielList TEXT)";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCardCode() {
        return this.cardCode;
    }

    public String getContainerCode() {
        return this.containerCode;
    }

    public String getContainerTitle() {
        return this.containerTitle;
    }

    public int getContainerType() {
        return this.containerType;
    }

    public long getDisplayEndTime() {
        return this.displayEndTime;
    }

    public long getDisplayStatTime() {
        return this.displayStatTime;
    }

    public long getId() {
        return this.id;
    }

    public String getMaterielList() {
        return this.materielList;
    }

    public String getMoreJumplUrl() {
        return this.moreJumplUrl;
    }

    public String getMoreTitle() {
        return this.moreTitle;
    }

    public String getPageCode() {
        return this.pageCode;
    }

    public int getPriority() {
        return this.priority;
    }

    public String getStrategyCode() {
        return this.strategyCode;
    }

    public void setCardCode(String str) {
        this.cardCode = str;
    }

    public void setContainerCode(String str) {
        this.containerCode = str;
    }

    public void setContainerTitle(String str) {
        this.containerTitle = str;
    }

    public void setContainerType(int i) {
        this.containerType = i;
    }

    public void setDisplayEndTime(long j) {
        this.displayEndTime = j;
    }

    public void setDisplayStatTime(long j) {
        this.displayStatTime = j;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setMaterielList(String str) {
        this.materielList = str;
    }

    public void setMoreJumplUrl(String str) {
        this.moreJumplUrl = str;
    }

    public void setMoreTitle(String str) {
        this.moreTitle = str;
    }

    public void setPageCode(String str) {
        this.pageCode = str;
    }

    public void setPriority(int i) {
        this.priority = i;
    }

    public void setStrategyCode(String str) {
        this.strategyCode = str;
    }

    public String toString() {
        return "DBSpaceInfo{id=" + this.id + ", strategyCode='" + this.strategyCode + "', containerType=" + this.containerType + ", containerCode='" + this.containerCode + "', pageCode='" + this.pageCode + "', cardCode='" + this.cardCode + "', containerTitle='" + this.containerTitle + "', moreTitle='" + this.moreTitle + "', moreJumplUrl='" + this.moreJumplUrl + "', displayStatTime=" + this.displayStatTime + ", displayEndTime=" + this.displayEndTime + ", priority=" + this.priority + ", materielList='" + this.materielList + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.strategyCode);
        parcel.writeInt(this.containerType);
        parcel.writeString(this.containerCode);
        parcel.writeString(this.pageCode);
        parcel.writeString(this.cardCode);
        parcel.writeString(this.containerTitle);
        parcel.writeString(this.moreTitle);
        parcel.writeString(this.moreJumplUrl);
        parcel.writeLong(this.displayStatTime);
        parcel.writeLong(this.displayEndTime);
        parcel.writeInt(this.priority);
        parcel.writeString(this.materielList);
    }

    public DBSpaceInfo(Parcel parcel) {
        this.id = parcel.readLong();
        this.strategyCode = parcel.readString();
        this.containerType = parcel.readInt();
        this.containerCode = parcel.readString();
        this.pageCode = parcel.readString();
        this.cardCode = parcel.readString();
        this.containerTitle = parcel.readString();
        this.moreTitle = parcel.readString();
        this.moreJumplUrl = parcel.readString();
        this.displayStatTime = parcel.readLong();
        this.displayEndTime = parcel.readLong();
        this.priority = parcel.readInt();
        this.materielList = parcel.readString();
    }
}
