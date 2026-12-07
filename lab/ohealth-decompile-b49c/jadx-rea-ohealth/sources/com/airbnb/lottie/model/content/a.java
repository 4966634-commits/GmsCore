package com.airbnb.lottie.model.content;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.oplus.aiunit.vision.id0;
import com.oplus.aiunit.vision.kd0;
import com.oplus.aiunit.vision.md0;
import com.oplus.aiunit.vision.oj8;
import com.oplus.aiunit.vision.r64;
import com.oplus.aiunit.vision.s54;
import com.oplus.aiunit.vision.sd0;
import com.oplus.aiunit.vision.x3b;
import java.util.List;

/* loaded from: classes9.dex */
public class a implements r64 {
    public final String a;
    public final GradientType b;
    public final kd0 c;
    public final md0 d;
    public final sd0 e;
    public final sd0 f;
    public final id0 g;
    public final ShapeStroke.LineCapType h;
    public final ShapeStroke.LineJoinType i;
    public final float j;
    public final List<id0> k;

    @Nullable
    public final id0 l;
    public final boolean m;

    public a(String str, GradientType gradientType, kd0 kd0Var, md0 md0Var, sd0 sd0Var, sd0 sd0Var2, id0 id0Var, ShapeStroke.LineCapType lineCapType, ShapeStroke.LineJoinType lineJoinType, float f, List<id0> list, @Nullable id0 id0Var2, boolean z) {
        this.a = str;
        this.b = gradientType;
        this.c = kd0Var;
        this.d = md0Var;
        this.e = sd0Var;
        this.f = sd0Var2;
        this.g = id0Var;
        this.h = lineCapType;
        this.i = lineJoinType;
        this.j = f;
        this.k = list;
        this.l = id0Var2;
        this.m = z;
    }

    @Override // com.oplus.aiunit.vision.r64
    public s54 a(LottieDrawable lottieDrawable, x3b x3bVar, com.airbnb.lottie.model.layer.a aVar) {
        return new oj8(lottieDrawable, aVar, this);
    }

    public ShapeStroke.LineCapType b() {
        return this.h;
    }

    @Nullable
    public id0 c() {
        return this.l;
    }

    public sd0 d() {
        return this.f;
    }

    public kd0 e() {
        return this.c;
    }

    public GradientType f() {
        return this.b;
    }

    public ShapeStroke.LineJoinType g() {
        return this.i;
    }

    public List<id0> h() {
        return this.k;
    }

    public float i() {
        return this.j;
    }

    public String j() {
        return this.a;
    }

    public md0 k() {
        return this.d;
    }

    public sd0 l() {
        return this.e;
    }

    public id0 m() {
        return this.g;
    }

    public boolean n() {
        return this.m;
    }
}
