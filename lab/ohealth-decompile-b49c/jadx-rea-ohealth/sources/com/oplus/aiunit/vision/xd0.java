package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.List;

/* loaded from: classes7.dex */
public class xd0 implements le0<PointF, PointF> {
    public final hd0 a;
    public final hd0 b;

    public xd0(hd0 hd0Var, hd0 hd0Var2) {
        this.a = hd0Var;
        this.b = hd0Var2;
    }

    @Override // com.oplus.aiunit.vision.le0
    public jb1<PointF, PointF> a() {
        return new xuj(this.a.a(), this.b.a());
    }

    @Override // com.oplus.aiunit.vision.le0
    public List<gla<PointF>> b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.oplus.aiunit.vision.le0
    public boolean c() {
        return this.a.c() && this.b.c();
    }
}
