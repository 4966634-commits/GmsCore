package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.List;

/* loaded from: classes7.dex */
public class nd0 implements le0<PointF, PointF> {
    public final List<gla<PointF>> a;

    public nd0(List<gla<PointF>> list) {
        this.a = list;
    }

    @Override // com.oplus.aiunit.vision.le0
    public jb1<PointF, PointF> a() {
        return this.a.get(0).i() ? new pqe(this.a) : new qae(this.a);
    }

    @Override // com.oplus.aiunit.vision.le0
    public List<gla<PointF>> b() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.le0
    public boolean c() {
        return this.a.size() == 1 && this.a.get(0).i();
    }
}
