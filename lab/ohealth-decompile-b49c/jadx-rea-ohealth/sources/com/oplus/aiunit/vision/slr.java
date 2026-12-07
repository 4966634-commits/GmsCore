package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.v90;

/* loaded from: classes4.dex */
public final class slr {
    public v90.b a;
    public ki0 b;
    public ggr c;

    public slr(ki0 ki0Var, v90.b bVar) {
        this.a = bVar;
        this.b = ki0Var;
        ggr ggrVar = new ggr(this);
        this.c = ggrVar;
        this.b.registerOnMeasurementEventListener(ggrVar);
    }
}
