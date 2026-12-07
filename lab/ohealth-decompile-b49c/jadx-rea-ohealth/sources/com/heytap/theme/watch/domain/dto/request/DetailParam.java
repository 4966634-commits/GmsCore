package com.heytap.theme.watch.domain.dto.request;

import com.oplus.aiunit.vision.tjm;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class DetailParam {

    @tjm(101)
    private long masterId;

    @tjm(104)
    private String packageName;

    @tjm(102)
    private String token;

    @tjm(103)
    private int type;

    public long getMasterId() {
        return this.masterId;
    }

    public String getPackageName() {
        return this.packageName;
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

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String toString() {
        return "DetailParam{masterId=" + this.masterId + ", token='" + this.token + "', type=" + this.type + ", packageName='" + this.packageName + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
