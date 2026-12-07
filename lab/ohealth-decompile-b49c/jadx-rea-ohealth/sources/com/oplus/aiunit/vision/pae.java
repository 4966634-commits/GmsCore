package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;

/* loaded from: classes9.dex */
public class pae extends hla<PointF> {

    @Nullable
    public Path q;
    public final hla<PointF> r;

    public pae(x3b x3bVar, hla<PointF> hlaVar) {
        super(x3bVar, hlaVar.b, hlaVar.c, hlaVar.d, hlaVar.e, hlaVar.f, hlaVar.g, hlaVar.h);
        this.r = hlaVar;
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
        hla<PointF> hlaVar = this.r;
        this.q = t9o.d((PointF) t4, (PointF) t, hlaVar.o, hlaVar.p);
    }

    @Nullable
    public Path k() {
        return this.q;
    }
}
