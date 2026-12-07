package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes2.dex */
public class PhoneLocalInfoBean {
    private boolean isSupportThemeStore;
    private String networkType;

    public PhoneLocalInfoBean() {
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public boolean isSupportThemeStore() {
        return this.isSupportThemeStore;
    }

    public void setNetworkType(String str) {
        this.networkType = str;
    }

    public void setSupportThemeStore(boolean z) {
        this.isSupportThemeStore = z;
    }

    public PhoneLocalInfoBean(String str, boolean z) {
        this.networkType = str;
        this.isSupportThemeStore = z;
    }
}
