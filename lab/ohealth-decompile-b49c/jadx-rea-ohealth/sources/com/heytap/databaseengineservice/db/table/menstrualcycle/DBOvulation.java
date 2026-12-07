package com.heytap.databaseengineservice.db.table.menstrualcycle;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b%\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 92\u00020\u00012\u00020\u0002:\u00019Bw\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012B\t\b\u0016¢\u0006\u0004\b\u0011\u0010\u0013J\b\u0010.\u001a\u00020\u0004H\u0016J\b\u0010/\u001a\u00020\u0004H\u0016J\u000e\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0004J\b\u00103\u001a\u00020\u0004H\u0016J\u0006\u00104\u001a\u00020\bJ\u0016\u00105\u001a\u0002012\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\bR\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010\f\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR\u001e\u0010\r\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001dR\u001e\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010\u001dR\u001e\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001b\"\u0004\b+\u0010\u001dR\u001e\u0010\u0010\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010!\"\u0004\b-\u0010#¨\u0006:"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBOvulation;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "dataClient", "clientModel", "ovulaDate", "", "ovulationPreType", "ovulaDateAlgorTime", "", "ovulaBeginDate", "ovulaEndDate", "display", "syncStatus", "modifiedTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJIIIIJ)V", "()V", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "getClientModel", "setClientModel", "getOvulaDate", "()I", "setOvulaDate", "(I)V", "getOvulationPreType", "setOvulationPreType", "getOvulaDateAlgorTime", "()J", "setOvulaDateAlgorTime", "(J)V", "getOvulaBeginDate", "setOvulaBeginDate", "getOvulaEndDate", "setOvulaEndDate", "getDisplay", "setDisplay", "getSyncStatus", "setSyncStatus", "getModifiedTimestamp", "setModifiedTimestamp", "getSsoid", "getDeviceUniqueId", "setSsoid", "", "mSsoid", "toString", "describeContents", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Entity(primaryKeys = {"ssoid", "data_client", DBOvulation.OVULATION_PRE_TYPE, DBOvulation.OVULA_DATE}, tableName = DBOvulation.TABLE_NAME)
/* loaded from: classes8.dex */
public final class DBOvulation extends SportHealthData implements Parcelable {

    @NotNull
    public static final String CLIENT_MODEL = "client_model";

    @NotNull
    public static final String DATA_CLIENT = "data_client";

    @NotNull
    public static final String DISPLAY = "display";

    @NotNull
    public static final String MODIFIED_TIMESTAMP = "modified_timestamp";

    @NotNull
    public static final String OVULATION_PRE_TYPE = "ovulation_pre_type";

    @NotNull
    public static final String OVULA_BEGIN_DATE = "ovula_begin_date";

    @NotNull
    public static final String OVULA_DATE = "ovula_date";

    @NotNull
    public static final String OVULA_DATE_ALGOR_TIME = "ovula_date_algor_time";

    @NotNull
    public static final String OVULA_END_DATE = "ovula_end_date";

    @NotNull
    public static final String SSOID = "ssoid";

    @NotNull
    public static final String SYNC_STATUS = "sync_status";

    @NotNull
    public static final String TABLE_NAME = "DBOvulation";

    @ColumnInfo(name = "client_model")
    @Nullable
    private String clientModel;

    @ColumnInfo(name = "data_client")
    @NotNull
    private String dataClient;

