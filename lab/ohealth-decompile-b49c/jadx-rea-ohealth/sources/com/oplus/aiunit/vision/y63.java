package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.oplus.anim.EffectiveAnimationDrawable;

/* loaded from: classes7.dex */
public class y63 implements q64 {
    public final String a;
    public final le0<PointF, PointF> b;
    public final rd0 c;
    public final boolean d;
    public final boolean e;

    public y63(String str, le0<PointF, PointF> le0Var, rd0 rd0Var, boolean z, boolean z2) {
        this.a = str;
        this.b = le0Var;
        this.c = rd0Var;
        this.d = z;
        this.e = z2;
    }

    @Override // com.oplus.aiunit.vision.q64
    public r54 a(EffectiveAnimationDrawable effectiveAnimationDrawable, et6 et6Var, com.oplus.anim.model.layer.a aVar) {
        return new ev6(effectiveAnimationDrawable, aVar, this);
    }

    public String b() {
        return this.a;
    }

    public le0<PointF, PointF> c() {
        return this.b;
    }

    public rd0 d() {
        return this.c;
    }

    public boolean e() {
        return this.e;
    }

    public boolean f() {
        return this.d;
    }
}
