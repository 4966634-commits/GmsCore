package com.heytap.databaseengine.model.weight;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.heytap.databaseengine.model.SportHealthData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b+\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0089\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u00103\u001a\u00020\u0004H\u0016J\u000e\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0004J\b\u00107\u001a\u00020\u0004H\u0016J\u0006\u00108\u001a\u00020\tJ\u0016\u00109\u001a\u0002052\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u001a\u0010\u000b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR\u001a\u0010\r\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010 R\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010 R\u001a\u0010\u000f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001e\"\u0004\b,\u0010 R\u001a\u0010\u0010\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001cR\u001a\u0010\u0011\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001e\"\u0004\b0\u0010 R\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010\u001c¨\u0006="}, d2 = {"Lcom/heytap/databaseengine/model/weight/WeightGoal;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "userTagId", "effectiveDate", "", "initialWeightG", "", "targetWeightG", "expectedAchieveDate", "createdAt", "display", "goalDirection", "latestWeightG", "latestWeightTimestamp", "state", "actualEndDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;JIIJJIIIJIJ)V", "getUserTagId", "()Ljava/lang/String;", "setUserTagId", "(Ljava/lang/String;)V", "getEffectiveDate", "()J", "setEffectiveDate", "(J)V", "getInitialWeightG", "()I", "setInitialWeightG", "(I)V", "getTargetWeightG", "setTargetWeightG", "getExpectedAchieveDate", "setExpectedAchieveDate", "getCreatedAt", "setCreatedAt", "getDisplay", "setDisplay", "getGoalDirection", "setGoalDirection", "getLatestWeightG", "setLatestWeightG", "getLatestWeightTimestamp", "setLatestWeightTimestamp", "getState", "setState", "getActualEndDate", "setActualEndDate", "getSsoid", "setSsoid", "", "mSsoid", "toString", "describeContents", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class WeightGoal extends SportHealthData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<WeightGoal> CREATOR = new Creator();
    private long actualEndDate;
    private long createdAt;
    private int display;
    private long effectiveDate;
    private long expectedAchieveDate;
    private int goalDirection;
    private int initialWeightG;
    private int latestWeightG;
    private long latestWeightTimestamp;

    @NotNull
    private String ssoid;
    private int state;
    private int targetWeightG;

    @NotNull
    private String userTagId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<WeightGoal> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WeightGoal createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new WeightGoal(parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WeightGoal[] newArray(int i) {
            return new WeightGoal[i];
        }
    }

    public WeightGoal() {
        this(null, null, 0L, 0, 0, 0L, 0L, 0, 0, 0, 0L, 0, 0L, 8191, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final long getActualEndDate() {
        return this.actualEndDate;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final int getDisplay() {
        return this.display;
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

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    public final int getState() {
        return this.state;
    }

    public final int getTargetWeightG() {
        return this.targetWeightG;
    }

    @NotNull
    public final String getUserTagId() {
        return this.userTagId;
    }

    public final void setActualEndDate(long j) {
        this.actualEndDate = j;
    }

    public final void setCreatedAt(long j) {
        this.createdAt = j;
    }

    public final void setDisplay(int i) {
        this.display = i;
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

    public final void setSsoid(@NotNull String mSsoid) {
        Intrinsics.checkNotNullParameter(mSsoid, "mSsoid");
        this.ssoid = mSsoid;
    }

    public final void setState(int i) {
        this.state = i;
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
        return "WeightGoal(ssoid='" + this.ssoid + "', userTagId='" + this.userTagId + "', effectiveDate=" + this.effectiveDate + ", initialWeightG=" + this.initialWeightG + ", targetWeightG=" + this.targetWeightG + ", expectedAchieveDate=" + this.expectedAchieveDate + ", createdAt=" + this.createdAt + ", display=" + this.display + ", goalDirection=" + this.goalDirection + ", latestWeightG=" + this.latestWeightG + ", latestWeightTimestamp=" + this.latestWeightTimestamp + ", state=" + this.state + ", actualEndDate=" + this.actualEndDate + ")";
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
        dest.writeInt(this.display);
        dest.writeInt(this.goalDirection);
        dest.writeInt(this.latestWeightG);
        dest.writeLong(this.latestWeightTimestamp);
        dest.writeInt(this.state);
        dest.writeLong(this.actualEndDate);
    }

    public /* synthetic */ WeightGoal(String str, String str2, long j, int i, int i2, long j2, long j3, int i3, int i4, int i5, long j4, int i6, long j5, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) == 0 ? str2 : "", (i7 & 4) != 0 ? 0L : j, (i7 & 8) != 0 ? 0 : i, (i7 & 16) != 0 ? 0 : i2, (i7 & 32) != 0 ? 0L : j2, (i7 & 64) != 0 ? 0L : j3, (i7 & 128) != 0 ? 0 : i3, (i7 & 256) != 0 ? 0 : i4, (i7 & 512) != 0 ? 0 : i5, (i7 & 1024) != 0 ? 0L : j4, (i7 & 2048) == 0 ? i6 : 0, (i7 & 4096) != 0 ? 0L : j5);
    }

    public WeightGoal(@NotNull String ssoid, @NotNull String userTagId, long j, int i, int i2, long j2, long j3, int i3, int i4, int i5, long j4, int i6, long j5) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(userTagId, "userTagId");
        this.ssoid = ssoid;
        this.userTagId = userTagId;
        this.effectiveDate = j;
        this.initialWeightG = i;
        this.targetWeightG = i2;
        this.expectedAchieveDate = j2;
        this.createdAt = j3;
        this.display = i3;
        this.goalDirection = i4;
        this.latestWeightG = i5;
        this.latestWeightTimestamp = j4;
        this.state = i6;
        this.actualEndDate = j5;
    }
}