    @ColumnInfo(name = "display")
    private int display;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = OVULA_BEGIN_DATE)
    private int ovulaBeginDate;

    @ColumnInfo(name = OVULA_DATE)
    private int ovulaDate;

    @ColumnInfo(name = OVULA_DATE_ALGOR_TIME)
    private long ovulaDateAlgorTime;

    @ColumnInfo(name = OVULA_END_DATE)
    private int ovulaEndDate;

    @ColumnInfo(name = OVULATION_PRE_TYPE)
    private int ovulationPreType;

    @ColumnInfo(name = "ssoid")
    @NotNull
    private String ssoid;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DBOvulation> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0005H\u0007J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\u0016\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBOvulation$Companion;", "", "<init>", "()V", "TABLE_NAME", "", "SSOID", "DATA_CLIENT", "CLIENT_MODEL", "OVULA_DATE", "OVULATION_PRE_TYPE", "OVULA_DATE_ALGOR_TIME", "OVULA_BEGIN_DATE", "OVULA_END_DATE", "DISPLAY", "SYNC_STATUS", "MODIFIED_TIMESTAMP", "createTable", "changePrimaryKey", "", "db", "Landroidx/sqlite/db/SupportSQLiteDatabase;", Constants.EXTRA_PARAMS, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String params() {
            String str = "ssoid,data_client,client_model,ovula_date,ovulation_pre_type,ovula_date_algor_time ,ovula_begin_date,ovula_end_date,display,sync_status,modified_timestamp";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        public final void changePrimaryKey(@NotNull SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            StringBuilder sb = new StringBuilder();
            sb.append("create table if not exists DBOvulation_copy(");
            sb.append("ssoid TEXT not null,");
            sb.append("data_client TEXT not null,");
            sb.append("client_model TEXT,");
            sb.append("ovula_date INTEGER not null,");
            sb.append("ovulation_pre_type INTEGER not null,");
            sb.append("ovula_date_algor_time INTEGER not null,");
            sb.append("ovula_begin_date INTEGER not null,");
            sb.append("ovula_end_date INTEGER not null,");
            sb.append("display INTEGER not null,");
            sb.append("sync_status INTEGER not null,");
            sb.append("modified_timestamp INTEGER not null,");
            sb.append("primary key(");
            sb.append("ssoid");
            sb.append(Consistents.CONTACT_DOS);
            sb.append("data_client");
            sb.append(Consistents.CONTACT_DOS);
            sb.append(DBOvulation.OVULATION_PRE_TYPE);
            sb.append(Consistents.CONTACT_DOS);
            sb.append(DBOvulation.OVULA_DATE);
            sb.append(")");
            sb.append(")");
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            db.execSQL(string);
            String str = "INSERT OR IGNORE INTO DBOvulation_copy (" + params() + ") SELECT " + params() + " FROM DBOvulation ORDER BY ovula_date asc, ovula_date_algor_time desc;";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            db.execSQL(str);
            db.execSQL("DROP TABLE DBOvulation;");
            String str2 = "ALTER TABLE DBOvulation_copy RENAME TO DBOvulation;";
            Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
            db.execSQL(str2);
        }

        @JvmStatic
        @NotNull
        public final String createTable() {
            String str = "create table if not exists DBOvulation(ssoid TEXT not null,data_client TEXT not null,client_model TEXT,ovula_date INTEGER not null,ovulation_pre_type INTEGER not null,ovula_date_algor_time INTEGER not null,ovula_begin_date INTEGER not null,ovula_end_date INTEGER not null,display INTEGER not null,sync_status INTEGER not null,modified_timestamp INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "data_client" + Consistents.CONTACT_DOS + DBOvulation.OVULATION_PRE_TYPE + Consistents.CONTACT_DOS + DBOvulation.OVULA_DATE_ALGOR_TIME + "))";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DBOvulation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBOvulation createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DBOvulation(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBOvulation[] newArray(int i) {
            return new DBOvulation[i];
        }
    }

    public /* synthetic */ DBOvulation(String str, String str2, String str3, int i, int i2, long j, int i3, int i4, int i5, int i6, long j2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) == 0 ? str2 : "", (i7 & 4) != 0 ? null : str3, (i7 & 8) != 0 ? 0 : i, (i7 & 16) != 0 ? 0 : i2, (i7 & 32) != 0 ? 0L : j, (i7 & 64) != 0 ? 0 : i3, (i7 & 128) != 0 ? 0 : i4, (i7 & 256) != 0 ? 1 : i5, (i7 & 512) == 0 ? i6 : 0, (i7 & 1024) != 0 ? 0L : j2);
    }

    @JvmStatic
    @NotNull
    public static final String createTable() {
        return INSTANCE.createTable();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Nullable
    public final String getClientModel() {
        return this.clientModel;
    }

    @NotNull
    public final String getDataClient() {
        return this.dataClient;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getDeviceUniqueId() {
        return this.dataClient;
    }

    public final int getDisplay() {
        return this.display;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final int getOvulaBeginDate() {
        return this.ovulaBeginDate;
    }

    public final int getOvulaDate() {
        return this.ovulaDate;
    }

    public final long getOvulaDateAlgorTime() {
        return this.ovulaDateAlgorTime;
    }

    public final int getOvulaEndDate() {
        return this.ovulaEndDate;
    }

    public final int getOvulationPreType() {
        return this.ovulationPreType;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    public final int getSyncStatus() {
        return this.syncStatus;
    }

    public final void setClientModel(@Nullable String str) {
        this.clientModel = str;
    }

    public final void setDataClient(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dataClient = str;
    }

    public final void setDisplay(int i) {
        this.display = i;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setOvulaBeginDate(int i) {
        this.ovulaBeginDate = i;
    }

    public final void setOvulaDate(int i) {
        this.ovulaDate = i;
    }

    public final void setOvulaDateAlgorTime(long j) {
        this.ovulaDateAlgorTime = j;
    }

    public final void setOvulaEndDate(int i) {
        this.ovulaEndDate = i;
    }

    public final void setOvulationPreType(int i) {
        this.ovulationPreType = i;
    }

    public final void setSsoid(@NotNull String mSsoid) {
        Intrinsics.checkNotNullParameter(mSsoid, "mSsoid");
        this.ssoid = mSsoid;
    }

    public final void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "DBOvulation(ssoid='" + this.ssoid + "', dataClient='" + this.dataClient + "', clientModel=" + this.clientModel + ", ovulaDate=" + this.ovulaDate + ", ovulationPreType=" + this.ovulationPreType + ", ovulaDateAlgorTime=" + this.ovulaDateAlgorTime + ", ovulaBeginDate=" + this.ovulaBeginDate + ", ovulaEndDate=" + this.ovulaEndDate + ", display=" + this.display + ", syncStatus=" + this.syncStatus + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.dataClient);
        dest.writeString(this.clientModel);
        dest.writeInt(this.ovulaDate);
        dest.writeInt(this.ovulationPreType);
        dest.writeLong(this.ovulaDateAlgorTime);
        dest.writeInt(this.ovulaBeginDate);
        dest.writeInt(this.ovulaEndDate);
        dest.writeInt(this.display);
        dest.writeInt(this.syncStatus);
        dest.writeLong(this.modifiedTimestamp);
    }

    public DBOvulation(@NotNull String ssoid, @NotNull String dataClient, @Nullable String str, int i, int i2, long j, int i3, int i4, int i5, int i6, long j2) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        this.ssoid = ssoid;
        this.dataClient = dataClient;
        this.clientModel = str;
        this.ovulaDate = i;
        this.ovulationPreType = i2;
        this.ovulaDateAlgorTime = j;
        this.ovulaBeginDate = i3;
        this.ovulaEndDate = i4;
        this.display = i5;
        this.syncStatus = i6;
        this.modifiedTimestamp = j2;
    }

    public DBOvulation() {
        this("", "", null, 0, 0, 0L, 0, 0, 0, 0, 0L);
    }
}
