package com.heytap.health.base.download.resource;

import java.io.Serializable;

/* loaded from: classes8.dex */
public class DownloadConfig implements Serializable {
    private String downloadTip;
    private boolean forceDarkMode;
    private transient boolean showProgressActivity;
    private String uniqueKey;

    public DownloadConfig(boolean z, String str, String str2) {
        this(z, false, str, str2);
    }

    public String getDownloadTip() {
        return this.downloadTip;
    }

    public String getUniqueKey() {
        return this.uniqueKey;
    }

    public boolean isForceDarkMode() {
        return this.forceDarkMode;
    }

    public boolean isShowProgressActivity() {
        return this.showProgressActivity;
    }

    public void setDownloadTip(String str) {
        this.downloadTip = str;
    }

    public void setForceDarkMode(boolean z) {
        this.forceDarkMode = z;
    }

    public void setShowProgressActivity(boolean z) {
        this.showProgressActivity = z;
    }

    public void setUniqueKey(String str) {
        this.uniqueKey = str;
    }

    public DownloadConfig(boolean z, boolean z2, String str, String str2) {
        this.showProgressActivity = z;
        this.forceDarkMode = z2;
        this.uniqueKey = str;
        this.downloadTip = str2;
    }
}
