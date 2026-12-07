package com.heytap.databaseengine.model.gymstrengthtraining;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.camera.video.AudioStats;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.databaseengine.model.SportHealthData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Keep
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b/\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u009d\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010<\u001a\u00020\u0004H\u0016J\b\u0010=\u001a\u00020\u0004H\u0016J\b\u0010>\u001a\u00020\u0007H\u0016J\b\u0010?\u001a\u00020\u0007H\u0016J\u000e\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u0004J\t\u0010C\u001a\u00020\u0004HÂ\u0003J\t\u0010D\u001a\u00020\u0004HÆ\u0003J\t\u0010E\u001a\u00020\u0007HÆ\u0003J\t\u0010F\u001a\u00020\tHÆ\u0003J\t\u0010G\u001a\u00020\tHÆ\u0003J\t\u0010H\u001a\u00020\tHÆ\u0003J\t\u0010I\u001a\u00020\tHÆ\u0003J\t\u0010J\u001a\u00020\tHÆ\u0003J\t\u0010K\u001a\u00020\tHÆ\u0003J\t\u0010L\u001a\u00020\tHÆ\u0003J\t\u0010M\u001a\u00020\u0011HÆ\u0003J\t\u0010N\u001a\u00020\tHÆ\u0003J\t\u0010O\u001a\u00020\tHÆ\u0003J\t\u0010P\u001a\u00020\tHÆ\u0003J\t\u0010Q\u001a\u00020\tHÆ\u0003J\u009f\u0001\u0010R\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\tHÆ\u0001J\u0006\u0010S\u001a\u00020\tJ\u0013\u0010T\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010WHÖ\u0003J\t\u0010X\u001a\u00020\tHÖ\u0001J\t\u0010Y\u001a\u00020\u0004HÖ\u0001J\u0016\u0010Z\u001a\u00020A2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R\u001a\u0010\f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\u001a\u0010\r\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010!\"\u0004\b-\u0010#R\u001a\u0010\u000f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010!\"\u0004\b/\u0010#R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u0010\u0012\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010!\"\u0004\b5\u0010#R\u001a\u0010\u0013\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010!\"\u0004\b7\u0010#R\u001a\u0010\u0014\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010!\"\u0004\b9\u0010#R\u001a\u0010\u0015\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010!\"\u0004\b;\u0010#¨\u0006^"}, d2 = {"Lcom/heytap/databaseengine/model/gymstrengthtraining/StrengthTrainingAction;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "dataClient", "workoutStartTime", "", "workoutType", "", "actionIndex", "actionId", "setIndex", "valueUnitType", "value", "weightType", "weightValue", "", "duration", "restDuration", "display", "breakthroughType", "<init>", "(Ljava/lang/String;Ljava/lang/String;JIIIIIIIDIIII)V", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "getWorkoutStartTime", "()J", "setWorkoutStartTime", "(J)V", "getWorkoutType", "()I", "setWorkoutType", "(I)V", "getActionIndex", "setActionIndex", "getActionId", "setActionId", "getSetIndex", "setSetIndex", "getValueUnitType", "setValueUnitType", "getValue", "setValue", "getWeightType", "setWeightType", "getWeightValue", "()D", "setWeightValue", "(D)V", "getDuration", "setDuration", "getRestDuration", "setRestDuration", "getDisplay", "setDisplay", "getBreakthroughType", "setBreakthroughType", "getSsoid", "getDeviceUniqueId", "getStartTimestamp", "getEndTimestamp", "setSsoid", "", "mSsoid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class StrengthTrainingAction extends SportHealthData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<StrengthTrainingAction> CREATOR = new Creator();
    private int actionId;
    private int actionIndex;
    private int breakthroughType;

    @NotNull
    private String dataClient;
    private int display;
    private int duration;
    private int restDuration;
    private int setIndex;

    @NotNull
    private String ssoid;
    private int value;
    private int valueUnitType;
    private int weightType;
    private double weightValue;
    private long workoutStartTime;
    private int workoutType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StrengthTrainingAction> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StrengthTrainingAction createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StrengthTrainingAction(parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readDouble(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StrengthTrainingAction[] newArray(int i) {
            return new StrengthTrainingAction[i];
        }
    }

    public StrengthTrainingAction() {
        this(null, null, 0L, 0, 0, 0, 0, 0, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, 0, 0, 0, 0, 32767, null);
    }

    /* renamed from: component1, reason: from getter */
    private final String getSsoid() {
        return this.ssoid;
    }

    /* renamed from: component10, reason: from getter */
    public final int getWeightType() {
        return this.weightType;
    }

    /* renamed from: component11, reason: from getter */
    public final double getWeightValue() {
        return this.weightValue;
    }

    /* renamed from: component12, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    /* renamed from: component13, reason: from getter */
    public final int getRestDuration() {
        return this.restDuration;
    }

    /* renamed from: component14, reason: from getter */
    public final int getDisplay() {
        return this.display;
    }

    /* renamed from: component15, reason: from getter */
    public final int getBreakthroughType() {
        return this.breakthroughType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDataClient() {
        return this.dataClient;
    }

    /* renamed from: component3, reason: from getter */
    public final long getWorkoutStartTime() {
        return this.workoutStartTime;
    }

    /* renamed from: component4, reason: from getter */
    public final int getWorkoutType() {
        return this.workoutType;
    }

    /* renamed from: component5, reason: from getter */
    public final int getActionIndex() {
        return this.actionIndex;
    }

    /* renamed from: component6, reason: from getter */
    public final int getActionId() {
        return this.actionId;
    }

    /* renamed from: component7, reason: from getter */
    public final int getSetIndex() {
        return this.setIndex;
    }

    /* renamed from: component8, reason: from getter */
    public final int getValueUnitType() {
        return this.valueUnitType;
    }

    /* renamed from: component9, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    @NotNull
    public final StrengthTrainingAction copy(@NotNull String ssoid, @NotNull String dataClient, long workoutStartTime, int workoutType, int actionIndex, int actionId, int setIndex, int valueUnitType, int value, int weightType, double weightValue, int duration, int restDuration, int display, int breakthroughType) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        return new StrengthTrainingAction(ssoid, dataClient, workoutStartTime, workoutType, actionIndex, actionId, setIndex, valueUnitType, value, weightType, weightValue, duration, restDuration, display, breakthroughType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StrengthTrainingAction)) {
            return false;
        }
        StrengthTrainingAction strengthTrainingAction = (StrengthTrainingAction) other;
        return Intrinsics.areEqual(this.ssoid, strengthTrainingAction.ssoid) && Intrinsics.areEqual(this.dataClient, strengthTrainingAction.dataClient) && this.workoutStartTime == strengthTrainingAction.workoutStartTime && this.workoutType == strengthTrainingAction.workoutType && this.actionIndex == strengthTrainingAction.actionIndex && this.actionId == strengthTrainingAction.actionId && this.setIndex == strengthTrainingAction.setIndex && this.valueUnitType == strengthTrainingAction.valueUnitType && this.value == strengthTrainingAction.value && this.weightType == strengthTrainingAction.weightType && Double.compare(this.weightValue, strengthTrainingAction.weightValue) == 0 && this.duration == strengthTrainingAction.duration && this.restDuration == strengthTrainingAction.restDuration && this.display == strengthTrainingAction.display && this.breakthroughType == strengthTrainingAction.breakthroughType;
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
    public long getEndTimestamp() {
        return this.workoutStartTime;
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

    public int hashCode() {
        return (((((((((((((((((((((((((((this.ssoid.hashCode() * 31) + this.dataClient.hashCode()) * 31) + Long.hashCode(this.workoutStartTime)) * 31) + Integer.hashCode(this.workoutType)) * 31) + Integer.hashCode(this.actionIndex)) * 31) + Integer.hashCode(this.actionId)) * 31) + Integer.hashCode(this.setIndex)) * 31) + Integer.hashCode(this.valueUnitType)) * 31) + Integer.hashCode(this.value)) * 31) + Integer.hashCode(this.weightType)) * 31) + Double.hashCode(this.weightValue)) * 31) + Integer.hashCode(this.duration)) * 31) + Integer.hashCode(this.restDuration)) * 31) + Integer.hashCode(this.display)) * 31) + Integer.hashCode(this.breakthroughType);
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
        return "StrengthTrainingAction(ssoid=" + this.ssoid + ", dataClient=" + this.dataClient + ", workoutStartTime=" + this.workoutStartTime + ", workoutType=" + this.workoutType + ", actionIndex=" + this.actionIndex + ", actionId=" + this.actionId + ", setIndex=" + this.setIndex + ", valueUnitType=" + this.valueUnitType + ", value=" + this.value + ", weightType=" + this.weightType + ", weightValue=" + this.weightValue + ", duration=" + this.duration + ", restDuration=" + this.restDuration + ", display=" + this.display + ", breakthroughType=" + this.breakthroughType + ")";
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
    }

    public /* synthetic */ StrengthTrainingAction(String str, String str2, long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, double d, int i8, int i9, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) == 0 ? str2 : "", (i12 & 4) != 0 ? 0L : j, (i12 & 8) != 0 ? 0 : i, (i12 & 16) != 0 ? 0 : i2, (i12 & 32) != 0 ? 0 : i3, (i12 & 64) != 0 ? 0 : i4, (i12 & 128) != 0 ? 0 : i5, (i12 & 256) != 0 ? 0 : i6, (i12 & 512) != 0 ? 0 : i7, (i12 & 1024) != 0 ? AudioStats.AUDIO_AMPLITUDE_NONE : d, (i12 & 2048) != 0 ? 0 : i8, (i12 & 4096) != 0 ? 0 : i9, (i12 & 8192) != 0 ? 1 : i10, (i12 & 16384) != 0 ? 0 : i11);
    }

    public StrengthTrainingAction(@NotNull String ssoid, @NotNull String dataClient, long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, double d, int i8, int i9, int i10, int i11) {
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
    }
}
