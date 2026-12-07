package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class PullSportDataVersionParamsNew {

    @SerializedName("modifiedTime")
    private long modifiedTime;

    @SerializedName("queryFlag")
    private int queryFlag;

    public PullSportDataVersionParamsNew(long j, int i) {
        this.modifiedTime = j;
        this.queryFlag = i;
    }

    public long getModifiedTime() {
        return this.modifiedTime;
    }

    public void setModifiedTime(long j) {
        this.modifiedTime = j;
    }

    public String toString() {
        return "PullHealthDataVersionParamsNew{modifiedTime=" + this.modifiedTime + ", queryFlag=" + this.queryFlag + AbstractJsonLexerKt.END_OBJ;
    }
}
