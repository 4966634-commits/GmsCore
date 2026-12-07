package com.heytap.databaseengine.model.exerciseload;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.camera.video.AudioStats;
import com.heytap.databaseengine.model.SportHealthData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fB\t\b\u0016¢\u0006\u0004\b\u000e\u0010\u0010J\b\u0010!\u001a\u00020\u0004H\u0016J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0004J\b\u0010%\u001a\u00020\u0006H\u0016J\u000e\u0010&\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u0006J\b\u0010'\u001a\u00020\u0004H\u0016J\u0006\u0010(\u001a\u00020\u0006J\u0016\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001a\u0010\f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001a\u0010\r\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014¨\u0006-"}, d2 = {"Lcom/heytap/databaseengine/model/exerciseload/ExerciseLoad;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "date", "", "totalExerciseLoad", "acuteFatigueLoad", "", "chronicTrainingLoad", "reasonableRangeLow", "reasonableRangeHigh", "syncStatus", "<init>", "(Ljava/lang/String;IIDDDDI)V", "()V", "getTotalExerciseLoad", "()I", "setTotalExerciseLoad", "(I)V", "getAcuteFatigueLoad", "()D", "setAcuteFatigueLoad", "(D)V", "getChronicTrainingLoad", "setChronicTrainingLoad", "getReasonableRangeLow", "setReasonableRangeLow", "getReasonableRangeHigh", "setReasonableRangeHigh", "getSyncStatus", "setSyncStatus", "getSsoid", "setSsoid", "", "mSsoid", "getDate", "setDate", "toString", "describeContents", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ExerciseLoad extends SportHealthData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ExerciseLoad> CREATOR = new Creator();
    private double acuteFatigueLoad;
    private double chronicTrainingLoad;
    private int date;
    private double reasonableRangeHigh;
    private double reasonableRangeLow;

    @NotNull
    private String ssoid;
    private int syncStatus;
    private int totalExerciseLoad;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ExerciseLoad> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExerciseLoad createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ExerciseLoad(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExerciseLoad[] newArray(int i) {
            return new ExerciseLoad[i];
        }
    }

    public /* synthetic */ ExerciseLoad(String str, int i, int i2, double d, double d2, double d3, double d4, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0.0d : d, (i4 & 16) != 0 ? 0.0d : d2, (i4 & 32) != 0 ? 0.0d : d3, (i4 & 64) == 0 ? d4 : AudioStats.AUDIO_AMPLITUDE_NONE, (i4 & 128) != 0 ? 0 : i3);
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
        return "ExerciseLoad(ssoid='" + this.ssoid + "', date=" + this.date + ", totalExerciseLoad=" + this.totalExerciseLoad + ", acuteFatigueLoad=" + this.acuteFatigueLoad + ", chronicTrainingLoad=" + this.chronicTrainingLoad + ", reasonableRangeLow=" + this.reasonableRangeLow + ", reasonableRangeHigh=" + this.reasonableRangeHigh + ", syncStatus=" + this.syncStatus + ")";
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
    }

    public ExerciseLoad(@NotNull String ssoid, int i, int i2, double d, double d2, double d3, double d4, int i3) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        this.ssoid = ssoid;
        this.date = i;
        this.totalExerciseLoad = i2;
        this.acuteFatigueLoad = d;
        this.chronicTrainingLoad = d2;
        this.reasonableRangeLow = d3;
        this.reasonableRangeHigh = d4;
        this.syncStatus = i3;
    }

    public ExerciseLoad() {
        this("", 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 0);
    }
}
