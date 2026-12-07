package com.heytap.databaseengineservice.db.table.weight;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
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
import org.jetbrains.annotations.Nullable;

@Parcelize
@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b/\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0001UB\u0093\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015B\t\b\u0016¢\u0006\u0004\b\u0014\u0010\u0016J\b\u00107\u001a\u00020\u0004H\u0016J\u000e\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u0004J\b\u0010;\u001a\u00020\u0004H\u0016J\t\u0010<\u001a\u00020\u0004HÂ\u0003J\t\u0010=\u001a\u00020\u0004HÆ\u0003J\t\u0010>\u001a\u00020\u0007HÆ\u0003J\t\u0010?\u001a\u00020\tHÆ\u0003J\t\u0010@\u001a\u00020\tHÆ\u0003J\t\u0010A\u001a\u00020\u0007HÆ\u0003J\t\u0010B\u001a\u00020\u0007HÆ\u0003J\t\u0010C\u001a\u00020\tHÆ\u0003J\t\u0010D\u001a\u00020\tHÆ\u0003J\t\u0010E\u001a\u00020\u0007HÆ\u0003J\t\u0010F\u001a\u00020\tHÆ\u0003J\t\u0010G\u001a\u00020\u0007HÆ\u0003J\t\u0010H\u001a\u00020\tHÆ\u0003J\t\u0010I\u001a\u00020\u0007HÆ\u0003J\u0095\u0001\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u0007HÆ\u0001J\u0006\u0010K\u001a\u00020\tJ\u0013\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010OHÖ\u0003J\t\u0010P\u001a\u00020\tHÖ\u0001J\u0016\u0010Q\u001a\u0002092\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020\tR\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R\u001e\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001eR\u001e\u0010\f\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001c\"\u0004\b(\u0010\u001eR\u001e\u0010\r\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"R\u001e\u0010\u000e\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010 \"\u0004\b,\u0010\"R\u001e\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR\u001e\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010 \"\u0004\b0\u0010\"R\u001e\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001c\"\u0004\b2\u0010\u001eR\u001e\u0010\u0012\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010 \"\u0004\b4\u0010\"R\u001e\u0010\u0013\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001c\"\u0004\b6\u0010\u001e¨\u0006V"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/weight/DBWeightGoal;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "userTagId", "effectiveDate", "", "initialWeightG", "", "targetWeightG", "expectedAchieveDate", "createdAt", "goalDirection", "latestWeightG", "latestWeightTimestamp", "state", "actualEndDate", "syncStatus", "modifiedTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;JIIJJIIJIJIJ)V", "()V", "getUserTagId", "()Ljava/lang/String;", "setUserTagId", "(Ljava/lang/String;)V", "getEffectiveDate", "()J", "setEffectiveDate", "(J)V", "getInitialWeightG", "()I", "setInitialWeightG", "(I)V", "getTargetWeightG", "setTargetWeightG", "getExpectedAchieveDate", "setExpectedAchieveDate", "getCreatedAt", "setCreatedAt", "getGoalDirection", "setGoalDirection", "getLatestWeightG", "setLatestWeightG", "getLatestWeightTimestamp", "setLatestWeightTimestamp", "getState", "setState", "getActualEndDate", "setActualEndDate", "getSyncStatus", "setSyncStatus", "getModifiedTimestamp", "setModifiedTimestamp", "getSsoid", "setSsoid", "", "mSsoid", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Entity(primaryKeys = {"ssoid", "user_tag_id", DBWeightGoal.CREATED_AT}, tableName = DBWeightGoal.TABLE_NAME)
/* loaded from: classes8.dex */
public final /* data */ class DBWeightGoal extends SportHealthData implements Parcelable {

    @NotNull
    public static final String ACTUAL_END_DATE = "actual_end_date";

    @NotNull
    public static final String CREATED_AT = "created_at";

    @NotNull
    public static final String EFFECTIVE_DATE = "effective_date";

    @NotNull
    public static final String EXPECTED_ACHIEVE_DATE = "expected_achieve_date";

    @NotNull
    public static final String GOAL_DIRECTION = "goal_direction";

    @NotNull
    public static final String INITIAL_WEIGHT_G = "initial_weight_g";

    @NotNull
    public static final String LATEST_WEIGHT_G = "latest_weight_g";

    @NotNull
    public static final String LATEST_WEIGHT_TIMESTAMP = "latest_weight_timestamp";

    @NotNull
    public static final String MODIFIED_TIMESTAMP = "modified_timestamp";

    @NotNull
    public static final String SSOID = "ssoid";

    @NotNull
    public static final String STATE = "state";

    @NotNull
    public static final String SYNC_STATUS = "sync_status";

    @NotNull
    public static final String TABLE_NAME = "DBWeightGoal";

    @NotNull
    public static final String TARGET_WEIGHT_G = "target_weight_g";

    @NotNull
    public static final String USER_TAG_ID = "user_tag_id";

    @ColumnInfo(name = ACTUAL_END_DATE)
    private long actualEndDate;

    @ColumnInfo(name = CREATED_AT)
    private long createdAt;

    @ColumnInfo(name = EFFECTIVE_DATE)
    private long effectiveDate;

    @ColumnInfo(name = EXPECTED_ACHIEVE_DATE)
    private long expectedAchieveDate;

    @ColumnInfo(name = GOAL_DIRECTION)
    private int goalDirection;

    @ColumnInfo(name = INITIAL_WEIGHT_G)
    private int initialWeightG;

    @ColumnInfo(name = LATEST_WEIGHT_G)
    private int latestWeightG;

    @ColumnInfo(name = LATEST_WEIGHT_TIMESTAMP)
    private long latestWeightTimestamp;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = "ssoid")
    @NotNull
    private String ssoid;

    @ColumnInfo(name = "state")
    private int state;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = TARGET_WEIGHT_G)
    private int targetWeightG;

    @ColumnInfo(name = "user_tag_id")
    @NotNull
    private String userTagId;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DBWeightGoal> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/weight/DBWeightGoal$Companion;", "", "<init>", "()V", "TABLE_NAME", "", "SSOID", "USER_TAG_ID", "EFFECTIVE_DATE", "INITIAL_WEIGHT_G", "TARGET_WEIGHT_G", "EXPECTED_ACHIEVE_DATE", "CREATED_AT", "GOAL_DIRECTION", "LATEST_WEIGHT_G", "LATEST_WEIGHT_TIMESTAMP", "STATE", "ACTUAL_END_DATE", "SYNC_STATUS", "MODIFIED_TIMESTAMP", "createTable", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String createTable() {
            String str = "create table if not exists DBWeightGoal(ssoid TEXT not null,user_tag_id TEXT not null,effective_date INTEGER not null,initial_weight_g INTEGER not null,target_weight_g INTEGER not null,expected_achieve_date INTEGER not null,created_at INTEGER not null,goal_direction INTEGER not null,latest_weight_g INTEGER not null,latest_weight_timestamp INTEGER not null,state INTEGER not null,actual_end_date INTEGER not null,sync_status INTEGER not null,modified_timestamp INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "user_tag_id" + Consistents.CONTACT_DOS + DBWeightGoal.CREATED_AT + "))";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DBWeightGoal> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBWeightGoal createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DBWeightGoal(parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBWeightGoal[] newArray(int i) {
            return new DBWeightGoal[i];
        }
    }

    public /* synthetic */ DBWeightGoal(String str, String str2, long j, int i, int i2, long j2, long j3, int i3, int i4, long j4, int i5, long j5, int i6, long j6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) == 0 ? str2 : "", (i7 & 4) != 0 ? 0L : j, (i7 & 8) != 0 ? 0 : i, (i7 & 16) != 0 ? 0 : i2, (i7 & 32) != 0 ? 0L : j2, (i7 & 64) != 0 ? 0L : j3, (i7 & 128) != 0 ? 0 : i3, (i7 & 256) != 0 ? 0 : i4, (i7 & 512) != 0 ? 0L : j4, (i7 & 1024) != 0 ? 0 : i5, (i7 & 2048) != 0 ? 0L : j5, (i7 & 4096) != 0 ? 0 : i6, (i7 & 8192) != 0 ? 0L : j6);
    }

    /* renamed from: component1, reason: from getter */
    private final String getSsoid() {
        return this.ssoid;
    }

    public static /* synthetic */ DBWeightGoal copy$default(DBWeightGoal dBWeightGoal, String str, String str2, long j, int i, int i2, long j2, long j3, int i3, int i4, long j4, int i5, long j5, int i6, long j6, int i7, Object obj) {
        long j7;
        int i8;
        String str3 = (i7 & 1) != 0 ? dBWeightGoal.ssoid : str;
        String str4 = (i7 & 2) != 0 ? dBWeightGoal.userTagId : str2;
        long j8 = (i7 & 4) != 0 ? dBWeightGoal.effectiveDate : j;
        int i9 = (i7 & 8) != 0 ? dBWeightGoal.initialWeightG : i;
        int i10 = (i7 & 16) != 0 ? dBWeightGoal.targetWeightG : i2;
        long j9 = (i7 & 32) != 0 ? dBWeightGoal.expectedAchieveDate : j2;
        long j10 = (i7 & 64) != 0 ? dBWeightGoal.createdAt : j3;
        int i11 = (i7 & 128) != 0 ? dBWeightGoal.goalDirection : i3;
        int i12 = (i7 & 256) != 0 ? dBWeightGoal.latestWeightG : i4;
        long j11 = (i7 & 512) != 0 ? dBWeightGoal.latestWeightTimestamp : j4;
        String str5 = str3;
        int i13 = (i7 & 1024) != 0 ? dBWeightGoal.state : i5;
        String str6 = str4;
        long j12 = (i7 & 2048) != 0 ? dBWeightGoal.actualEndDate : j5;
        int i14 = (i7 & 4096) != 0 ? dBWeightGoal.syncStatus : i6;
        if ((i7 & 8192) != 0) {
            i8 = i14;
            j7 = dBWeightGoal.modifiedTimestamp;
        } else {
            j7 = j6;
            i8 = i14;
        }
        return dBWeightGoal.copy(str5, str6, j8, i9, i10, j9, j10, i11, i12, j11, i13, j12, i8, j7);
    }

    @JvmStatic
    @NotNull
    public static final String createTable() {
        return INSTANCE.createTable();
    }

    /* renamed from: component10, reason: from getter */
    public final long getLatestWeightTimestamp() {
        return this.latestWeightTimestamp;
    }

    /* renamed from: component11, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* renamed from: component12, reason: from getter */
    public final long getActualEndDate() {
        return this.actualEndDate;
    }

    /* renamed from: component13, reason: from getter */
    public final int getSyncStatus() {
        return this.syncStatus;
    }

    /* renamed from: component14, reason: from getter */
    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getUserTagId() {
        return this.userTagId;
    }

    /* renamed from: component3, reason: from getter */
    public final long getEffectiveDate() {
        return this.effectiveDate;
    }

    /* renamed from: component4, reason: from getter */
    public final int getInitialWeightG() {
        return this.initialWeightG;
    }

    /* renamed from: component5, reason: from getter */
    public final int getTargetWeightG() {
        return this.targetWeightG;
    }

    /* renamed from: component6, reason: from getter */
    public final long getExpectedAchieveDate() {
        return this.expectedAchieveDate;
    }

    /* renamed from: component7, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* renamed from: component8, reason: from getter */
    public final int getGoalDirection() {
        return this.goalDirection;
    }

    /* renamed from: component9, reason: from getter */
    public final int getLatestWeightG() {
        return this.latestWeightG;
    }

    @NotNull
    public final DBWeightGoal copy(@NotNull String ssoid, @NotNull String userTagId, long effectiveDate, int initialWeightG, int targetWeightG, long expectedAchieveDate, long createdAt, int goalDirection, int latestWeightG, long latestWeightTimestamp, int state, long actualEndDate, int syncStatus, long modifiedTimestamp) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(userTagId, "userTagId");
        return new DBWeightGoal(ssoid, userTagId, effectiveDate, initialWeightG, targetWeightG, expectedAchieveDate, createdAt, goalDirection, latestWeightG, latestWeightTimestamp, state, actualEndDate, syncStatus, modifiedTimestamp);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DBWeightGoal)) {
            return false;
        }
        DBWeightGoal dBWeightGoal = (DBWeightGoal) other;
        return Intrinsics.areEqual(this.ssoid, dBWeightGoal.ssoid) && Intrinsics.areEqual(this.userTagId, dBWeightGoal.userTagId) && this.effectiveDate == dBWeightGoal.effectiveDate && this.initialWeightG == dBWeightGoal.initialWeightG && this.targetWeightG == dBWeightGoal.targetWeightG && this.expectedAchieveDate == dBWeightGoal.expectedAchieveDate && this.createdAt == dBWeightGoal.createdAt && this.goalDirection == dBWeightGoal.goalDirection && this.latestWeightG == dBWeightGoal.latestWeightG && this.latestWeightTimestamp == dBWeightGoal.latestWeightTimestamp && this.state == dBWeightGoal.state && this.actualEndDate == dBWeightGoal.actualEndDate && this.syncStatus == dBWeightGoal.syncStatus && this.modifiedTimestamp == dBWeightGoal.modifiedTimestamp;
    }

    public final long getActualEndDate() {
        return this.actualEndDate;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getEffectiveDate() {
        return this.effectiveDate;
    }

    public final long getExpectedAchieveDate() {
        return this.expectedAchieveDate;
    }

    public final int getGoalDirection() {
        return this.goalDirection;
    }

    public final int getInitialWeightG() {
        return this.initialWeightG;
    }

    public final int getLatestWeightG() {
        return this.latestWeightG;
    }

    public final long getLatestWeightTimestamp() {
        return this.latestWeightTimestamp;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    public final int getState() {
        return this.state;
    }

    public final int getSyncStatus() {
        return this.syncStatus;
    }

    public final int getTargetWeightG() {
        return this.targetWeightG;
    }

    @NotNull
    public final String getUserTagId() {
        return this.userTagId;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.ssoid.hashCode() * 31) + this.userTagId.hashCode()) * 31) + Long.hashCode(this.effectiveDate)) * 31) + Integer.hashCode(this.initialWeightG)) * 31) + Integer.hashCode(this.targetWeightG)) * 31) + Long.hashCode(this.expectedAchieveDate)) * 31) + Long.hashCode(this.createdAt)) * 31) + Integer.hashCode(this.goalDirection)) * 31) + Integer.hashCode(this.latestWeightG)) * 31) + Long.hashCode(this.latestWeightTimestamp)) * 31) + Integer.hashCode(this.state)) * 31) + Long.hashCode(this.actualEndDate)) * 31) + Integer.hashCode(this.syncStatus)) * 31) + Long.hashCode(this.modifiedTimestamp);
    }

    public final void setActualEndDate(long j) {
        this.actualEndDate = j;
    }

    public final void setCreatedAt(long j) {
        this.createdAt = j;
    }

    public final void setEffectiveDate(long j) {
        this.effectiveDate = j;
    }

    public final void setExpectedAchieveDate(long j) {
        this.expectedAchieveDate = j;
    }

    public final void setGoalDirection(int i) {
        this.goalDirection = i;
    }

    public final void setInitialWeightG(int i) {
        this.initialWeightG = i;
    }

    public final void setLatestWeightG(int i) {
        this.latestWeightG = i;
    }

    public final void setLatestWeightTimestamp(long j) {
        this.latestWeightTimestamp = j;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setSsoid(@NotNull String mSsoid) {
        Intrinsics.checkNotNullParameter(mSsoid, "mSsoid");
        this.ssoid = mSsoid;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public final void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public final void setTargetWeightG(int i) {
        this.targetWeightG = i;
    }

    public final void setUserTagId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userTagId = str;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "DBWeightGoal(ssoid='" + this.ssoid + "', userTagId='" + this.userTagId + "', effectiveDate=" + this.effectiveDate + ", initialWeightG=" + this.initialWeightG + ", targetWeightG=" + this.targetWeightG + ", expectedAchieveDate=" + this.expectedAchieveDate + ", createdAt=" + this.createdAt + ", goalDirection=" + this.goalDirection + ", latestWeightG=" + this.latestWeightG + ", latestWeightTimestamp=" + this.latestWeightTimestamp + ", state=" + this.state + ", actualEndDate=" + this.actualEndDate + ", syncStatus=" + this.syncStatus + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.userTagId);
        dest.writeLong(this.effectiveDate);
        dest.writeInt(this.initialWeightG);
        dest.writeInt(this.targetWeightG);
        dest.writeLong(this.expectedAchieveDate);
        dest.writeLong(this.createdAt);
        dest.writeInt(this.goalDirection);
        dest.writeInt(this.latestWeightG);
        dest.writeLong(this.latestWeightTimestamp);
        dest.writeInt(this.state);
        dest.writeLong(this.actualEndDate);
        dest.writeInt(this.syncStatus);
        dest.writeLong(this.modifiedTimestamp);
    }

    public DBWeightGoal(@NotNull String ssoid, @NotNull String userTagId, long j, int i, int i2, long j2, long j3, int i3, int i4, long j4, int i5, long j5, int i6, long j6) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(userTagId, "userTagId");
        this.ssoid = ssoid;
        this.userTagId = userTagId;
        this.effectiveDate = j;
        this.initialWeightG = i;
        this.targetWeightG = i2;
        this.expectedAchieveDate = j2;
        this.createdAt = j3;
        this.goalDirection = i3;
        this.latestWeightG = i4;
        this.latestWeightTimestamp = j4;
        this.state = i5;
        this.actualEndDate = j5;
        this.syncStatus = i6;
        this.modifiedTimestamp = j6;
    }

    public DBWeightGoal() {
        this("", "", 0L, 0, 0, 0L, 0L, 0, 0, 0L, 0, 0L, 0, 0L);
    }
}
