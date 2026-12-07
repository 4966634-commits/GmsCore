package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class LatestDataVersionInBean {
    private int dataType;
    private long modifyTimeStamp;

    public LatestDataVersionInBean(int i, long j) {
        this.dataType = i;
        this.modifyTimeStamp = j;
    }

    public int getDataType() {
        return this.dataType;
    }

    public long getModifyTimeStamp() {
        return this.modifyTimeStamp;
    }

    public void setDataType(int i) {
        this.dataType = i;
    }

    public void setModifyTimeStamp(long j) {
        this.modifyTimeStamp = j;
    }

    @NonNull
    public String toString() {
        return "LatestDataVersionInBean{dataType=" + this.dataType + ", modifyTimeStamp=" + this.modifyTimeStamp + AbstractJsonLexerKt.END_OBJ;
    }
}
