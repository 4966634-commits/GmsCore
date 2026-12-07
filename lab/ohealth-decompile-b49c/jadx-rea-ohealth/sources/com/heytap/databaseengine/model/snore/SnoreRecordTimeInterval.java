package com.heytap.databaseengine.model.snore;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class SnoreRecordTimeInterval implements Parcelable {
    public static final Parcelable.Creator<SnoreRecordTimeInterval> CREATOR = new Parcelable.Creator<SnoreRecordTimeInterval>() { // from class: com.heytap.databaseengine.model.snore.SnoreRecordTimeInterval.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SnoreRecordTimeInterval createFromParcel(Parcel parcel) {
            return new SnoreRecordTimeInterval(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SnoreRecordTimeInterval[] newArray(int i) {
            return new SnoreRecordTimeInterval[i];
        }
    };
    long endTime;
    long startTime;

    public SnoreRecordTimeInterval() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public void setEndTime(long j) {
        this.endTime = j;
    }

    public void setStartTime(long j) {
        this.startTime = j;
    }

    public String toString() {
        return "SnoreRecordTimeInterval{startTime=" + this.startTime + ", endTime=" + this.endTime + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
    }

    public SnoreRecordTimeInterval(Parcel parcel) {
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
    }
}
