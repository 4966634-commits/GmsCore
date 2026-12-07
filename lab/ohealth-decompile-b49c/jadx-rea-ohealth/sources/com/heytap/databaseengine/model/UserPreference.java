package com.heytap.databaseengine.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class UserPreference implements Parcelable {
    public static final Parcelable.Creator<UserPreference> CREATOR = new Parcelable.Creator<UserPreference>() { // from class: com.heytap.databaseengine.model.UserPreference.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UserPreference createFromParcel(Parcel parcel) {
            return new UserPreference(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UserPreference[] newArray(int i) {
            return new UserPreference[i];
        }
    };
    public static final String UNIT_CM_KG = "0";
    public static final String UNIT_DEFAULT = "0";
    public static final String UNIT_FT_LB = "1";
    private String key;
    private long modifiedTime;
    private String module;
    private boolean pushToCloud;
    private String ssoid;
    private int syncStatus;
    private String value;

    public UserPreference() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getKey() {
        return this.key;
    }

    public long getModifiedTime() {
        return this.modifiedTime;
    }

    public String getModule() {
        return this.module;
    }

    public boolean getPushToCloud() {
        return this.pushToCloud;
    }

    public String getSsoid() {
        return this.ssoid;
    }

    public int getSyncStatus() {
        return this.syncStatus;
    }

    public String getValue() {
        return this.value;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setModifiedTime(long j) {
        this.modifiedTime = j;
    }

    public void setModule(String str) {
        this.module = str;
    }

    public void setPushToCloud(boolean z) {
        this.pushToCloud = z;
    }

    public void setSsoid(String str) {
        this.ssoid = str;
    }

    public void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        return "UserPreference{ssoid='" + this.ssoid + "', key='" + this.key + "', value='" + this.value + "', module='" + this.module + "', pushToCloud=" + this.pushToCloud + ", syncStatus=" + this.syncStatus + ", modifiedTime=" + this.modifiedTime + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.ssoid);
        parcel.writeString(this.key);
        parcel.writeString(this.value);
        parcel.writeString(this.module);
        parcel.writeByte(this.pushToCloud ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.syncStatus);
        parcel.writeLong(this.modifiedTime);
    }

    public UserPreference(Parcel parcel) {
        this.ssoid = parcel.readString();
        this.key = parcel.readString();
        this.value = parcel.readString();
        this.module = parcel.readString();
        this.pushToCloud = parcel.readByte() != 0;
        this.syncStatus = parcel.readInt();
        this.modifiedTime = parcel.readLong();
    }
}
