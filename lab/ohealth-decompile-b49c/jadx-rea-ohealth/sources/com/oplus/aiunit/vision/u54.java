package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.oplus.aiunit.vision.ib1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class u54 implements il6, mae, ib1.b, zka {
    public final Paint a;
    public final RectF b;
    public final Matrix c;
    public final Path d;
    public final RectF e;
    public final String f;
    public final boolean g;
    public final List<s54> h;
    public final LottieDrawable i;

    @Nullable
    public List<mae> j;

    @Nullable
    public ftn k;

    public u54(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, a9i a9iVar, x3b x3bVar) {
        this(lottieDrawable, aVar, a9iVar.c(), a9iVar.d(), b(lottieDrawable, x3bVar, aVar, a9iVar.b()), i(a9iVar.b()));
    }

    public static List<s54> b(LottieDrawable lottieDrawable, x3b x3bVar, com.airbnb.lottie.model.layer.a aVar, List<r64> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            s54 s54VarA = list.get(i).a(lottieDrawable, x3bVar, aVar);
            if (s54VarA != null) {
                arrayList.add(s54VarA);
            }
        }
        return arrayList;
    }

    @Nullable
    public static ie0 i(List<r64> list) {
        for (int i = 0; i < list.size(); i++) {
            r64 r64Var = list.get(i);
            if (r64Var instanceof ie0) {
                return (ie0) r64Var;
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.il6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        this.c.set(matrix);
        ftn ftnVar = this.k;
        if (ftnVar != null) {
            this.c.preConcat(ftnVar.f());
        }
        this.e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.h.size() - 1; size >= 0; size--) {
            s54 s54Var = this.h.get(size);
            if (s54Var instanceof il6) {
                ((il6) s54Var).a(this.e, this.c, z);
                rectF.union(this.e);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.il6
    public void c(Canvas canvas, Matrix matrix, int i) {
        if (this.g) {
            return;
        }
        this.c.set(matrix);
        ftn ftnVar = this.k;
        if (ftnVar != null) {
            this.c.preConcat(ftnVar.f());
            i = (int) (((((this.k.h() == null ? 100 : this.k.h().h().intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        boolean z = this.i.i0() && m() && i != 255;
        if (z) {
            this.b.set(0.0f, 0.0f, 0.0f, 0.0f);
            a(this.b, this.c, true);
            this.a.setAlpha(i);
            t9o.n(canvas, this.b, this.a);
        }
        if (z) {
            i = 255;
        }
        for (int size = this.h.size() - 1; size >= 0; size--) {
            s54 s54Var = this.h.get(size);
            if (s54Var instanceof il6) {
                ((il6) s54Var).c(canvas, this.c, i);
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    @Override // com.oplus.aiunit.vision.ib1.b
    public void d() {
        this.i.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.s54
    public void e(List<s54> list, List<s54> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.h.size());
        arrayList.addAll(list);
        for (int size = this.h.size() - 1; size >= 0; size--) {
            s54 s54Var = this.h.get(size);
            s54Var.e(arrayList, this.h.subList(0, size));
            arrayList.add(s54Var);
        }
    }

    @Override // com.oplus.aiunit.vision.zka
    public void f(xka xkaVar, int i, List<xka> list, xka xkaVar2) {
        if (xkaVar.g(getName(), i) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                xkaVar2 = xkaVar2.a(getName());
                if (xkaVar.c(getName(), i)) {
                    list.add(xkaVar2.i(this));
                }
            }
            if (xkaVar.h(getName(), i)) {
                int iE = i + xkaVar.e(getName(), i);
                for (int i2 = 0; i2 < this.h.size(); i2++) {
                    s54 s54Var = this.h.get(i2);
                    if (s54Var instanceof zka) {
                        ((zka) s54Var).f(xkaVar, iE, list, xkaVar2);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.s54
    public String getName() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.mae
    public Path getPath() {
        this.c.reset();
        ftn ftnVar = this.k;
        if (ftnVar != null) {
            this.c.set(ftnVar.f());
        }
        this.d.reset();
        if (this.g) {
            return this.d;
        }
        for (int size = this.h.size() - 1; size >= 0; size--) {
            s54 s54Var = this.h.get(size);
            if (s54Var instanceof mae) {
                this.d.addPath(((mae) s54Var).getPath(), this.c);
            }
        }
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.zka
    public <T> void h(T t, @Nullable y5b<T> y5bVar) {
        ftn ftnVar = this.k;
        if (ftnVar != null) {
            ftnVar.c(t, y5bVar);
        }
    }

    public List<s54> j() {
        return this.h;
    }

    public List<mae> k() {
        if (this.j == null) {
            this.j = new ArrayList();
            for (int i = 0; i < this.h.size(); i++) {
                s54 s54Var = this.h.get(i);
                if (s54Var instanceof mae) {
                    this.j.add((mae) s54Var);
                }
            }
        }
        return this.j;
    }

    public Matrix l() {
        ftn ftnVar = this.k;
        if (ftnVar != null) {
            return ftnVar.f();
        }
        this.c.reset();
        return this.c;
    }

    public final boolean m() {
        int i = 0;
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            if ((this.h.get(i2) instanceof il6) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public u54(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, String str, boolean z, List<s54> list, @Nullable ie0 ie0Var) {
        this.a = new upa();
        this.b = new RectF();
        this.c = new Matrix();
        this.d = new Path();
        this.e = new RectF();
        this.f = str;
        this.i = lottieDrawable;
        this.g = z;
        this.h = list;
        if (ie0Var != null) {
            ftn ftnVarB = ie0Var.b();
            this.k = ftnVarB;
            ftnVarB.a(aVar);
            this.k.b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            s54 s54Var = list.get(size);
            if (s54Var instanceof tj8) {
                arrayList.add((tj8) s54Var);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((tj8) arrayList.get(size2)).b(list.listIterator(list.size()));
        }
    }
}
