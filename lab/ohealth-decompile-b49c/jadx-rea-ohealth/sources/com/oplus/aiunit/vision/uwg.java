package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.oplus.aiunit.vision.ib1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes9.dex */
public class uwg implements il6, mae, tj8, ib1.b, bla {
    public final Matrix a = new Matrix();
    public final Path b = new Path();
    public final LottieDrawable c;
    public final com.airbnb.lottie.model.layer.a d;
    public final String e;
    public final boolean f;
    public final ib1<Float, Float> g;
    public final ib1<Float, Float> h;
    public final ftn i;
    public u54 j;

    public uwg(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, swg swgVar) {
        this.c = lottieDrawable;
        this.d = aVar;
        this.e = swgVar.c();
        this.f = swgVar.f();
        sy7 sy7VarA = swgVar.b().a();
        this.g = sy7VarA;
        aVar.i(sy7VarA);
        sy7VarA.a(this);
        sy7 sy7VarA2 = swgVar.d().a();
        this.h = sy7VarA2;
        aVar.i(sy7VarA2);
        sy7VarA2.a(this);
        ftn ftnVarB = swgVar.e().b();
        this.i = ftnVarB;
        ftnVarB.a(aVar);
        ftnVarB.b(this);
    }

    @Override // com.oplus.aiunit.vision.il6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        this.j.a(rectF, matrix, z);
    }

    @Override // com.oplus.aiunit.vision.tj8
    public void b(ListIterator<s54> listIterator) {
        if (this.j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.j = new u54(this.c, this.d, "Repeater", this.f, arrayList, null);
    }

    @Override // com.oplus.aiunit.vision.il6
    public void c(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = this.g.h().floatValue();
        float fFloatValue2 = this.h.h().floatValue();
        float fFloatValue3 = this.i.i().h().floatValue() / 100.0f;
        float fFloatValue4 = this.i.e().h().floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.a.set(matrix);
            float f = i2;
            this.a.preConcat(this.i.g(f + fFloatValue2));
            this.j.c(canvas, this.a, (int) (i * fac.i(fFloatValue3, fFloatValue4, f / fFloatValue)));
        }
    }

    @Override // com.oplus.aiunit.vision.ib1.b
    public void d() {
        this.c.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.s54
    public void e(List<s54> list, List<s54> list2) {
        this.j.e(list, list2);
    }

    @Override // com.oplus.aiunit.vision.zka
    public void f(xka xkaVar, int i, List<xka> list, xka xkaVar2) {
        fac.k(xkaVar, i, list, xkaVar2, this);
        for (int i2 = 0; i2 < this.j.j().size(); i2++) {
            s54 s54Var = this.j.j().get(i2);
            if (s54Var instanceof bla) {
                fac.k(xkaVar, i, list, xkaVar2, (bla) s54Var);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.s54
    public String getName() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.mae
    public Path getPath() {
        Path path = this.j.getPath();
        this.b.reset();
        float fFloatValue = this.g.h().floatValue();
        float fFloatValue2 = this.h.h().floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.a.set(this.i.g(i + fFloatValue2));
            this.b.addPath(path, this.a);
        }
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.zka
    public <T> void h(T t, @Nullable y5b<T> y5bVar) {
        if (this.i.c(t, y5bVar)) {
            return;
        }
        if (t == p5b.u) {
            this.g.o(y5bVar);
        } else if (t == p5b.v) {
            this.h.o(y5bVar);
        }
    }
}
