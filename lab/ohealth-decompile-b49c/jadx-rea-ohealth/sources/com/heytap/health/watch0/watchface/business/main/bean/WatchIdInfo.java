package com.heytap.health.watch0.watchface.business.main.bean;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class WatchIdInfo {
    private String mBgUrl;
    private String mIdFilePath;
    private int mRoundRadius;

    public WatchIdInfo() {
    }

    public String getBgUrl() {
        return this.mBgUrl;
    }

    public String getIdFilePath() {
        return this.mIdFilePath;
    }

    public int getRoundRadius() {
        return this.mRoundRadius;
    }

    public void setBgUrl(String str) {
        this.mBgUrl = str;
    }

    public void setIdFilePath(String str) {
        this.mIdFilePath = str;
    }

    public void setRoundRadius(int i) {
        this.mRoundRadius = i;
    }

    public String toString() {
        return "WatchIdInfo{mBgUrl='" + this.mBgUrl + "', mRoundRadius=" + this.mRoundRadius + ", mIdFilePath='" + this.mIdFilePath + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public WatchIdInfo(String str) {
        this.mBgUrl = str;
    }
}
