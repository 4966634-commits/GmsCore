package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class PullHealthDataVersionParamsNew {

    @SerializedName("modifiedTimestamp")
    private long modifiedTimestamp;

    @SerializedName("queryFlag")
    private int queryFlag;

    public PullHealthDataVersionParamsNew(long j, int i) {
        this.modifiedTimestamp = j;
        this.queryFlag = i;
    }

    public void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public void setQueryFlag(int i) {
        this.queryFlag = i;
    }

    public String toString() {
        return "PullHealthDataVersionParamsNew{modifiedTimestamp=" + this.modifiedTimestamp + ", queryFlag=" + this.queryFlag + AbstractJsonLexerKt.END_OBJ;
    }
}
