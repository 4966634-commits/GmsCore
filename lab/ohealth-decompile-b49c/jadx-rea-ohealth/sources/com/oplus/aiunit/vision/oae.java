package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
public class oae extends gla<PointF> {

    @Nullable
    public Path q;
    public final gla<PointF> r;

    public oae(et6 et6Var, gla<PointF> glaVar) {
        super(et6Var, glaVar.b, glaVar.c, glaVar.d, glaVar.e, glaVar.f, glaVar.g, glaVar.h);
        this.r = glaVar;
        j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j() {
        T t;
        T t2;
        T t3 = this.c;
        boolean z = (t3 == 0 || (t2 = this.b) == 0 || !((PointF) t2).equals(((PointF) t3).x, ((PointF) t3).y)) ? false : true;
        T t4 = this.b;
        if (t4 == 0 || (t = this.c) == 0 || z) {
            return;
        }
        gla<PointF> glaVar = this.r;
        this.q = fao.d((PointF) t4, (PointF) t, glaVar.o, glaVar.p);
    }

    @Nullable
    public Path k() {
        return this.q;
    }
}
