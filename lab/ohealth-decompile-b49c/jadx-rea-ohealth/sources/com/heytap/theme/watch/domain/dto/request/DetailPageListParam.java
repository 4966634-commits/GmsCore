package com.heytap.theme.watch.domain.dto.request;

import com.oplus.aiunit.vision.tjm;

/* loaded from: classes7.dex */
public class DetailPageListParam extends PageBaseParam {

    @tjm(102)
    private long authorId;

    @tjm(101)
    private long masterId;

    @tjm(103)
    private int type;

    public long getAuthorId() {
        return this.authorId;
    }

    public long getMasterId() {
        return this.masterId;
    }

    public int getType() {
        return this.type;
    }

    public void setAuthorId(long j) {
        this.authorId = j;
    }

    public void setMasterId(long j) {
        this.masterId = j;
    }

    public void setType(int i) {
        this.type = i;
    }

    @Override // com.heytap.theme.watch.domain.dto.request.PageBaseParam
    public String toString() {
        return "DetailPageListParam{masterId=" + this.masterId + ", authorId=" + this.authorId + ", type=" + this.type + "} " + super.toString();
    }
}
