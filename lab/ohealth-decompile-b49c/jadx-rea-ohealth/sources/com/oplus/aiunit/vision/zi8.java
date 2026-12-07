package com.oplus.aiunit.vision;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.content.GradientType;

/* loaded from: classes7.dex */
public class zi8 implements q64 {
    public final GradientType a;
    public final Path.FillType b;
    public final jd0 c;
    public final ld0 d;
    public final rd0 e;
    public final rd0 f;
    public final String g;

    @Nullable
    public final hd0 h;

    @Nullable
    public final hd0 i;
    public final boolean j;

    public zi8(String str, GradientType gradientType, Path.FillType fillType, jd0 jd0Var, ld0 ld0Var, rd0 rd0Var, rd0 rd0Var2, hd0 hd0Var, hd0 hd0Var2, boolean z) {
        this.a = gradientType;
        this.b = fillType;
        this.c = jd0Var;
        this.d = ld0Var;
        this.e = rd0Var;
        this.f = rd0Var2;
        this.g = str;
        this.h = hd0Var;
        this.i = hd0Var2;
        this.j = z;
    }

    @Override // com.oplus.aiunit.vision.q64
    public r54 a(EffectiveAnimationDrawable effectiveAnimationDrawable, et6 et6Var, com.oplus.anim.model.layer.a aVar) {
        return new bj8(effectiveAnimationDrawable, et6Var, aVar, this);
    }

    public rd0 b() {
        return this.f;
    }

    public Path.FillType c() {
        return this.b;
    }

    public jd0 d() {
        return this.c;
    }

    public GradientType e() {
        return this.a;
    }

    public String f() {
        return this.g;
    }

    public ld0 g() {
        return this.d;
    }

    public rd0 h() {
        return this.e;
    }

    public boolean i() {
        return this.j;
    }
}
