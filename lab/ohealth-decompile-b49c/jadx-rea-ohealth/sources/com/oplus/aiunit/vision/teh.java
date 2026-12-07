package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.core.BackpressureStrategy;
import java.lang.reflect.Type;

/* loaded from: classes6.dex */
public final class teh<R> implements do2<R, Object> {
    public final Type a;
    public final fqh b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public teh(Type type, fqh fqhVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.a = type;
        this.b = fqhVar;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = z6;
        this.i = z7;
    }

    @Override // com.oplus.aiunit.vision.do2
    public Type a() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    @Override // com.oplus.aiunit.vision.do2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(bo2<R> bo2Var) {
        ocd ky1Var;
        fqh fqhVar;
        ocd po2Var = this.c ? new po2(bo2Var) : new qo2(bo2Var);
        if (!this.d) {
            if (this.e) {
                ky1Var = new ky1(po2Var);
            }
            fqhVar = this.b;
            if (fqhVar != null) {
                po2Var = po2Var.D0(fqhVar);
            }
            return !this.f ? po2Var.Q0(BackpressureStrategy.LATEST) : this.g ? po2Var.y0() : this.h ? po2Var.x0() : this.i ? po2Var.Y() : gfh.q(po2Var);
        }
        ky1Var = new u2h(po2Var);
        po2Var = ky1Var;
        fqhVar = this.b;
        if (fqhVar != null) {
        }
        if (!this.f) {
        }
    }
}
