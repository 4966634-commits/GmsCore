package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.jb1;
import com.oplus.anim.EffectiveAnimationDrawable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes7.dex */
public class twg implements hl6, lae, sj8, jb1.b, ala {
    public final Matrix a = new Matrix();
    public final Path b = new Path();
    public final EffectiveAnimationDrawable c;
    public final com.oplus.anim.model.layer.a d;
    public final String e;
    public final boolean f;
    public final jb1<Float, Float> g;
    public final jb1<Float, Float> h;
    public final etn i;
    public t54 j;

    public twg(EffectiveAnimationDrawable effectiveAnimationDrawable, com.oplus.anim.model.layer.a aVar, rwg rwgVar) {
        this.c = effectiveAnimationDrawable;
        this.d = aVar;
        this.e = rwgVar.c();
        this.f = rwgVar.f();
        jb1<Float, Float> jb1VarA = rwgVar.b().a();
        this.g = jb1VarA;
        aVar.i(jb1VarA);
        jb1VarA.a(this);
        jb1<Float, Float> jb1VarA2 = rwgVar.d().a();
        this.h = jb1VarA2;
        aVar.i(jb1VarA2);
        jb1VarA2.a(this);
        etn etnVarB = rwgVar.e().b();
        this.i = etnVarB;
        etnVarB.a(aVar);
        etnVarB.b(this);
    }

    @Override // com.oplus.aiunit.vision.hl6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        this.j.a(rectF, matrix, z);
    }

    @Override // com.oplus.aiunit.vision.sj8
    public void b(ListIterator<r54> listIterator) {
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
        this.j = new t54(this.c, this.d, "Repeater", this.f, arrayList, null);
    }

    @Override // com.oplus.aiunit.vision.hl6
    public void c(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = this.g.h().floatValue();
        float fFloatValue2 = this.h.h().floatValue();
        float fFloatValue3 = this.i.i().h().floatValue() / 100.0f;
        float fFloatValue4 = this.i.e().h().floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.a.set(matrix);
            float f = i2;
            this.a.preConcat(this.i.g(f + fFloatValue2));
            this.j.c(canvas, this.a, (int) (i * eac.i(fFloatValue3, fFloatValue4, f / fFloatValue)));
        }
    }

    @Override // com.oplus.aiunit.vision.jb1.b
    public void d() {
        this.c.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.r54
    public void e(List<r54> list, List<r54> list2) {
        this.j.e(list, list2);
    }

    @Override // com.oplus.aiunit.vision.yka
    public <T> void g(T t, @Nullable uu6<T> uu6Var) {
        if (this.i.c(t, uu6Var)) {
            return;
        }
        if (t == tt6.u) {
            this.g.n(uu6Var);
        } else if (t == tt6.v) {
            this.h.n(uu6Var);
        }
    }

    @Override // com.oplus.aiunit.vision.r54
    public String getName() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.lae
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

    @Override // com.oplus.aiunit.vision.yka
    public void h(wka wkaVar, int i, List<wka> list, wka wkaVar2) {
        eac.k(wkaVar, i, list, wkaVar2, this);
        for (int i2 = 0; i2 < this.j.j().size(); i2++) {
            r54 r54Var = this.j.j().get(i2);
            if (r54Var instanceof ala) {
                eac.k(wkaVar, i, list, wkaVar2, (ala) r54Var);
            }
        }
    }
}
