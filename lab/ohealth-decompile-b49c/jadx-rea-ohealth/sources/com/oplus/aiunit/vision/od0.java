package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.List;

/* loaded from: classes9.dex */
public class od0 implements me0<PointF, PointF> {
    public final List<hla<PointF>> a;

    public od0(List<hla<PointF>> list) {
        this.a = list;
    }

    @Override // com.oplus.aiunit.vision.me0
    public ib1<PointF, PointF> a() {
        return this.a.get(0).i() ? new qqe(this.a) : new rae(this.a);
    }

    @Override // com.oplus.aiunit.vision.me0
    public List<hla<PointF>> b() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.me0
    public boolean c() {
        return this.a.size() == 1 && this.a.get(0).i();
    }
}
