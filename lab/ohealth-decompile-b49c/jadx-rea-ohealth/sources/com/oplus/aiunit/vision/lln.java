package com.oplus.aiunit.vision;

import com.heytap.log.dto.TraceConfigDto;

/* loaded from: classes2.dex */
public class lln {
    public int a;
    public int b;
    public int c;

    public TraceConfigDto a() {
        TraceConfigDto traceConfigDto = new TraceConfigDto();
        traceConfigDto.setLevel(this.a);
        traceConfigDto.setConsole(this.b);
        return traceConfigDto;
    }

    public lln b(int i) {
        this.b = i;
        return this;
    }

    public lln c(int i) {
        this.a = i;
        return this;
    }

    public lln d(int i) {
        this.c = i;
        return this;
    }
}
