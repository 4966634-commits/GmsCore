package com.heytap.health.watch.watchface.business.watchfacecenter.net.bean;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes2.dex */
public class WatchFaceDetailInfoReq {
    private long masterId;
    private String token;
    private int type;

    public long getMasterId() {
        return this.masterId;
    }

    public String getToken() {
        return this.token;
    }

    public int getType() {
        return this.type;
    }

    public void setMasterId(long j) {
        this.masterId = j;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setType(int i) {
        this.type = i;
    }
}
