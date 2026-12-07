package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.List;

/* loaded from: classes9.dex */
public class yd0 implements me0<PointF, PointF> {
    public final id0 a;
    public final id0 b;

    public yd0(id0 id0Var, id0 id0Var2) {
        this.a = id0Var;
        this.b = id0Var2;
    }

    @Override // com.oplus.aiunit.vision.me0
    public ib1<PointF, PointF> a() {
        return new yuj(this.a.a(), this.b.a());
    }

    @Override // com.oplus.aiunit.vision.me0
    public List<hla<PointF>> b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.oplus.aiunit.vision.me0
    public boolean c() {
        return this.a.c() && this.b.c();
    }
}
