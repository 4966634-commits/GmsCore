package com.heytap.databaseengine.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;

@Keep
/* loaded from: classes8.dex */
public class DisturbSleep extends SportHealthData implements Parcelable {
    public static final Parcelable.Creator<DisturbSleep> CREATOR = new Parcelable.Creator<DisturbSleep>() { // from class: com.heytap.databaseengine.model.DisturbSleep.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DisturbSleep createFromParcel(Parcel parcel) {
            return new DisturbSleep(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DisturbSleep[] newArray(int i) {
            return new DisturbSleep[i];
        }
    };
    private String appName;
    private String packageName;
    private String ssoid;
    private long startTimestamp;
    private int useTime;

    public DisturbSleep() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAppName() {
        return this.appName;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public long getEndTimestamp() {
        return getStartTimestamp();
    }

    public String getPackageName() {
        return this.packageName;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public String getSsoid() {
        return this.ssoid;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public long getStartTimestamp() {
        return this.startTimestamp;
    }

    public int getUseTime() {
        return this.useTime;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setSsoid(String str) {
        this.ssoid = str;
    }

    public void setStartTimestamp(long j) {
        this.startTimestamp = j;
    }

    public void setUseTime(int i) {
        this.useTime = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public String toString() {
        return "DisturbSleep{packageName='" + this.packageName + "', appName='" + this.appName + "', startTimestamp=" + this.startTimestamp + ", useTime=" + this.useTime + "} ";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.ssoid);
        parcel.writeString(this.packageName);
        parcel.writeString(this.appName);
        parcel.writeLong(this.startTimestamp);
        parcel.writeInt(this.useTime);
    }

    public DisturbSleep(Parcel parcel) {
        this.ssoid = parcel.readString();
        this.packageName = parcel.readString();
        this.appName = parcel.readString();
        this.startTimestamp = parcel.readLong();
        this.useTime = parcel.readInt();
    }
}
