package com.heytap.databaseengineservice.sync.responsebean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class PullFitDataVersionParams implements Parcelable {
    public static final Parcelable.Creator<PullFitDataVersionParams> CREATOR = new Parcelable.Creator<PullFitDataVersionParams>() { // from class: com.heytap.databaseengineservice.sync.responsebean.PullFitDataVersionParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PullFitDataVersionParams createFromParcel(Parcel parcel) {
            return new PullFitDataVersionParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PullFitDataVersionParams[] newArray(int i) {
            return new PullFitDataVersionParams[i];
        }
    };
    private long modifiedTime;
    private int type;

    public PullFitDataVersionParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getModifiedTime() {
        return this.modifiedTime;
    }

    public int getType() {
        return this.type;
    }

    public void setModifiedTime(long j) {
        this.modifiedTime = j;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String toString() {
        return "PullFitDataVersionParams{modifiedTime=" + this.modifiedTime + ", type=" + this.type + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.modifiedTime);
        parcel.writeInt(this.type);
    }

    public PullFitDataVersionParams(Parcel parcel) {
        this.modifiedTime = parcel.readLong();
        this.type = parcel.readInt();
    }
}
