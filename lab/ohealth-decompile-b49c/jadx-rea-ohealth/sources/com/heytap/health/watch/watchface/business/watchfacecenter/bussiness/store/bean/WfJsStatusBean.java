package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes2.dex */
public class WfJsStatusBean {
    public static final int STATUS_SUCCESS = 0;
    private String status;

    public WfJsStatusBean(String str) {
        this.status = str;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
