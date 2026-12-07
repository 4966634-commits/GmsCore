package com.heytap.health.base.download.resource;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;

@Keep
/* loaded from: classes8.dex */
public class ResourceBean {

    @SerializedName("fileUrl")
    private String fileUrl;
    private String md5String;

    @Keep
    private String resPackageMd5;

    @Keep
    private String resPackageUrl;

    @Keep
    private long updateTime;

    public String getFileUrl() {
        return this.fileUrl;
    }

    public String getMd5String() {
        return this.md5String;
    }

    public String getResPackageMd5() {
        return this.resPackageMd5;
    }

    public String getResPackageUrl() {
        return this.resPackageUrl;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setFileUrl(String str) {
        this.fileUrl = str;
    }

    public void setMd5String(String str) {
        this.md5String = str;
    }

    public void setResPackageMd5(String str) {
        this.resPackageMd5 = str;
    }

    public void setResPackageUrl(String str) {
        this.resPackageUrl = str;
    }

    public void setUpdateTime(long j) {
        this.updateTime = j;
    }
}
