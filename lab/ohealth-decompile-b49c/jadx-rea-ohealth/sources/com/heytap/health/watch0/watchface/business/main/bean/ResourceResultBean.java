package com.heytap.health.watch0.watchface.business.main.bean;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class ResourceResultBean {

    @SerializedName("packageName")
    private String mPackageName;

    @SerializedName("resPackageMd5")
    private String mResPackageMd5;

    @SerializedName("resPackageUrl")
    private String mResPackageUrl;

    @SerializedName("version")
    private int mVersion;

    @SerializedName("versionTime")
    private long mVersionTime;

    public String getPackageName() {
        return this.mPackageName;
    }

    public String getResPackageMd5() {
        return this.mResPackageMd5;
    }

    public String getResPackageUrl() {
        return this.mResPackageUrl;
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

    public void setResPackageMd5(String str) {
        this.mResPackageMd5 = str;
    }

    public void setResPackageUrl(String str) {
        this.mResPackageUrl = str;
    }

    public void setVersion(int i) {
        this.mVersion = i;
    }

    public void setVersionTime(long j) {
        this.mVersionTime = j;
    }
}
