package com.heytap.databaseengineservice.db.table.sleepdaystat;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b2\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0001CB©\u0001\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u00108\u001a\u00020\u0004H\u0016J\b\u00109\u001a\u00020\u0004H\u0016J\b\u0010:\u001a\u00020\u0007H\u0016J\u000e\u0010;\u001a\u00020<2\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010=\u001a\u00020\u0004H\u0016J\u0006\u0010>\u001a\u00020\u0007J\u0016\u0010?\u001a\u00020<2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u0007R\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001e\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001e\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001e\u0010\r\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\u001e\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010%\"\u0004\b)\u0010'R\u001e\u0010\u0010\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010%\"\u0004\b+\u0010'R\u001e\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R\u001e\u0010\u0012\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010%\"\u0004\b/\u0010'R\u001e\u0010\u0013\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010%\"\u0004\b1\u0010'R \u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u0010\u0015\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010%\"\u0004\b7\u0010'¨\u0006D"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/sleepdaystat/DBSleepMainData;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "deviceUniqueId", "date", "", "sleep3HoursBeforeTime", "", "sleepInTime", "sleepOutTime", "sleepInTimeMinutesOffset", "sleepOutTimeMinutesOffset", "totalSleepTime", "totalDeepSleepTime", "totalLightlySleepTime", "totalREMSleepTime", "totalWakeTime", "wakeCount", "sleepUnitDataList", "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJJJJJIIIIIILjava/lang/String;I)V", "getSleep3HoursBeforeTime", "()J", "setSleep3HoursBeforeTime", "(J)V", "getSleepInTime", "setSleepInTime", "getSleepOutTime", "setSleepOutTime", "getSleepInTimeMinutesOffset", "setSleepInTimeMinutesOffset", "getSleepOutTimeMinutesOffset", "setSleepOutTimeMinutesOffset", "getTotalSleepTime", "()I", "setTotalSleepTime", "(I)V", "getTotalDeepSleepTime", "setTotalDeepSleepTime", "getTotalLightlySleepTime", "setTotalLightlySleepTime", "getTotalREMSleepTime", "setTotalREMSleepTime", "getTotalWakeTime", "setTotalWakeTime", "getWakeCount", "setWakeCount", "getSleepUnitDataList", "()Ljava/lang/String;", "setSleepUnitDataList", "(Ljava/lang/String;)V", "getSource", "setSource", "getSsoid", "getDeviceUniqueId", "getDate", "setDate", "", "toString", "describeContents", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Entity(primaryKeys = {"ssoid", "date"}, tableName = DBTableConstants.DBSleepDataStatTable.DAY_MAIN_TABLE_NAME)
/* renamed from: com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepMainData, reason: from toString */
/* loaded from: classes8.dex */
public final class SleepMainData extends SportHealthData implements Parcelable {

    @ColumnInfo(name = "date")
    private int date;

