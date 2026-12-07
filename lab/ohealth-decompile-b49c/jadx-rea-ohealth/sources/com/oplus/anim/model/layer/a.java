package com.oplus.anim.model.layer;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.by1;
import com.oplus.aiunit.vision.d7n;
import com.oplus.aiunit.vision.et6;
import com.oplus.aiunit.vision.etn;
import com.oplus.aiunit.vision.fao;
import com.oplus.aiunit.vision.g9i;
import com.oplus.aiunit.vision.hl6;
import com.oplus.aiunit.vision.ima;
import com.oplus.aiunit.vision.jb1;
import com.oplus.aiunit.vision.k1a;
import com.oplus.aiunit.vision.lsj;
import com.oplus.aiunit.vision.p2b;
import com.oplus.aiunit.vision.ql6;
import com.oplus.aiunit.vision.r54;
import com.oplus.aiunit.vision.r8i;
import com.oplus.aiunit.vision.ry7;
import com.oplus.aiunit.vision.t9b;
import com.oplus.aiunit.vision.tpa;
import com.oplus.aiunit.vision.uu6;
import com.oplus.aiunit.vision.w2d;
import com.oplus.aiunit.vision.wka;
import com.oplus.aiunit.vision.yka;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.content.Mask;
import com.oplus.anim.model.layer.Layer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class a implements hl6, jb1.b, yka {

    @Nullable
    public Paint A;
    public float B;

    @Nullable
    public BlurMaskFilter C;
    public final Path a = new Path();
    public final Matrix b = new Matrix();
    public final Matrix c = new Matrix();
    public final Paint d = new tpa(1);
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final RectF i;
    public final RectF j;
    public final RectF k;
    public final RectF l;
    public final RectF m;
    public final String n;
    public final Matrix o;
    public final EffectiveAnimationDrawable p;
    public final Layer q;

    @Nullable
    public t9b r;

    @Nullable
    public ry7 s;

    @Nullable
    public a t;

    @Nullable
    public a u;
    public List<a> v;
    public final List<jb1<?, ?>> w;
    public final etn x;
    public boolean y;
    public boolean z;

    /* renamed from: com.oplus.anim.model.layer.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0592a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Mask.MaskMode.values().length];
            b = iArr;
            try {
                iArr[Mask.MaskMode.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[Mask.MaskMode.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[Mask.MaskMode.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Mask.MaskMode.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Layer.LayerType.values().length];
            a = iArr2;
            try {
                iArr2[Layer.LayerType.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Layer.LayerType.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[Layer.LayerType.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[Layer.LayerType.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[Layer.LayerType.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[Layer.LayerType.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[Layer.LayerType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public a(EffectiveAnimationDrawable effectiveAnimationDrawable, Layer layer) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.e = new tpa(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f = new tpa(1, mode2);
        tpa tpaVar = new tpa(1);
        this.g = tpaVar;
        this.h = new tpa(PorterDuff.Mode.CLEAR);
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new RectF();
        this.o = new Matrix();
        this.w = new ArrayList();
        this.y = true;
        this.B = 0.0f;
        this.p = effectiveAnimationDrawable;
        this.q = layer;
        this.n = layer.i() + "#draw";
        if (layer.h() == Layer.MatteType.INVERT) {
            tpaVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            tpaVar.setXfermode(new PorterDuffXfermode(mode));
        }
        etn etnVarB = layer.w().b();
        this.x = etnVarB;
        etnVarB.b(this);
        if (layer.g() != null && !layer.g().isEmpty()) {
            t9b t9bVar = new t9b(layer.g());
            this.r = t9bVar;
            Iterator<jb1<r8i, Path>> it = t9bVar.a().iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            for (jb1<Integer, Integer> jb1Var : this.r.c()) {
                i(jb1Var);
                jb1Var.a(this);
            }
        }
        M();
    }

    @Nullable
    public static a u(b bVar, Layer layer, EffectiveAnimationDrawable effectiveAnimationDrawable, et6 et6Var) {
        switch (C0592a.a[layer.f().ordinal()]) {
            case 1:
                return new g9i(effectiveAnimationDrawable, layer, bVar, et6Var);
            case 2:
                return new b(effectiveAnimationDrawable, layer, et6Var.o(layer.m()), et6Var);
            case 3:
                return new lsj(effectiveAnimationDrawable, layer);
            case 4:
                return new k1a(effectiveAnimationDrawable, layer);
            case 5:
                return new w2d(effectiveAnimationDrawable, layer);
            case 6:
                return new d7n(effectiveAnimationDrawable, layer);
            default:
                p2b.c("Unknown layer type " + layer.f());
                return null;
        }
    }

    public boolean A() {
        return this.t != null;
    }

    public final void B(RectF rectF, Matrix matrix) {
        this.k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (z()) {
            int size = this.r.b().size();
            for (int i = 0; i < size; i++) {
                Mask mask = this.r.b().get(i);
                Path pathH = this.r.a().get(i).h();
                if (pathH != null) {
                    this.a.set(pathH);
                    this.a.transform(matrix);
                    int i2 = C0592a.b[mask.a().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        return;
                    }
                    if ((i2 == 3 || i2 == 4) && mask.d()) {
                        return;
                    }
                    this.a.computeBounds(this.m, false);
                    if (i == 0) {
                        this.k.set(this.m);
                    } else {
                        RectF rectF2 = this.k;
                        rectF2.set(Math.min(rectF2.left, this.m.left), Math.min(this.k.top, this.m.top), Math.max(this.k.right, this.m.right), Math.max(this.k.bottom, this.m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public final void C(RectF rectF, Matrix matrix) {
        if (A() && this.q.h() != Layer.MatteType.INVERT) {
            this.l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.t.a(this.l, matrix, true);
            if (rectF.intersect(this.l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public final void D() {
        this.p.invalidateSelf();
    }

    public final void E(float f) {
        this.p.F().n().a(this.q.i(), f);
    }

    public void F(jb1<?, ?> jb1Var) {
        this.w.remove(jb1Var);
    }

    public void G(wka wkaVar, int i, List<wka> list, wka wkaVar2) {
    }

    public void H(@Nullable a aVar) {
        this.t = aVar;
    }

    public void I(boolean z) {
        if (z && this.A == null) {
            this.A = new tpa();
        }
        this.z = z;
    }

    public void J(@Nullable a aVar) {
        this.u = aVar;
    }

    public void K(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        this.x.j(f);
        if (this.r != null) {
            for (int i = 0; i < this.r.a().size(); i++) {
                this.r.a().get(i).m(f);
            }
        }
        ry7 ry7Var = this.s;
        if (ry7Var != null) {
            ry7Var.m(f);
        }
        a aVar = this.t;
        if (aVar != null) {
            aVar.K(f);
        }
        for (int i2 = 0; i2 < this.w.size(); i2++) {
            this.w.get(i2).m(f);
        }
    }

    public final void L(boolean z) {
        if (z != this.y) {
            this.y = z;
            D();
        }
    }

    public final void M() {
        if (this.q.e().isEmpty()) {
            L(true);
            return;
        }
        ry7 ry7Var = new ry7(this.q.e());
        this.s = ry7Var;
        ry7Var.l();
        this.s.a(new jb1.b() { // from class: com.oplus.aiunit.vision.kb1
            @Override // com.oplus.aiunit.vision.jb1.b
            public final void d() {
                com.oplus.anim.model.layer.a aVar = this.a;
                aVar.L(aVar.s.p() == 1.0f);
            }
        });
        L(this.s.h().floatValue() == 1.0f);
        i(this.s);
    }

    @Override // com.oplus.aiunit.vision.hl6
    @CallSuper
    public void a(RectF rectF, Matrix matrix, boolean z) {
        this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        r();
        this.o.set(matrix);
        if (z) {
            List<a> list = this.v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.o.preConcat(this.v.get(size).x.f());
                }
            } else {
                a aVar = this.u;
                if (aVar != null) {
                    this.o.preConcat(aVar.x.f());
                }
            }
        }
        this.o.preConcat(this.x.f());
    }

    @Override // com.oplus.aiunit.vision.hl6
    public void c(Canvas canvas, Matrix matrix, int i) {
        Paint paint;
        Integer numH;
        ima.a(this.n);
        if (!this.y || this.q.x()) {
            ima.b(this.n);
            return;
        }
        r();
        ima.a("Layer#parentMatrix");
        this.b.reset();
        this.b.set(matrix);
        for (int size = this.v.size() - 1; size >= 0; size--) {
            this.b.preConcat(this.v.get(size).x.f());
        }
        ima.b("Layer#parentMatrix");
        jb1<?, Integer> jb1VarH = this.x.h();
        int iIntValue = (int) ((((i / 255.0f) * ((jb1VarH == null || (numH = jb1VarH.h()) == null) ? 100 : numH.intValue())) / 100.0f) * 255.0f);
        if (!A() && !z()) {
            this.b.preConcat(this.x.f());
            ima.a("Layer#drawLayer");
            t(canvas, this.b, iIntValue);
            ima.b("Layer#drawLayer");
            E(ima.b(this.n));
            return;
        }
        ima.a("Layer#computeBounds");
        a(this.i, this.b, false);
        C(this.i, matrix);
        this.b.preConcat(this.x.f());
        B(this.i, this.b);
        this.j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.c);
        if (!this.c.isIdentity()) {
            Matrix matrix2 = this.c;
            matrix2.invert(matrix2);
            this.c.mapRect(this.j);
        }
        if (!this.i.intersect(this.j)) {
            this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        ima.b("Layer#computeBounds");
        if (this.i.width() >= 1.0f && this.i.height() >= 1.0f) {
            ima.a("Layer#saveLayer");
            this.d.setAlpha(255);
            fao.o(canvas, this.i, this.d);
            ima.b("Layer#saveLayer");
            s(canvas);
            ima.a("Layer#drawLayer");
            t(canvas, this.b, iIntValue);
            ima.b("Layer#drawLayer");
            if (z()) {
                o(canvas, this.b);
            }
            if (A()) {
                ima.a("Layer#drawMatte");
                ima.a("Layer#saveLayer");
                fao.p(canvas, this.i, this.g, 19);
                ima.b("Layer#saveLayer");
                s(canvas);
                this.t.c(canvas, matrix, iIntValue);
                ima.a("Layer#restoreLayer");
                canvas.restore();
                ima.b("Layer#restoreLayer");
                ima.b("Layer#drawMatte");
            }
            ima.a("Layer#restoreLayer");
            canvas.restore();
            ima.b("Layer#restoreLayer");
        }
        if (this.z && (paint = this.A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.A.setColor(-251901);
            this.A.setStrokeWidth(4.0f);
            canvas.drawRect(this.i, this.A);
            this.A.setStyle(Paint.Style.FILL);
            this.A.setColor(1357638635);
            canvas.drawRect(this.i, this.A);
        }
        E(ima.b(this.n));
    }

    @Override // com.oplus.aiunit.vision.jb1.b
    public void d() {
        D();
    }

    @Override // com.oplus.aiunit.vision.r54
    public void e(List<r54> list, List<r54> list2) {
    }

    @CallSuper
    public <T> void g(T t, @Nullable uu6<T> uu6Var) {
        this.x.c(t, uu6Var);
    }

    @Override // com.oplus.aiunit.vision.r54
    public String getName() {
        return this.q.i();
    }

    @Override // com.oplus.aiunit.vision.yka
    public void h(wka wkaVar, int i, List<wka> list, wka wkaVar2) {
        a aVar = this.t;
        if (aVar != null) {
            wka wkaVarA = wkaVar2.a(aVar.getName());
            if (wkaVar.c(this.t.getName(), i)) {
                list.add(wkaVarA.i(this.t));
            }
            if (wkaVar.h(getName(), i)) {
                this.t.G(wkaVar, wkaVar.e(this.t.getName(), i) + i, list, wkaVarA);
            }
        }
        if (wkaVar.g(getName(), i)) {
            if (!"__container".equals(getName())) {
                wkaVar2 = wkaVar2.a(getName());
                if (wkaVar.c(getName(), i)) {
                    list.add(wkaVar2.i(this));
                }
            }
            if (wkaVar.h(getName(), i)) {
                G(wkaVar, i + wkaVar.e(getName(), i), list, wkaVar2);
            }
        }
    }

    public void i(@Nullable jb1<?, ?> jb1Var) {
        if (jb1Var == null) {
            return;
        }
        this.w.add(jb1Var);
    }

    public final void j(Canvas canvas, Matrix matrix, jb1<r8i, Path> jb1Var, jb1<Integer, Integer> jb1Var2) {
        this.a.set(jb1Var.h());
        this.a.transform(matrix);
        this.d.setAlpha((int) (jb1Var2.h().intValue() * 2.55f));
        canvas.drawPath(this.a, this.d);
    }

    public final void k(Canvas canvas, Matrix matrix, jb1<r8i, Path> jb1Var, jb1<Integer, Integer> jb1Var2) {
        fao.o(canvas, this.i, this.e);
        this.a.set(jb1Var.h());
        this.a.transform(matrix);
        this.d.setAlpha((int) (jb1Var2.h().intValue() * 2.55f));
        canvas.drawPath(this.a, this.d);
        canvas.restore();
    }

    public final void l(Canvas canvas, Matrix matrix, jb1<r8i, Path> jb1Var, jb1<Integer, Integer> jb1Var2) {
        fao.o(canvas, this.i, this.d);
        canvas.drawRect(this.i, this.d);
        this.a.set(jb1Var.h());
        this.a.transform(matrix);
        this.d.setAlpha((int) (jb1Var2.h().intValue() * 2.55f));
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    public final void m(Canvas canvas, Matrix matrix, jb1<r8i, Path> jb1Var, jb1<Integer, Integer> jb1Var2) {
        fao.o(canvas, this.i, this.e);
        canvas.drawRect(this.i, this.d);
        this.f.setAlpha((int) (jb1Var2.h().intValue() * 2.55f));
        this.a.set(jb1Var.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    public final void n(Canvas canvas, Matrix matrix, jb1<r8i, Path> jb1Var, jb1<Integer, Integer> jb1Var2) {
        fao.o(canvas, this.i, this.f);
        canvas.drawRect(this.i, this.d);
        this.f.setAlpha((int) (jb1Var2.h().intValue() * 2.55f));
        this.a.set(jb1Var.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    public final void o(Canvas canvas, Matrix matrix) {
        ima.a("Layer#saveLayer");
        fao.p(canvas, this.i, this.e, 19);
        ima.b("Layer#saveLayer");
        for (int i = 0; i < this.r.b().size(); i++) {
            Mask mask = this.r.b().get(i);
            jb1<r8i, Path> jb1Var = this.r.a().get(i);
            jb1<Integer, Integer> jb1Var2 = this.r.c().get(i);
            int i2 = C0592a.b[mask.a().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == 0) {
                        this.d.setColor(ViewCompat.MEASURED_STATE_MASK);
                        this.d.setAlpha(255);
                        canvas.drawRect(this.i, this.d);
                    }
                    if (mask.d()) {
                        n(canvas, matrix, jb1Var, jb1Var2);
                    } else {
                        p(canvas, matrix, jb1Var);
                    }
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (mask.d()) {
                            l(canvas, matrix, jb1Var, jb1Var2);
                        } else {
                            j(canvas, matrix, jb1Var, jb1Var2);
                        }
                    }
                } else if (mask.d()) {
                    m(canvas, matrix, jb1Var, jb1Var2);
                } else {
                    k(canvas, matrix, jb1Var, jb1Var2);
                }
            } else if (q()) {
                this.d.setAlpha(255);
                canvas.drawRect(this.i, this.d);
            }
        }
        ima.a("Layer#restoreLayer");
        canvas.restore();
        ima.b("Layer#restoreLayer");
    }

    public final void p(Canvas canvas, Matrix matrix, jb1<r8i, Path> jb1Var) {
        this.a.set(jb1Var.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
    }

    public final boolean q() {
        if (this.r.a().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.r.b().size(); i++) {
            if (this.r.b().get(i).a() != Mask.MaskMode.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    public final void r() {
        if (this.v != null) {
            return;
        }
        if (this.u == null) {
            this.v = Collections.EMPTY_LIST;
            return;
        }
        this.v = new ArrayList();
        for (a aVar = this.u; aVar != null; aVar = aVar.u) {
            this.v.add(aVar);
        }
    }

    public final void s(Canvas canvas) {
        ima.a("Layer#clearLayer");
        RectF rectF = this.i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.h);
        ima.b("Layer#clearLayer");
    }

    public abstract void t(Canvas canvas, Matrix matrix, int i);

    @Nullable
    public by1 v() {
        return this.q.a();
    }

    public BlurMaskFilter w(float f) {
        if (this.B == f) {
            return this.C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.C = blurMaskFilter;
        this.B = f;
        return blurMaskFilter;
    }

    @Nullable
    public ql6 x() {
        return this.q.c();
    }

    public Layer y() {
        return this.q;
    }

    public boolean z() {
        t9b t9bVar = this.r;
        return (t9bVar == null || t9bVar.a().isEmpty()) ? false : true;
    }
}
