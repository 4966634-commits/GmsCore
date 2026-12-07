package com.heytap.health.watch0.watchface.business.main.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class ResourceRequestBean implements Parcelable {
    public static final Parcelable.Creator<ResourceRequestBean> CREATOR = new Parcelable.Creator<ResourceRequestBean>() { // from class: com.heytap.health.watch0.watchface.business.main.bean.ResourceRequestBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ResourceRequestBean createFromParcel(Parcel parcel) {
            return new ResourceRequestBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ResourceRequestBean[] newArray(int i) {
            return new ResourceRequestBean[i];
        }
    };

    @SerializedName("packageName")
    private String mPackageName;

    @SerializedName("version")
    private int mVersion;

    @SerializedName("versionTime")
    private long mVersionTime;

    public ResourceRequestBean(String str, int i, long j) {
        this.mPackageName = str;
        this.mVersion = i;
        this.mVersionTime = j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public long getVersionTime() {
        return this.mVersionTime;
    }

    public void setPackageName(String str) {
        this.mPackageName = str;
    }

    public void setVersion(int i) {
        this.mVersion = i;
    }

    public void setVersionTime(long j) {
        this.mVersionTime = j;
    }

    public String toString() {
        return "ResourceRequestBean{mPackageName='" + this.mPackageName + "', mVersion=" + this.mVersion + ", mVersionTime=" + this.mVersionTime + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mPackageName);
        parcel.writeInt(this.mVersion);
        parcel.writeLong(this.mVersionTime);
    }

    public ResourceRequestBean(Parcel parcel) {
        this.mPackageName = parcel.readString();
        this.mVersion = parcel.readInt();
        this.mVersionTime = parcel.readLong();
    }
}
