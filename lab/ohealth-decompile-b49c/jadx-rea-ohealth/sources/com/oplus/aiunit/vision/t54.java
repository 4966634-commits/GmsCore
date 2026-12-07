package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.jb1;
import com.oplus.anim.EffectiveAnimationDrawable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class t54 implements hl6, lae, jb1.b, yka {
    public final Paint a;
    public final RectF b;
    public final Matrix c;
    public final Path d;
    public final RectF e;
    public final String f;
    public final boolean g;
    public final List<r54> h;
    public final EffectiveAnimationDrawable i;

    @Nullable
    public List<lae> j;

    @Nullable
    public etn k;

    public t54(EffectiveAnimationDrawable effectiveAnimationDrawable, com.oplus.anim.model.layer.a aVar, z8i z8iVar, et6 et6Var) {
        this(effectiveAnimationDrawable, aVar, z8iVar.c(), z8iVar.d(), b(effectiveAnimationDrawable, et6Var, aVar, z8iVar.b()), i(z8iVar.b()));
    }

    public static List<r54> b(EffectiveAnimationDrawable effectiveAnimationDrawable, et6 et6Var, com.oplus.anim.model.layer.a aVar, List<q64> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            r54 r54VarA = list.get(i).a(effectiveAnimationDrawable, et6Var, aVar);
            if (r54VarA != null) {
                arrayList.add(r54VarA);
            }
        }
        return arrayList;
    }

    @Nullable
    public static he0 i(List<q64> list) {
        for (int i = 0; i < list.size(); i++) {
            q64 q64Var = list.get(i);
            if (q64Var instanceof he0) {
                return (he0) q64Var;
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.hl6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        this.c.set(matrix);
        etn etnVar = this.k;
        if (etnVar != null) {
            this.c.preConcat(etnVar.f());
        }
        this.e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.h.size() - 1; size >= 0; size--) {
            r54 r54Var = this.h.get(size);
            if (r54Var instanceof hl6) {
                ((hl6) r54Var).a(this.e, this.c, z);
                rectF.union(this.e);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hl6
    public void c(Canvas canvas, Matrix matrix, int i) {
        if (this.g) {
            return;
        }
        this.c.set(matrix);
        etn etnVar = this.k;
        if (etnVar != null) {
            this.c.preConcat(etnVar.f());
            i = (int) (((((this.k.h() == null ? 100 : this.k.h().h().intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        boolean z = this.i.a0() && m() && i != 255;
        if (z) {
            this.b.set(0.0f, 0.0f, 0.0f, 0.0f);
            a(this.b, this.c, true);
            this.a.setAlpha(i);
            fao.o(canvas, this.b, this.a);
        }
        if (z) {
            i = 255;
        }
        for (int size = this.h.size() - 1; size >= 0; size--) {
            r54 r54Var = this.h.get(size);
            if (r54Var instanceof hl6) {
                ((hl6) r54Var).c(canvas, this.c, i);
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    @Override // com.oplus.aiunit.vision.jb1.b
    public void d() {
        this.i.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.r54
    public void e(List<r54> list, List<r54> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.h.size());
        arrayList.addAll(list);
        for (int size = this.h.size() - 1; size >= 0; size--) {
            r54 r54Var = this.h.get(size);
            r54Var.e(arrayList, this.h.subList(0, size));
            arrayList.add(r54Var);
        }
    }

    @Override // com.oplus.aiunit.vision.yka
    public <T> void g(T t, @Nullable uu6<T> uu6Var) {
        etn etnVar = this.k;
        if (etnVar != null) {
            etnVar.c(t, uu6Var);
        }
    }

    @Override // com.oplus.aiunit.vision.r54
    public String getName() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.lae
    public Path getPath() {
        this.c.reset();
        etn etnVar = this.k;
        if (etnVar != null) {
            this.c.set(etnVar.f());
        }
        this.d.reset();
        if (this.g) {
            return this.d;
        }
        for (int size = this.h.size() - 1; size >= 0; size--) {
            r54 r54Var = this.h.get(size);
            if (r54Var instanceof lae) {
                this.d.addPath(((lae) r54Var).getPath(), this.c);
            }
        }
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.yka
    public void h(wka wkaVar, int i, List<wka> list, wka wkaVar2) {
        if (wkaVar.g(getName(), i) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                wkaVar2 = wkaVar2.a(getName());
                if (wkaVar.c(getName(), i)) {
                    list.add(wkaVar2.i(this));
                }
            }
            if (wkaVar.h(getName(), i)) {
                int iE = i + wkaVar.e(getName(), i);
                for (int i2 = 0; i2 < this.h.size(); i2++) {
                    r54 r54Var = this.h.get(i2);
                    if (r54Var instanceof yka) {
                        ((yka) r54Var).h(wkaVar, iE, list, wkaVar2);
                    }
                }
            }
        }
    }

    public List<r54> j() {
        return this.h;
    }

    public List<lae> k() {
        if (this.j == null) {
            this.j = new ArrayList();
            for (int i = 0; i < this.h.size(); i++) {
                r54 r54Var = this.h.get(i);
                if (r54Var instanceof lae) {
                    this.j.add((lae) r54Var);
                }
            }
        }
        return this.j;
    }

    public Matrix l() {
        etn etnVar = this.k;
        if (etnVar != null) {
            return etnVar.f();
        }
        this.c.reset();
        return this.c;
    }

    public final boolean m() {
        int i = 0;
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            if ((this.h.get(i2) instanceof hl6) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public t54(EffectiveAnimationDrawable effectiveAnimationDrawable, com.oplus.anim.model.layer.a aVar, String str, boolean z, List<r54> list, @Nullable he0 he0Var) {
        this.a = new tpa();
        this.b = new RectF();
        this.c = new Matrix();
        this.d = new Path();
        this.e = new RectF();
        this.f = str;
        this.i = effectiveAnimationDrawable;
        this.g = z;
        this.h = list;
        if (he0Var != null) {
            etn etnVarB = he0Var.b();
            this.k = etnVarB;
            etnVarB.a(aVar);
            this.k.b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            r54 r54Var = list.get(size);
            if (r54Var instanceof sj8) {
                arrayList.add((sj8) r54Var);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((sj8) arrayList.get(size2)).b(list.listIterator(list.size()));
        }
    }
}
