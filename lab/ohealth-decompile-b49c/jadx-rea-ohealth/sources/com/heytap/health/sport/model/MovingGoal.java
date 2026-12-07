package com.heytap.health.sport.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.camera.video.AudioStats;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes11.dex */
public class MovingGoal implements Parcelable {
    public static final int CALORIE = 1;
    public static final Parcelable.Creator<MovingGoal> CREATOR = new a();
    public static final int DURATION = 2;
    public static final int LOCATE_ERROR_NONE = 23;
    public static final int LOCATE_ERROR_SERVICE_DISABLE = 21;
    public static final int MILEAGE = 0;
    public static final int NONE = -1;
    private double doubleValue;
    private int goalType;
    private int locateError;
    private long longValue;
    private int sourceType;
    private int sportMode;

    public class a implements Parcelable.Creator<MovingGoal> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MovingGoal createFromParcel(Parcel parcel) {
            return new MovingGoal(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MovingGoal[] newArray(int i) {
            return new MovingGoal[i];
        }
    }

    public MovingGoal(int i) {
        this.doubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.longValue = 0L;
        this.locateError = 21;
        this.sourceType = 0;
        this.sportMode = i;
        this.goalType = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getDoubleValue() {
        return this.doubleValue;
    }

    public int getGoalType() {
        return this.goalType;
    }

    public int getLocateError() {
        return this.locateError;
    }

    public long getLongValue() {
        return this.longValue;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public int getSportMode() {
        return this.sportMode;
    }

    public void setDoubleValue(double d) {
        this.doubleValue = d;
    }

    public void setGoalType(int i) {
        this.goalType = i;
    }

    public void setLocateError(int i) {
        this.locateError = i;
    }

    public void setLongValue(long j) {
        this.longValue = j;
    }

    public void setSourceType(int i) {
        this.sourceType = i;
    }

    public void setSportMode(int i) {
        this.sportMode = i;
    }

    public String toString() {
        return "MovingGoal{sportMode=" + this.sportMode + ", goalType=" + this.goalType + ", doubleValue=" + this.doubleValue + ", longValue=" + this.longValue + ", locateError=" + this.locateError + ", sourceType=" + this.sourceType + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.sportMode);
        parcel.writeInt(this.goalType);
        parcel.writeDouble(this.doubleValue);
        parcel.writeLong(this.longValue);
        parcel.writeInt(this.locateError);
        parcel.writeInt(this.sourceType);
    }

    public MovingGoal(int i, int i2) {
        this.doubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.longValue = 0L;
        this.locateError = 21;
        this.sourceType = 0;
        this.sportMode = i;
        this.goalType = i2;
    }

    public MovingGoal(Parcel parcel) {
        this.sportMode = 2;
        this.goalType = -1;
        this.doubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.longValue = 0L;
        this.locateError = 21;
        this.sourceType = 0;
        this.sportMode = parcel.readInt();
        this.goalType = parcel.readInt();
        this.doubleValue = parcel.readDouble();
        this.longValue = parcel.readLong();
        this.locateError = parcel.readInt();
        this.sourceType = parcel.readInt();
    }
}
