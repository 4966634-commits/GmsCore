package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;

/* loaded from: classes9.dex */
public class ie0 implements r64 {

    @Nullable
    public final od0 a;

    @Nullable
    public final me0<PointF, PointF> b;

    @Nullable
    public final ud0 c;

    @Nullable
    public final id0 d;

    @Nullable
    public final md0 e;

    @Nullable
    public final id0 f;

    @Nullable
    public final id0 g;

    @Nullable
    public final id0 h;

    @Nullable
    public final id0 i;
    public boolean j;

    public ie0() {
        this(null, null, null, null, null, null, null, null, null);
    }

    @Override // com.oplus.aiunit.vision.r64
    @Nullable
    public s54 a(LottieDrawable lottieDrawable, x3b x3bVar, com.airbnb.lottie.model.layer.a aVar) {
        return null;
    }

    public ftn b() {
        return new ftn(this);
    }

    @Nullable
    public od0 c() {
        return this.a;
    }

    @Nullable
    public id0 d() {
        return this.i;
    }

    @Nullable
    public md0 e() {
        return this.e;
    }

    @Nullable
    public me0<PointF, PointF> f() {
        return this.b;
    }

    @Nullable
    public id0 g() {
        return this.d;
    }

    @Nullable
    public ud0 h() {
        return this.c;
    }

    @Nullable
    public id0 i() {
        return this.f;
    }

    @Nullable
    public id0 j() {
        return this.g;
    }

    @Nullable
    public id0 k() {
        return this.h;
    }

    public boolean l() {
        return this.j;
    }

    public void m(boolean z) {
        this.j = z;
    }

    public ie0(@Nullable od0 od0Var, @Nullable me0<PointF, PointF> me0Var, @Nullable ud0 ud0Var, @Nullable id0 id0Var, @Nullable md0 md0Var, @Nullable id0 id0Var2, @Nullable id0 id0Var3, @Nullable id0 id0Var4, @Nullable id0 id0Var5) {
        this.j = false;
        this.a = od0Var;
        this.b = me0Var;
        this.c = ud0Var;
        this.d = id0Var;
        this.e = md0Var;
        this.h = id0Var2;
        this.i = id0Var3;
        this.f = id0Var4;
        this.g = id0Var5;
    }
}
