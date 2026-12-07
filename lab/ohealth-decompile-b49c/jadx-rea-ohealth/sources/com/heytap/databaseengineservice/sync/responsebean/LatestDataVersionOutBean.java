package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class LatestDataVersionOutBean {
    private int dataType;
    private boolean dataVersionLatest;

    public int getDataType() {
        return this.dataType;
    }

    public boolean getDataVersionLatest() {
        return this.dataVersionLatest;
    }

    public void setDataType(int i) {
        this.dataType = i;
    }

    public void setDataVersionLatest(boolean z) {
        this.dataVersionLatest = z;
    }

    @NonNull
    public String toString() {
        return "LatestDataVersionOutBean{dataType=" + this.dataType + ", dataVersionLatest=" + this.dataVersionLatest + AbstractJsonLexerKt.END_OBJ;
    }
}