    @ColumnInfo(name = "device_unique_id")
    @NotNull
    private String deviceUniqueId;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.SLEEP_3_HOURS_BEFOR)
    private long sleep3HoursBeforeTime;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.SLEEP_IN_TIMESTAMP)
    private long sleepInTime;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.SLEEP_IN_MINUTE)
    private long sleepInTimeMinutesOffset;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_TIMESTAMP)
    private long sleepOutTime;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_MINUTE)
    private long sleepOutTimeMinutesOffset;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.SLEEP_UNIT_DATA)
    @Nullable
    private String sleepUnitDataList;

    @ColumnInfo(name = "source")
    private int source;

    @ColumnInfo(name = "ssoid")
    @NotNull
    private String ssoid;

    @ColumnInfo(name = "total_deep_sleep_time")
    private int totalDeepSleepTime;

    @ColumnInfo(name = "total_lightly_sleep_time")
    private int totalLightlySleepTime;

    @ColumnInfo(name = "total_rem_time")
    private int totalREMSleepTime;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME)
    private int totalSleepTime;

    @ColumnInfo(name = "total_wake_up_time")
    private int totalWakeTime;

    @ColumnInfo(name = DBTableConstants.DBSleepDataStatTable.WAKE_COUNT)
    private int wakeCount;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<SleepMainData> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/sleepdaystat/DBSleepMainData$Companion;", "", "<init>", "()V", "createTable", "", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepMainData$Companion, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String createTable() {
            String str = "create table if not exists DBSleepMainStat(ssoid TEXT not null,device_unique_id TEXT not null,date INTEGER not null,sleep_3_hours_befor INTEGER not null,sleep_in_timestamp INTEGER not null,sleep_out_timestamp INTEGER not null,sleep_in_minute INTEGER not null,sleep_out_minute INTEGER not null,total_sleep_time INTEGER not null,total_deep_sleep_time INTEGER not null,total_lightly_sleep_time INTEGER not null,total_rem_time INTEGER not null,total_wake_up_time INTEGER not null,wake_count INTEGER not null,sleep_unit_data TEXT,source INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "date))";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepMainData$Creator */
    public static final class Creator implements Parcelable.Creator<SleepMainData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SleepMainData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SleepMainData(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SleepMainData[] newArray(int i) {
            return new SleepMainData[i];
        }
    }

    public SleepMainData() {
        this(null, null, 0, 0L, 0L, 0L, 0L, 0L, 0, 0, 0, 0, 0, 0, null, 0, 65535, null);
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

    @Override // com.heytap.databaseengine.model.SportHealthData
    public int getDate() {
        return this.date;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public final long getSleep3HoursBeforeTime() {
        return this.sleep3HoursBeforeTime;
    }

    public final long getSleepInTime() {
        return this.sleepInTime;
    }

    public final long getSleepInTimeMinutesOffset() {
        return this.sleepInTimeMinutesOffset;
    }

    public final long getSleepOutTime() {
        return this.sleepOutTime;
    }

    public final long getSleepOutTimeMinutesOffset() {
        return this.sleepOutTimeMinutesOffset;
    }

    @Nullable
    public final String getSleepUnitDataList() {
        return this.sleepUnitDataList;
    }

    public final int getSource() {
        return this.source;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    public final int getTotalDeepSleepTime() {
        return this.totalDeepSleepTime;
    }

    public final int getTotalLightlySleepTime() {
        return this.totalLightlySleepTime;
    }

    public final int getTotalREMSleepTime() {
        return this.totalREMSleepTime;
    }

    public final int getTotalSleepTime() {
        return this.totalSleepTime;
    }

    public final int getTotalWakeTime() {
        return this.totalWakeTime;
    }

    public final int getWakeCount() {
        return this.wakeCount;
    }

    public final void setDate(int date) {
        this.date = date;
    }

    public final void setSleep3HoursBeforeTime(long j) {
        this.sleep3HoursBeforeTime = j;
    }

    public final void setSleepInTime(long j) {
        this.sleepInTime = j;
    }

    public final void setSleepInTimeMinutesOffset(long j) {
        this.sleepInTimeMinutesOffset = j;
    }

    public final void setSleepOutTime(long j) {
        this.sleepOutTime = j;
    }

    public final void setSleepOutTimeMinutesOffset(long j) {
        this.sleepOutTimeMinutesOffset = j;
    }

    public final void setSleepUnitDataList(@Nullable String str) {
        this.sleepUnitDataList = str;
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public final void setTotalDeepSleepTime(int i) {
        this.totalDeepSleepTime = i;
    }

    public final void setTotalLightlySleepTime(int i) {
        this.totalLightlySleepTime = i;
    }

    public final void setTotalREMSleepTime(int i) {
        this.totalREMSleepTime = i;
    }

    public final void setTotalSleepTime(int i) {
        this.totalSleepTime = i;
    }

    public final void setTotalWakeTime(int i) {
        this.totalWakeTime = i;
    }

    public final void setWakeCount(int i) {
        this.wakeCount = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "SleepMainData(ssoid=" + this.ssoid + ", deviceUniqueId=" + this.deviceUniqueId + ", date=" + this.date + ", sleep3HoursBeforeTime=" + this.sleep3HoursBeforeTime + ", sleepInTime=" + this.sleepInTime + ", sleepOutTime=" + this.sleepOutTime + ", sleepInTimeMinutesOffset=" + this.sleepInTimeMinutesOffset + ", sleepOutTimeMinutesOffset=" + this.sleepOutTimeMinutesOffset + ", totalSleepTime=" + this.totalSleepTime + ", totalDeepSleepTime=" + this.totalDeepSleepTime + ", totalLightlySleepTime=" + this.totalLightlySleepTime + ", totalREMSleepTime=" + this.totalREMSleepTime + ", totalWakeTime=" + this.totalWakeTime + ", wakeCount=" + this.wakeCount + ", sleepUnitDataList=" + this.sleepUnitDataList + ", source=" + this.source + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.deviceUniqueId);
        dest.writeInt(this.date);
        dest.writeLong(this.sleep3HoursBeforeTime);
        dest.writeLong(this.sleepInTime);
        dest.writeLong(this.sleepOutTime);
        dest.writeLong(this.sleepInTimeMinutesOffset);
        dest.writeLong(this.sleepOutTimeMinutesOffset);
        dest.writeInt(this.totalSleepTime);
        dest.writeInt(this.totalDeepSleepTime);
        dest.writeInt(this.totalLightlySleepTime);
        dest.writeInt(this.totalREMSleepTime);
        dest.writeInt(this.totalWakeTime);
        dest.writeInt(this.wakeCount);
        dest.writeString(this.sleepUnitDataList);
        dest.writeInt(this.source);
    }

    public /* synthetic */ SleepMainData(String str, String str2, int i, long j, long j2, long j3, long j4, long j5, int i2, int i3, int i4, int i5, int i6, int i7, String str3, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? "" : str, (i9 & 2) == 0 ? str2 : "", (i9 & 4) != 0 ? 0 : i, (i9 & 8) != 0 ? 0L : j, (i9 & 16) != 0 ? 0L : j2, (i9 & 32) != 0 ? 0L : j3, (i9 & 64) != 0 ? 0L : j4, (i9 & 128) == 0 ? j5 : 0L, (i9 & 256) != 0 ? 0 : i2, (i9 & 512) != 0 ? 0 : i3, (i9 & 1024) != 0 ? 0 : i4, (i9 & 2048) != 0 ? 0 : i5, (i9 & 4096) != 0 ? 0 : i6, (i9 & 8192) != 0 ? 0 : i7, (i9 & 16384) != 0 ? null : str3, (i9 & 32768) != 0 ? 1 : i8);
    }

    public SleepMainData(@NonNull @NotNull String ssoid, @NonNull @NotNull String deviceUniqueId, int i, long j, long j2, long j3, long j4, long j5, int i2, int i3, int i4, int i5, int i6, int i7, @Nullable String str, int i8) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
        this.ssoid = ssoid;
        this.deviceUniqueId = deviceUniqueId;
        this.date = i;
        this.sleep3HoursBeforeTime = j;
        this.sleepInTime = j2;
        this.sleepOutTime = j3;
        this.sleepInTimeMinutesOffset = j4;
        this.sleepOutTimeMinutesOffset = j5;
        this.totalSleepTime = i2;
        this.totalDeepSleepTime = i3;
        this.totalLightlySleepTime = i4;
        this.totalREMSleepTime = i5;
        this.totalWakeTime = i6;
        this.wakeCount = i7;
        this.sleepUnitDataList = str;
        this.source = i8;
    }
}
