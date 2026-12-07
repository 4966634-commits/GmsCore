package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class PushSportHealthDataRspBody {
    private long modifiedTime;

    public long getModifiedTime() {
        return this.modifiedTime;
    }

    public void setModifiedTime(long j) {
        this.modifiedTime = j;
    }

    public String toString() {
        return "PushSportHealthDataRspBody{modifiedTime=" + this.modifiedTime + AbstractJsonLexerKt.END_OBJ;
    }
}
