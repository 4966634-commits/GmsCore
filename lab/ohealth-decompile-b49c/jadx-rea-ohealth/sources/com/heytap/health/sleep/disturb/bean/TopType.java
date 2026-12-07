package com.heytap.health.sleep.disturb.bean;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes11.dex */
public class TopType {
    private long duration;
    private int type;

    public long getDuration() {
        return this.duration;
    }

    public int getType() {
        return this.type;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public void setType(int i) {
        this.type = i;
    }

    @NonNull
    public String toString() {
        return "TopType{type=" + this.type + ", duration=" + this.duration + AbstractJsonLexerKt.END_OBJ;
    }
}
