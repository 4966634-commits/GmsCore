package com.heytap.databaseengineservice.db.table.exerciseload;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.camera.video.AudioStats;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 32\u00020\u00012\u00020\u0002:\u00013Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011B\t\b\u0016¢\u0006\u0004\b\u0010\u0010\u0012J\b\u0010'\u001a\u00020\u0004H\u0016J\u000e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0004J\b\u0010+\u001a\u00020\u0006H\u0016J\u000e\u0010,\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u0006J\b\u0010-\u001a\u00020\u0004H\u0016J\u0006\u0010.\u001a\u00020\u0006J\u0016\u0010/\u001a\u00020)2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0006R\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001e\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\u001e\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001e\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00064"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseLoad;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "date", "", "totalExerciseLoad", "acuteFatigueLoad", "", "chronicTrainingLoad", "reasonableRangeLow", "reasonableRangeHigh", "syncStatus", "modifiedTimestamp", "", "<init>", "(Ljava/lang/String;IIDDDDIJ)V", "()V", "getTotalExerciseLoad", "()I", "setTotalExerciseLoad", "(I)V", "getAcuteFatigueLoad", "()D", "setAcuteFatigueLoad", "(D)V", "getChronicTrainingLoad", "setChronicTrainingLoad", "getReasonableRangeLow", "setReasonableRangeLow", "getReasonableRangeHigh", "setReasonableRangeHigh", "getSyncStatus", "setSyncStatus", "getModifiedTimestamp", "()J", "setModifiedTimestamp", "(J)V", "getSsoid", "setSsoid", "", "mSsoid", "getDate", "setDate", "toString", "describeContents", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Entity(primaryKeys = {"ssoid", "date"}, tableName = DBExerciseLoad.TABLE_NAME)
/* loaded from: classes8.dex */
public final class DBExerciseLoad extends SportHealthData implements Parcelable {

    @NotNull
    public static final String ACUTE_FATIGUE_LOAD = "acute_fatigue_load";

    @NotNull
    public static final String CHRONIC_TRAINING_LOAD = "chronic_training_load";

    @NotNull
    public static final String DATE = "date";

    @NotNull
    public static final String MODIFIED_TIMESTAMP = "modified_timestamp";

    @NotNull
    public static final String REASONABLE_RANGE_HIGH = "reasonable_range_high";

    @NotNull
    public static final String REASONABLE_RANGE_LOW = "reasonable_range_low";

    @NotNull
    public static final String SSOID = "ssoid";

    @NotNull
    public static final String SYNC_STATUS = "sync_status";

    @NotNull
    public static final String TABLE_NAME = "DBExerciseLoad";

    @NotNull
    public static final String TOTAL_EXERCISE_LOAD = "total_exercise_load";

    @ColumnInfo(name = ACUTE_FATIGUE_LOAD)
    private double acuteFatigueLoad;

    @ColumnInfo(name = CHRONIC_TRAINING_LOAD)
    private double chronicTrainingLoad;

    @ColumnInfo(name = "date")
    private int date;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = "reasonable_range_high")
    private double reasonableRangeHigh;

    @ColumnInfo(name = "reasonable_range_low")
    private double reasonableRangeLow;

    @ColumnInfo(name = "ssoid")
    @NotNull
    private String ssoid;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = TOTAL_EXERCISE_LOAD)
    private int totalExerciseLoad;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DBExerciseLoad> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseLoad$Companion;", "", "<init>", "()V", "TABLE_NAME", "", "SSOID", "DATE", "TOTAL_EXERCISE_LOAD", "ACUTE_FATIGUE_LOAD", "CHRONIC_TRAINING_LOAD", "REASONABLE_RANGE_LOW", "REASONABLE_RANGE_HIGH", "SYNC_STATUS", "MODIFIED_TIMESTAMP", "createTable", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String createTable() {
            String str = "create table if not exists DBExerciseLoad(ssoid TEXT not null,date INTEGER not null,total_exercise_load INTEGER not null,acute_fatigue_load REAL not null,chronic_training_load REAL not null,reasonable_range_low REAL not null,reasonable_range_high REAL not null,sync_status INTEGER not null,modified_timestamp INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "date))";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DBExerciseLoad> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBExerciseLoad createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DBExerciseLoad(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readInt(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBExerciseLoad[] newArray(int i) {
            return new DBExerciseLoad[i];
        }
    }

    public /* synthetic */ DBExerciseLoad(String str, int i, int i2, double d, double d2, double d3, double d4, int i3, long j, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0.0d : d, (i4 & 16) != 0 ? 0.0d : d2, (i4 & 32) != 0 ? 0.0d : d3, (i4 & 64) == 0 ? d4 : AudioStats.AUDIO_AMPLITUDE_NONE, (i4 & 128) == 0 ? i3 : 0, (i4 & 256) != 0 ? 0L : j);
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

    public final double getAcuteFatigueLoad() {
        return this.acuteFatigueLoad;
    }

    public final double getChronicTrainingLoad() {
        return this.chronicTrainingLoad;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public int getDate() {
        return this.date;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final double getReasonableRangeHigh() {
        return this.reasonableRangeHigh;
    }

    public final double getReasonableRangeLow() {
        return this.reasonableRangeLow;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    public final int getSyncStatus() {
        return this.syncStatus;
    }

    public final int getTotalExerciseLoad() {
        return this.totalExerciseLoad;
    }

    public final void setAcuteFatigueLoad(double d) {
        this.acuteFatigueLoad = d;
    }

    public final void setChronicTrainingLoad(double d) {
        this.chronicTrainingLoad = d;
    }

    public final void setDate(int date) {
        this.date = date;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setReasonableRangeHigh(double d) {
        this.reasonableRangeHigh = d;
    }

    public final void setReasonableRangeLow(double d) {
        this.reasonableRangeLow = d;
    }

    public final void setSsoid(@NotNull String mSsoid) {
        Intrinsics.checkNotNullParameter(mSsoid, "mSsoid");
        this.ssoid = mSsoid;
    }

    public final void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public final void setTotalExerciseLoad(int i) {
        this.totalExerciseLoad = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "DBExerciseLoad(ssoid='" + this.ssoid + "', date=" + this.date + ", totalExerciseLoad=" + this.totalExerciseLoad + ", acuteFatigueLoad=" + this.acuteFatigueLoad + ", chronicTrainingLoad=" + this.chronicTrainingLoad + ", reasonableRangeLow=" + this.reasonableRangeLow + ", reasonableRangeHigh=" + this.reasonableRangeHigh + ", syncStatus=" + this.syncStatus + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeInt(this.date);
        dest.writeInt(this.totalExerciseLoad);
        dest.writeDouble(this.acuteFatigueLoad);
        dest.writeDouble(this.chronicTrainingLoad);
        dest.writeDouble(this.reasonableRangeLow);
        dest.writeDouble(this.reasonableRangeHigh);
        dest.writeInt(this.syncStatus);
        dest.writeLong(this.modifiedTimestamp);
    }

    public DBExerciseLoad(@NotNull String ssoid, int i, int i2, double d, double d2, double d3, double d4, int i3, long j) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        this.ssoid = ssoid;
        this.date = i;
        this.totalExerciseLoad = i2;
        this.acuteFatigueLoad = d;
        this.chronicTrainingLoad = d2;
        this.reasonableRangeLow = d3;
        this.reasonableRangeHigh = d4;
        this.syncStatus = i3;
        this.modifiedTimestamp = j;
    }

    public DBExerciseLoad() {
        this("", 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 0, 0L);
    }
}
