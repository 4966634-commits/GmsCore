package com.heytap.health.base.privacy;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class PrivacySyncStatusBean {
    private String avatar;
    private long modifiedTime;
    private String privacySyncStatus;
    private String sex;
    private String userName;

    public String getAvatar() {
        return this.avatar;
    }

    public long getModifiedTime() {
        return this.modifiedTime;
    }

    public String getPrivacySyncStatus() {
        return this.privacySyncStatus;
    }

    public String getSex() {
        return this.sex;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setModifiedTime(long j) {
        this.modifiedTime = j;
    }

    public void setPrivacySyncStatus(String str) {
        this.privacySyncStatus = str;
    }

    public void setSex(String str) {
        this.sex = str;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String toString() {
        return "PrivacySyncStatusBean{, userName='" + this.userName + "', sex='" + this.sex + "', avatar='" + this.avatar + "', privacySyncStatus='" + this.privacySyncStatus + "', modifiedTime=" + this.modifiedTime + AbstractJsonLexerKt.END_OBJ;
    }
}
