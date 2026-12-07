package com.heytap.databaseengineservice.db.table.gymstrengthtraining;

import android.database.SQLException;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.camera.video.AudioStats;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.sqlite.db.SupportSQLiteDatabase;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b6\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 P2\u00020\u00012\u00020\u0002:\u0001PB±\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019B\t\b\u0016¢\u0006\u0004\b\u0018\u0010\u001aJ\b\u0010C\u001a\u00020\u0004H\u0016J\b\u0010D\u001a\u00020\u0004H\u0016J\b\u0010E\u001a\u00020\u0007H\u0016J\b\u0010F\u001a\u00020\u0007H\u0016J\u000e\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u0004J\b\u0010J\u001a\u00020\u0004H\u0016J\u0006\u0010K\u001a\u00020\tJ\u0016\u0010L\u001a\u00020H2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\tR\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\u001e\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R\u001e\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R\u001e\u0010\r\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010$\"\u0004\b.\u0010&R\u001e\u0010\u000e\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010$\"\u0004\b0\u0010&R\u001e\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010$\"\u0004\b2\u0010&R\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u0010\u0012\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010$\"\u0004\b8\u0010&R\u001e\u0010\u0013\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010$\"\u0004\b:\u0010&R\u001e\u0010\u0014\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010$\"\u0004\b<\u0010&R\u001e\u0010\u0015\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010$\"\u0004\b>\u0010&R\u001e\u0010\u0016\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010$\"\u0004\b@\u0010&R\u001e\u0010\u0017\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010 \"\u0004\bB\u0010\"¨\u0006Q"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/gymstrengthtraining/DBStrengthTrainingAction;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "dataClient", "workoutStartTime", "", "workoutType", "", "actionIndex", "actionId", "setIndex", "valueUnitType", "value", "weightType", "weightValue", "", "duration", "restDuration", "display", "breakthroughType", "syncStatus", "modifiedTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;JIIIIIIIDIIIIIJ)V", "()V", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "getWorkoutStartTime", "()J", "setWorkoutStartTime", "(J)V", "getWorkoutType", "()I", "setWorkoutType", "(I)V", "getActionIndex", "setActionIndex", "getActionId", "setActionId", "getSetIndex", "setSetIndex", "getValueUnitType", "setValueUnitType", "getValue", "setValue", "getWeightType", "setWeightType", "getWeightValue", "()D", "setWeightValue", "(D)V", "getDuration", "setDuration", "getRestDuration", "setRestDuration", "getDisplay", "setDisplay", "getBreakthroughType", "setBreakthroughType", "getSyncStatus", "setSyncStatus", "getModifiedTimestamp", "setModifiedTimestamp", "getSsoid", "getDeviceUniqueId", "getStartTimestamp", "getEndTimestamp", "setSsoid", "", "mSsoid", "toString", "describeContents", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Entity(primaryKeys = {"ssoid", "data_client", DBStrengthTrainingAction.WORKOUT_START_TIME, DBStrengthTrainingAction.WORKOUT_TYPE, DBStrengthTrainingAction.ACTION_INDEX, DBStrengthTrainingAction.ACTION_ID, DBStrengthTrainingAction.SET_INDEX}, tableName = DBStrengthTrainingAction.TABLE_NAME)
/* loaded from: classes8.dex */
public final class DBStrengthTrainingAction extends SportHealthData implements Parcelable {

    @NotNull
    public static final String ACTION_ID = "action_id";

    @NotNull
    public static final String ACTION_INDEX = "action_index";

    @NotNull
    public static final String BREAKTHROUGH_TYPE = "breakthrough_type";

    @NotNull
    public static final String DATA_CLIENT = "data_client";

    @NotNull
    public static final String DISPLAY = "display";

    @NotNull
    public static final String DURATION = "duration";

    @NotNull
    public static final String MODIFIED_TIMESTAMP = "modified_timestamp";

    @NotNull
    public static final String REST_DURATION = "rest_duration";

    @NotNull
    public static final String SET_INDEX = "set_index";

    @NotNull
    public static final String SSOID = "ssoid";

    @NotNull
    public static final String SYNC_STATUS = "sync_status";

    @NotNull
    public static final String TABLE_NAME = "DBStrengthTrainingAction";

    @NotNull
    public static final String VALUE = "value";

    @NotNull
    public static final String VALUE_UNIT_TYPE = "value_unit_type";

    @NotNull
    public static final String WEIGHT_TYPE = "weight_type";

    @NotNull
    public static final String WEIGHT_VALUE = "weight_value";

    @NotNull
    public static final String WORKOUT_START_TIME = "workout_start_time";

    @NotNull
    public static final String WORKOUT_TYPE = "workout_type";

    @ColumnInfo(name = ACTION_ID)
    private int actionId;

    @ColumnInfo(name = ACTION_INDEX)
    private int actionIndex;

    @ColumnInfo(name = BREAKTHROUGH_TYPE)
    private int breakthroughType;

    @ColumnInfo(name = "data_client")
    @NotNull
    private String dataClient;

