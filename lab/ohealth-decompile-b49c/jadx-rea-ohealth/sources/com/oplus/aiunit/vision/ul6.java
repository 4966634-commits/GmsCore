package com.oplus.aiunit.vision;

import android.graphics.Color;
import android.graphics.Paint;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.jb1;

/* loaded from: classes7.dex */
public class ul6 implements jb1.b {
    public final jb1.b a;
    public final jb1<Integer, Integer> b;
    public final jb1<Float, Float> c;
    public final jb1<Float, Float> d;
    public final jb1<Float, Float> e;
    public final jb1<Float, Float> f;
    public boolean g = true;

    public class a extends uu6<Float> {
        public final /* synthetic */ uu6 d;

        public a(uu6 uu6Var) {
            this.d = uu6Var;
        }

        @Override // com.oplus.aiunit.vision.uu6
        @Nullable
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Float a(nu6<Float> nu6Var) {
            Float f = (Float) this.d.a(nu6Var);
            if (f == null) {
                return null;
            }
            return Float.valueOf(f.floatValue() * 2.55f);
        }
    }

    public ul6(jb1.b bVar, com.oplus.anim.model.layer.a aVar, ql6 ql6Var) {
        this.a = bVar;
        jb1<Integer, Integer> jb1VarA = ql6Var.a().a();
        this.b = jb1VarA;
        jb1VarA.a(this);
        aVar.i(jb1VarA);
        jb1<Float, Float> jb1VarA2 = ql6Var.d().a();
        this.c = jb1VarA2;
        jb1VarA2.a(this);
        aVar.i(jb1VarA2);
        jb1<Float, Float> jb1VarA3 = ql6Var.b().a();
        this.d = jb1VarA3;
        jb1VarA3.a(this);
        aVar.i(jb1VarA3);
        jb1<Float, Float> jb1VarA4 = ql6Var.c().a();
        this.e = jb1VarA4;
        jb1VarA4.a(this);
        aVar.i(jb1VarA4);
        jb1<Float, Float> jb1VarA5 = ql6Var.e().a();
        this.f = jb1VarA5;
        jb1VarA5.a(this);
        aVar.i(jb1VarA5);
    }

    public void a(Paint paint) {
        if (this.g) {
            this.g = false;
            double dFloatValue = this.d.h().floatValue() * 0.017453292519943295d;
            float fFloatValue = this.e.h().floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = this.b.h().intValue();
            paint.setShadowLayer(this.f.h().floatValue(), fSin, fCos, Color.argb(Math.round(this.c.h().floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    public void b(@Nullable uu6<Integer> uu6Var) {
        this.b.n(uu6Var);
    }

    public void c(@Nullable uu6<Float> uu6Var) {
        this.d.n(uu6Var);
    }

    @Override // com.oplus.aiunit.vision.jb1.b
    public void d() {
        this.g = true;
        this.a.d();
    }

    public void e(@Nullable uu6<Float> uu6Var) {
        this.e.n(uu6Var);
    }

    public void f(@Nullable uu6<Float> uu6Var) {
        if (uu6Var == null) {
            this.c.n(null);
        } else {
            this.c.n(new a(uu6Var));
        }
    }

    public void g(@Nullable uu6<Float> uu6Var) {
        this.f.n(uu6Var);
    }
}
