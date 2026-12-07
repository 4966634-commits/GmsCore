package com.heytap.health.operation.weekreport.reportlist;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class WeeklyListBean {
    private String endTime;
    private String startTime;
    private String weekCode;

    public String getEndTime() {
        return this.endTime;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public String getWeekCode() {
        return this.weekCode;
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }

    public void setWeekCode(String str) {
        this.weekCode = str;
    }

    public String toString() {
        return "WeeklyListBean{startTime='" + this.startTime + "', endTime='" + this.endTime + "', weekCode='" + this.weekCode + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