    @ColumnInfo(name = "display")
    private int display;

    @ColumnInfo(name = "duration")
    private int duration;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = REST_DURATION)
    private int restDuration;

    @ColumnInfo(name = SET_INDEX)
    private int setIndex;

    @ColumnInfo(name = "ssoid")
    @NotNull
    private String ssoid;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = "value")
    private int value;

    @ColumnInfo(name = VALUE_UNIT_TYPE)
    private int valueUnitType;

    @ColumnInfo(name = WEIGHT_TYPE)
    private int weightType;

    @ColumnInfo(name = WEIGHT_VALUE)
    private double weightValue;

    @ColumnInfo(name = WORKOUT_START_TIME)
    private long workoutStartTime;

    @ColumnInfo(name = WORKOUT_TYPE)
    private int workoutType;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DBStrengthTrainingAction> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u0005H\u0007J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/gymstrengthtraining/DBStrengthTrainingAction$Companion;", "", "<init>", "()V", "TABLE_NAME", "", "SSOID", "DATA_CLIENT", "WORKOUT_START_TIME", "WORKOUT_TYPE", "ACTION_INDEX", "ACTION_ID", "SET_INDEX", "VALUE_UNIT_TYPE", "VALUE", "WEIGHT_TYPE", "WEIGHT_VALUE", "DURATION", "REST_DURATION", "DISPLAY", "BREAKTHROUGH_TYPE", "SYNC_STATUS", "MODIFIED_TIMESTAMP", "createTable", "changePrimaryKey", "", "db", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void changePrimaryKey(@NotNull SupportSQLiteDatabase db) throws SQLException {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("CREATE TABLE IF NOT EXISTS DBStrengthTrainingAction_copy(ssoid TEXT NOT NULL,data_client TEXT NOT NULL,workout_start_time INTEGER NOT NULL,workout_type INTEGER NOT NULL,action_index INTEGER NOT NULL,action_id INTEGER NOT NULL,set_index INTEGER NOT NULL,value_unit_type INTEGER NOT NULL,value INTEGER NOT NULL,weight_type INTEGER NOT NULL,weight_value REAL NOT NULL,duration INTEGER NOT NULL,rest_duration INTEGER NOT NULL,display INTEGER NOT NULL,breakthrough_type INTEGER NOT NULL,sync_status INTEGER NOT NULL,modified_timestamp INTEGER NOT NULL,PRIMARY KEY(ssoid,data_client,workout_start_time,workout_type,action_index,action_id,set_index))");
            db.execSQL("INSERT OR IGNORE INTO DBStrengthTrainingAction_copy(ssoid,data_client,workout_start_time,workout_type,action_index,action_id,set_index,value_unit_type,value,weight_type,weight_value,duration,rest_duration,display,breakthrough_type,sync_status,modified_timestamp) SELECT ssoid,'' AS data_client,workout_start_time,workout_type,action_index,action_id,set_index,value_unit_type,value,weight_type,weight_value,duration,rest_duration,display,breakthrough_type,sync_status,modified_timestamp FROM DBStrengthTrainingAction ORDER BY modified_timestamp DESC");
            db.execSQL("DROP TABLE DBStrengthTrainingAction");
            db.execSQL("ALTER TABLE DBStrengthTrainingAction_copy RENAME TO DBStrengthTrainingAction");
        }

        @JvmStatic
        @NotNull
        public final String createTable() {
            String str = "create table if not exists DBStrengthTrainingAction(ssoid TEXT not null,data_client TEXT not null,workout_start_time INTEGER not null,workout_type INTEGER not null,action_index INTEGER not null,action_id INTEGER not null,set_index INTEGER not null,value_unit_type INTEGER not null,value INTEGER not null,weight_type INTEGER not null,weight_value REAL not null,duration INTEGER not null,rest_duration INTEGER not null,display INTEGER not null,breakthrough_type INTEGER not null,sync_status INTEGER not null,modified_timestamp INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "data_client" + Consistents.CONTACT_DOS + DBStrengthTrainingAction.WORKOUT_START_TIME + Consistents.CONTACT_DOS + DBStrengthTrainingAction.WORKOUT_TYPE + Consistents.CONTACT_DOS + DBStrengthTrainingAction.ACTION_INDEX + Consistents.CONTACT_DOS + DBStrengthTrainingAction.ACTION_ID + Consistents.CONTACT_DOS + DBStrengthTrainingAction.SET_INDEX + "))";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DBStrengthTrainingAction> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBStrengthTrainingAction createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DBStrengthTrainingAction(parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readDouble(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBStrengthTrainingAction[] newArray(int i) {
            return new DBStrengthTrainingAction[i];
        }
    }

    public /* synthetic */ DBStrengthTrainingAction(String str, String str2, long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, double d, int i8, int i9, int i10, int i11, int i12, long j2, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? "" : str, (i13 & 2) == 0 ? str2 : "", (i13 & 4) != 0 ? 0L : j, (i13 & 8) != 0 ? 0 : i, (i13 & 16) != 0 ? 0 : i2, (i13 & 32) != 0 ? 0 : i3, (i13 & 64) != 0 ? 0 : i4, (i13 & 128) != 0 ? 0 : i5, (i13 & 256) != 0 ? 0 : i6, (i13 & 512) != 0 ? 0 : i7, (i13 & 1024) != 0 ? AudioStats.AUDIO_AMPLITUDE_NONE : d, (i13 & 2048) != 0 ? 0 : i8, (i13 & 4096) != 0 ? 0 : i9, (i13 & 8192) != 0 ? 1 : i10, (i13 & 16384) != 0 ? 0 : i11, (i13 & 32768) != 0 ? 0 : i12, (i13 & 65536) != 0 ? 0L : j2);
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

    public final int getActionId() {
        return this.actionId;
    }

    public final int getActionIndex() {
        return this.actionIndex;
    }

    public final int getBreakthroughType() {
        return this.breakthroughType;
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

    public final int getDuration() {
        return this.duration;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    /* renamed from: getEndTimestamp, reason: from getter */
    public long getWorkoutStartTime() {
        return this.workoutStartTime;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final int getRestDuration() {
        return this.restDuration;
    }

    public final int getSetIndex() {
        return this.setIndex;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public long getStartTimestamp() {
        return this.workoutStartTime;
    }

    public final int getSyncStatus() {
        return this.syncStatus;
    }

    public final int getValue() {
        return this.value;
    }

    public final int getValueUnitType() {
        return this.valueUnitType;
    }

    public final int getWeightType() {
        return this.weightType;
    }

    public final double getWeightValue() {
        return this.weightValue;
    }

    public final long getWorkoutStartTime() {
        return this.workoutStartTime;
    }

    public final int getWorkoutType() {
        return this.workoutType;
    }

    public final void setActionId(int i) {
        this.actionId = i;
    }

    public final void setActionIndex(int i) {
        this.actionIndex = i;
    }

    public final void setBreakthroughType(int i) {
        this.breakthroughType = i;
    }

    public final void setDataClient(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dataClient = str;
    }

    public final void setDisplay(int i) {
        this.display = i;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setRestDuration(int i) {
        this.restDuration = i;
    }

    public final void setSetIndex(int i) {
        this.setIndex = i;
    }

    public final void setSsoid(@NotNull String mSsoid) {
        Intrinsics.checkNotNullParameter(mSsoid, "mSsoid");
        this.ssoid = mSsoid;
    }

    public final void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public final void setValueUnitType(int i) {
        this.valueUnitType = i;
    }

    public final void setWeightType(int i) {
        this.weightType = i;
    }

    public final void setWeightValue(double d) {
        this.weightValue = d;
    }

    public final void setWorkoutStartTime(long j) {
        this.workoutStartTime = j;
    }

    public final void setWorkoutType(int i) {
        this.workoutType = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "DBStrengthTrainingAction(ssoid='" + this.ssoid + "', dataClient='" + this.dataClient + "', workoutStartTime=" + this.workoutStartTime + ", workoutType=" + this.workoutType + ", actionIndex=" + this.actionIndex + ", actionId=" + this.actionId + ", setIndex=" + this.setIndex + ", valueUnitType=" + this.valueUnitType + ", value=" + this.value + ", weightType=" + this.weightType + ", weightValue=" + this.weightValue + ", duration=" + this.duration + ", restDuration=" + this.restDuration + ", display=" + this.display + ", breakthroughType=" + this.breakthroughType + ", syncStatus=" + this.syncStatus + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.dataClient);
        dest.writeLong(this.workoutStartTime);
        dest.writeInt(this.workoutType);
        dest.writeInt(this.actionIndex);
        dest.writeInt(this.actionId);
        dest.writeInt(this.setIndex);
        dest.writeInt(this.valueUnitType);
        dest.writeInt(this.value);
        dest.writeInt(this.weightType);
        dest.writeDouble(this.weightValue);
        dest.writeInt(this.duration);
        dest.writeInt(this.restDuration);
        dest.writeInt(this.display);
        dest.writeInt(this.breakthroughType);
        dest.writeInt(this.syncStatus);
        dest.writeLong(this.modifiedTimestamp);
    }

    public DBStrengthTrainingAction(@NotNull String ssoid, @NotNull String dataClient, long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, double d, int i8, int i9, int i10, int i11, int i12, long j2) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        this.ssoid = ssoid;
        this.dataClient = dataClient;
        this.workoutStartTime = j;
        this.workoutType = i;
        this.actionIndex = i2;
        this.actionId = i3;
        this.setIndex = i4;
        this.valueUnitType = i5;
        this.value = i6;
        this.weightType = i7;
        this.weightValue = d;
        this.duration = i8;
        this.restDuration = i9;
        this.display = i10;
        this.breakthroughType = i11;
        this.syncStatus = i12;
        this.modifiedTimestamp = j2;
    }

    public DBStrengthTrainingAction() {
        this("", "", 0L, 0, 0, 0, 0, 0, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, 0, 0, 1, 0, 0, 0L);
    }
}
