package com.oplus.aiunit.vision;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.ib1;

/* loaded from: classes9.dex */
public class vl6 implements ib1.b {
    public final com.airbnb.lottie.model.layer.a a;
    public final ib1.b b;
    public final ib1<Integer, Integer> c;
    public final sy7 d;
    public final sy7 e;
    public final sy7 f;
    public final sy7 g;
    public float h = Float.NaN;
    public float i = Float.NaN;
    public float j = Float.NaN;
    public int k = 0;
    public final float[] l = new float[9];

    public class a extends y5b<Float> {
        public final /* synthetic */ y5b d;

        public a(y5b y5bVar) {
            this.d = y5bVar;
        }

        @Override // com.oplus.aiunit.vision.y5b
        @Nullable
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Float a(i5b<Float> i5bVar) {
            Float f = (Float) this.d.a(i5bVar);
            if (f == null) {
                return null;
            }
            return Float.valueOf(f.floatValue() * 2.55f);
        }
    }

    public vl6(ib1.b bVar, com.airbnb.lottie.model.layer.a aVar, rl6 rl6Var) {
        this.b = bVar;
        this.a = aVar;
        ib1<Integer, Integer> ib1VarA = rl6Var.a().a();
        this.c = ib1VarA;
        ib1VarA.a(this);
        aVar.i(ib1VarA);
        sy7 sy7VarA = rl6Var.d().a();
        this.d = sy7VarA;
        sy7VarA.a(this);
        aVar.i(sy7VarA);
        sy7 sy7VarA2 = rl6Var.b().a();
        this.e = sy7VarA2;
        sy7VarA2.a(this);
        aVar.i(sy7VarA2);
        sy7 sy7VarA3 = rl6Var.c().a();
        this.f = sy7VarA3;
        sy7VarA3.a(this);
        aVar.i(sy7VarA3);
        sy7 sy7VarA4 = rl6Var.e().a();
        this.g = sy7VarA4;
        sy7VarA4.a(this);
        aVar.i(sy7VarA4);
    }

    public void a(Paint paint, Matrix matrix, int i) {
        float fQ = this.e.q() * 0.017453292f;
        float fFloatValue = this.f.h().floatValue();
        double d = fQ;
        float fSin = ((float) Math.sin(d)) * fFloatValue;
        float fCos = ((float) Math.cos(d + 3.141592653589793d)) * fFloatValue;
        this.a.x.f().getValues(this.l);
        float[] fArr = this.l;
        float f = fArr[0];
        float f2 = fArr[4];
        matrix.getValues(fArr);
        float[] fArr2 = this.l;
        float f3 = fArr2[0] / f;
        float f4 = fSin * f3;
        float f5 = fCos * (fArr2[4] / f2);
        int iIntValue = this.c.h().intValue();
        int iArgb = Color.argb(Math.round((this.d.h().floatValue() * i) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue));
        float fMax = Math.max(this.g.h().floatValue() * f3, Float.MIN_VALUE);
        if (this.h == fMax && this.i == f4 && this.j == f5 && this.k == iArgb) {
            return;
        }
        this.h = fMax;
        this.i = f4;
        this.j = f5;
        this.k = iArgb;
        paint.setShadowLayer(fMax, f4, f5, iArgb);
    }

    public void b(@Nullable y5b<Integer> y5bVar) {
        this.c.o(y5bVar);
    }

    public void c(@Nullable y5b<Float> y5bVar) {
        this.e.o(y5bVar);
    }

    @Override // com.oplus.aiunit.vision.ib1.b
    public void d() {
        this.b.d();
    }

    public void e(@Nullable y5b<Float> y5bVar) {
        this.f.o(y5bVar);
    }

    public void f(@Nullable y5b<Float> y5bVar) {
        if (y5bVar == null) {
            this.d.o(null);
        } else {
            this.d.o(new a(y5bVar));
        }
    }

    public void g(@Nullable y5b<Float> y5bVar) {
        this.g.o(y5bVar);
    }
}
