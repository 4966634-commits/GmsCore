package com.oplus.anim.model.content;

import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.et6;
import com.oplus.aiunit.vision.hd0;
import com.oplus.aiunit.vision.jd0;
import com.oplus.aiunit.vision.ld0;
import com.oplus.aiunit.vision.nj8;
import com.oplus.aiunit.vision.q64;
import com.oplus.aiunit.vision.r54;
import com.oplus.aiunit.vision.rd0;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.content.ShapeStroke;
import java.util.List;

/* loaded from: classes7.dex */
public class a implements q64 {
    public final String a;
    public final GradientType b;
    public final jd0 c;
    public final ld0 d;
    public final rd0 e;
    public final rd0 f;
    public final hd0 g;
    public final ShapeStroke.LineCapType h;
    public final ShapeStroke.LineJoinType i;
    public final float j;
    public final List<hd0> k;

    @Nullable
    public final hd0 l;
    public final boolean m;

    public a(String str, GradientType gradientType, jd0 jd0Var, ld0 ld0Var, rd0 rd0Var, rd0 rd0Var2, hd0 hd0Var, ShapeStroke.LineCapType lineCapType, ShapeStroke.LineJoinType lineJoinType, float f, List<hd0> list, @Nullable hd0 hd0Var2, boolean z) {
        this.a = str;
        this.b = gradientType;
        this.c = jd0Var;
        this.d = ld0Var;
        this.e = rd0Var;
        this.f = rd0Var2;
        this.g = hd0Var;
        this.h = lineCapType;
        this.i = lineJoinType;
        this.j = f;
        this.k = list;
        this.l = hd0Var2;
        this.m = z;
    }

    @Override // com.oplus.aiunit.vision.q64
    public r54 a(EffectiveAnimationDrawable effectiveAnimationDrawable, et6 et6Var, com.oplus.anim.model.layer.a aVar) {
        return new nj8(effectiveAnimationDrawable, aVar, this);
    }

    public ShapeStroke.LineCapType b() {
        return this.h;
    }

    @Nullable
    public hd0 c() {
        return this.l;
    }

    public rd0 d() {
        return this.f;
    }

    public jd0 e() {
        return this.c;
    }

    public GradientType f() {
        return this.b;
    }

    public ShapeStroke.LineJoinType g() {
        return this.i;
    }

    public List<hd0> h() {
        return this.k;
    }

    public float i() {
        return this.j;
    }

    public String j() {
        return this.a;
    }

    public ld0 k() {
        return this.d;
    }

    public rd0 l() {
        return this.e;
    }

    public hd0 m() {
        return this.g;
    }

    public boolean n() {
        return this.m;
    }
}
