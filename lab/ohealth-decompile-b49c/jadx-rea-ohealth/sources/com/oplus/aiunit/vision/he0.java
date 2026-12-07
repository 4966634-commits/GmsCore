package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.oplus.anim.EffectiveAnimationDrawable;

/* loaded from: classes7.dex */
public class he0 implements q64 {

    @Nullable
    public final nd0 a;

    @Nullable
    public final le0<PointF, PointF> b;

    @Nullable
    public final td0 c;

    @Nullable
    public final hd0 d;

    @Nullable
    public final ld0 e;

    @Nullable
    public final hd0 f;

    @Nullable
    public final hd0 g;

    @Nullable
    public final hd0 h;

    @Nullable
    public final hd0 i;

    public he0() {
        this(null, null, null, null, null, null, null, null, null);
    }

    @Override // com.oplus.aiunit.vision.q64
    @Nullable
    public r54 a(EffectiveAnimationDrawable effectiveAnimationDrawable, et6 et6Var, com.oplus.anim.model.layer.a aVar) {
        return null;
    }

    public etn b() {
        return new etn(this);
    }

    @Nullable
    public nd0 c() {
        return this.a;
    }

    @Nullable
    public hd0 d() {
        return this.i;
    }

    @Nullable
    public ld0 e() {
        return this.e;
    }

    @Nullable
    public le0<PointF, PointF> f() {
        return this.b;
    }

    @Nullable
    public hd0 g() {
        return this.d;
    }

    @Nullable
    public td0 h() {
        return this.c;
    }

    @Nullable
    public hd0 i() {
        return this.f;
    }

    @Nullable
    public hd0 j() {
        return this.g;
    }

    @Nullable
    public hd0 k() {
        return this.h;
    }

    public he0(@Nullable nd0 nd0Var, @Nullable le0<PointF, PointF> le0Var, @Nullable td0 td0Var, @Nullable hd0 hd0Var, @Nullable ld0 ld0Var, @Nullable hd0 hd0Var2, @Nullable hd0 hd0Var3, @Nullable hd0 hd0Var4, @Nullable hd0 hd0Var5) {
        this.a = nd0Var;
        this.b = le0Var;
        this.c = td0Var;
        this.d = hd0Var;
        this.e = ld0Var;
        this.h = hd0Var2;
        this.i = hd0Var3;
        this.f = hd0Var4;
        this.g = hd0Var5;
    }
}
