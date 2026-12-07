package com.heytap.databaseengineservice.sync.responsebean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class PullRestHRRspBean implements Parcelable {
    public static final Parcelable.Creator<PullRestHRRspBean> CREATOR = new Parcelable.Creator<PullRestHRRspBean>() { // from class: com.heytap.databaseengineservice.sync.responsebean.PullRestHRRspBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PullRestHRRspBean createFromParcel(Parcel parcel) {
            return new PullRestHRRspBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PullRestHRRspBean[] newArray(int i) {
            return new PullRestHRRspBean[i];
        }
    };
    private long modifiedTimestamp;
    private int restHeartRate;

    public PullRestHRRspBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public int getRestHeartRate() {
        return this.restHeartRate;
    }

    public void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public void setRestHeartRate(int i) {
        this.restHeartRate = i;
    }

    public String toString() {
        return "PullRestHRRspBean{restHeartRate=" + this.restHeartRate + ", modifiedTimestamp=" + this.modifiedTimestamp + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.restHeartRate);
        parcel.writeLong(this.modifiedTimestamp);
    }

    public PullRestHRRspBean(Parcel parcel) {
        this.restHeartRate = parcel.readInt();
        this.modifiedTimestamp = parcel.readLong();
    }
}
