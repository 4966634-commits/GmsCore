package com.heytap.theme.watch.domain.dto.request;

import com.oplus.aiunit.vision.tjm;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class DownloadParam {

    @tjm(4)
    private boolean isTrail;

    @tjm(5)
    private boolean isUpdate;

    @tjm(6)
    private String key;

    @tjm(3)
    private String token;

    @tjm(1)
    private int type;

    @tjm(2)
    private long versionId;

    public boolean getIsTrail() {
        return this.isTrail;
    }

    public boolean getIsUpdate() {
        return this.isUpdate;
    }

    public String getKey() {
        return this.key;
    }

    public String getToken() {
        return this.token;
    }

    public int getType() {
        return this.type;
    }

    public long getVersionId() {
        return this.versionId;
    }

    public void setIsTrail(boolean z) {
        this.isTrail = z;
    }

    public void setIsUpdate(boolean z) {
        this.isUpdate = z;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setVersionId(long j) {
        this.versionId = j;
    }

    public String toString() {
        return "DownloadParam{type=" + this.type + ", versionId=" + this.versionId + ", token='" + this.token + "', isTrail=" + this.isTrail + ", isUpdate=" + this.isUpdate + ", key='" + this.key + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
