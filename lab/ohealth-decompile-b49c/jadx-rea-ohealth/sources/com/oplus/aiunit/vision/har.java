package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.v90;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes4.dex */
public final class har {
    public Set<String> a;
    public v90.b b;
    public ki0 c;
    public x4r d;

    public har(ki0 ki0Var, v90.b bVar) {
        this.b = bVar;
        this.c = ki0Var;
        x4r x4rVar = new x4r(this);
        this.d = x4rVar;
        this.c.registerOnMeasurementEventListener(x4rVar);
        this.a = new HashSet();
    }
}
