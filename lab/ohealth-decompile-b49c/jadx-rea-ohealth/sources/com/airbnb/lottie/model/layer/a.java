package com.airbnb.lottie.model.layer;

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
import androidx.core.graphics.PaintCompat;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.Layer;
import com.oplus.aiunit.vision.c7n;
import com.oplus.aiunit.vision.cy1;
import com.oplus.aiunit.vision.ftn;
import com.oplus.aiunit.vision.h9i;
import com.oplus.aiunit.vision.ib1;
import com.oplus.aiunit.vision.il6;
import com.oplus.aiunit.vision.l1a;
import com.oplus.aiunit.vision.msj;
import com.oplus.aiunit.vision.rl6;
import com.oplus.aiunit.vision.s54;
import com.oplus.aiunit.vision.s8i;
import com.oplus.aiunit.vision.sy7;
import com.oplus.aiunit.vision.t2b;
import com.oplus.aiunit.vision.t9o;
import com.oplus.aiunit.vision.u9b;
import com.oplus.aiunit.vision.upa;
import com.oplus.aiunit.vision.vma;
import com.oplus.aiunit.vision.x2d;
import com.oplus.aiunit.vision.x3b;
import com.oplus.aiunit.vision.xka;
import com.oplus.aiunit.vision.y5b;
import com.oplus.aiunit.vision.zka;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class a implements il6, ib1.b, zka {

    @Nullable
    public Paint A;
    public float B;

    @Nullable
    public BlurMaskFilter C;

    @Nullable
    public upa D;
    public final Path a = new Path();
    public final Matrix b = new Matrix();
    public final Matrix c = new Matrix();
    public final Paint d = new upa(1);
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
    public final LottieDrawable p;
    public final Layer q;

    @Nullable
    public u9b r;

    @Nullable
    public sy7 s;

    @Nullable
    public a t;

    @Nullable
    public a u;
    public List<a> v;
    public final List<ib1<?, ?>> w;
    public final ftn x;
    public boolean y;
    public boolean z;

    /* renamed from: com.airbnb.lottie.model.layer.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0147a {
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

    public a(LottieDrawable lottieDrawable, Layer layer) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.e = new upa(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f = new upa(1, mode2);
        upa upaVar = new upa(1);
        this.g = upaVar;
        this.h = new upa(PorterDuff.Mode.CLEAR);
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new RectF();
        this.o = new Matrix();
        this.w = new ArrayList();
        this.y = true;
        this.B = 0.0f;
        this.p = lottieDrawable;
        this.q = layer;
        this.n = layer.j() + "#draw";
        if (layer.i() == Layer.MatteType.INVERT) {
            upaVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            upaVar.setXfermode(new PorterDuffXfermode(mode));
        }
        ftn ftnVarB = layer.x().b();
        this.x = ftnVarB;
        ftnVarB.b(this);
        if (layer.h() != null && !layer.h().isEmpty()) {
            u9b u9bVar = new u9b(layer.h());
            this.r = u9bVar;
            Iterator<ib1<s8i, Path>> it = u9bVar.a().iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            for (ib1<Integer, Integer> ib1Var : this.r.c()) {
                i(ib1Var);
                ib1Var.a(this);
            }
        }
        N();
    }

    @Nullable
    public static a u(b bVar, Layer layer, LottieDrawable lottieDrawable, x3b x3bVar) {
        switch (C0147a.a[layer.g().ordinal()]) {
            case 1:
                return new h9i(lottieDrawable, layer, bVar, x3bVar);
            case 2:
                return new b(lottieDrawable, layer, x3bVar.o(layer.n()), x3bVar);
            case 3:
                return new msj(lottieDrawable, layer);
            case 4:
                return new l1a(lottieDrawable, layer);
            case 5:
                return new x2d(lottieDrawable, layer);
            case 6:
                return new c7n(lottieDrawable, layer);
            default:
                t2b.c("Unknown layer type " + layer.g());
                return null;
        }
    }

    public boolean A() {
        u9b u9bVar = this.r;
        return (u9bVar == null || u9bVar.a().isEmpty()) ? false : true;
    }

    public boolean B() {
        return this.t != null;
    }

    public final void C(RectF rectF, Matrix matrix) {
        this.k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (A()) {
            int size = this.r.b().size();
            for (int i = 0; i < size; i++) {
                Mask mask = this.r.b().get(i);
                Path pathH = this.r.a().get(i).h();
                if (pathH != null) {
                    this.a.set(pathH);
                    this.a.transform(matrix);
                    int i2 = C0147a.b[mask.a().ordinal()];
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

    public final void D(RectF rectF, Matrix matrix) {
        if (B() && this.q.i() != Layer.MatteType.INVERT) {
            this.l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.t.a(this.l, matrix, true);
            if (rectF.intersect(this.l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public final void E() {
        this.p.invalidateSelf();
    }

    public final void F(float f) {
        this.p.M().n().a(this.q.j(), f);
    }

    public void G(ib1<?, ?> ib1Var) {
        this.w.remove(ib1Var);
    }

    public void H(xka xkaVar, int i, List<xka> list, xka xkaVar2) {
    }

    public void I(@Nullable a aVar) {
        this.t = aVar;
    }

    public void J(boolean z) {
        if (z && this.A == null) {
            this.A = new upa();
        }
        this.z = z;
    }

    public void K(@Nullable a aVar) {
        this.u = aVar;
    }

    public void L(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        if (vma.g()) {
            vma.b("BaseLayer#setProgress");
            vma.b("BaseLayer#setProgress.transform");
        }
        this.x.j(f);
        if (vma.g()) {
            vma.c("BaseLayer#setProgress.transform");
        }
        if (this.r != null) {
            if (vma.g()) {
                vma.b("BaseLayer#setProgress.mask");
            }
            for (int i = 0; i < this.r.a().size(); i++) {
                this.r.a().get(i).n(f);
            }
            if (vma.g()) {
                vma.c("BaseLayer#setProgress.mask");
            }
        }
        if (this.s != null) {
            if (vma.g()) {
                vma.b("BaseLayer#setProgress.inout");
            }
            this.s.n(f);
            if (vma.g()) {
                vma.c("BaseLayer#setProgress.inout");
            }
        }
        if (this.t != null) {
            if (vma.g()) {
                vma.b("BaseLayer#setProgress.matte");
            }
            this.t.L(f);
            if (vma.g()) {
                vma.c("BaseLayer#setProgress.matte");
            }
        }
        if (vma.g()) {
            vma.b("BaseLayer#setProgress.animations." + this.w.size());
        }
        for (int i2 = 0; i2 < this.w.size(); i2++) {
            this.w.get(i2).n(f);
        }
        if (vma.g()) {
            vma.c("BaseLayer#setProgress.animations." + this.w.size());
            vma.c("BaseLayer#setProgress");
        }
    }

    public final void M(boolean z) {
        if (z != this.y) {
            this.y = z;
            E();
        }
    }

    public final void N() {
        if (this.q.f().isEmpty()) {
            M(true);
            return;
        }
        sy7 sy7Var = new sy7(this.q.f());
        this.s = sy7Var;
        sy7Var.m();
        this.s.a(new ib1.b() { // from class: com.oplus.aiunit.vision.lb1
            @Override // com.oplus.aiunit.vision.ib1.b
            public final void d() {
                com.airbnb.lottie.model.layer.a aVar = this.a;
                aVar.M(aVar.s.q() == 1.0f);
            }
        });
        M(this.s.h().floatValue() == 1.0f);
        i(this.s);
    }

    @Override // com.oplus.aiunit.vision.il6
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

    @Override // com.oplus.aiunit.vision.il6
    public void c(Canvas canvas, Matrix matrix, int i) {
        Canvas canvas2;
        Paint paint;
        Integer numH;
        vma.b(this.n);
        if (!this.y || this.q.y()) {
            vma.c(this.n);
            return;
        }
        r();
        if (vma.g()) {
            vma.b("Layer#parentMatrix");
        }
        this.b.reset();
        this.b.set(matrix);
        for (int size = this.v.size() - 1; size >= 0; size--) {
            this.b.preConcat(this.v.get(size).x.f());
        }
        if (vma.g()) {
            vma.c("Layer#parentMatrix");
        }
        ib1<?, Integer> ib1VarH = this.x.h();
        int iIntValue = (int) ((((i / 255.0f) * ((ib1VarH == null || (numH = ib1VarH.h()) == null) ? 100 : numH.intValue())) / 100.0f) * 255.0f);
        if (!B() && !A() && v() == LBlendMode.NORMAL) {
            this.b.preConcat(this.x.f());
            if (vma.g()) {
                vma.b("Layer#drawLayer");
            }
            t(canvas, this.b, iIntValue);
            if (vma.g()) {
                vma.c("Layer#drawLayer");
            }
            F(vma.c(this.n));
            return;
        }
        if (vma.g()) {
            vma.b("Layer#computeBounds");
        }
        a(this.i, this.b, false);
        D(this.i, matrix);
        this.b.preConcat(this.x.f());
        C(this.i, this.b);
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
        if (vma.g()) {
            vma.c("Layer#computeBounds");
        }
        if (this.i.width() < 1.0f || this.i.height() < 1.0f) {
            canvas2 = canvas;
        } else {
            if (vma.g()) {
                vma.b("Layer#saveLayer");
            }
            this.d.setAlpha(255);
            PaintCompat.setBlendMode(this.d, v().toNativeBlendMode());
            t9o.n(canvas, this.i, this.d);
            if (vma.g()) {
                vma.c("Layer#saveLayer");
            }
            if (v() != LBlendMode.MULTIPLY) {
                s(canvas);
                canvas2 = canvas;
            } else {
                if (this.D == null) {
                    upa upaVar = new upa();
                    this.D = upaVar;
                    upaVar.setColor(-1);
                }
                RectF rectF = this.i;
                canvas2 = canvas;
                canvas2.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.D);
            }
            if (vma.g()) {
                vma.b("Layer#drawLayer");
            }
            t(canvas2, this.b, iIntValue);
            if (vma.g()) {
                vma.c("Layer#drawLayer");
            }
            if (A()) {
                o(canvas2, this.b);
            }
            if (B()) {
                if (vma.g()) {
                    vma.b("Layer#drawMatte");
                    vma.b("Layer#saveLayer");
                }
                t9o.o(canvas2, this.i, this.g, 19);
                if (vma.g()) {
                    vma.c("Layer#saveLayer");
                }
                s(canvas2);
                this.t.c(canvas2, matrix, iIntValue);
                if (vma.g()) {
                    vma.b("Layer#restoreLayer");
                }
                canvas2.restore();
                if (vma.g()) {
                    vma.c("Layer#restoreLayer");
                    vma.c("Layer#drawMatte");
                }
            }
            if (vma.g()) {
                vma.b("Layer#restoreLayer");
            }
            canvas2.restore();
            if (vma.g()) {
                vma.c("Layer#restoreLayer");
            }
        }
        if (this.z && (paint = this.A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.A.setColor(-251901);
            this.A.setStrokeWidth(4.0f);
            canvas2.drawRect(this.i, this.A);
            this.A.setStyle(Paint.Style.FILL);
            this.A.setColor(1357638635);
            canvas2.drawRect(this.i, this.A);
        }
        F(vma.c(this.n));
    }

    @Override // com.oplus.aiunit.vision.ib1.b
    public void d() {
        E();
    }

    @Override // com.oplus.aiunit.vision.s54
    public void e(List<s54> list, List<s54> list2) {
    }

    @Override // com.oplus.aiunit.vision.zka
    public void f(xka xkaVar, int i, List<xka> list, xka xkaVar2) {
        a aVar = this.t;
        if (aVar != null) {
            xka xkaVarA = xkaVar2.a(aVar.getName());
            if (xkaVar.c(this.t.getName(), i)) {
                list.add(xkaVarA.i(this.t));
            }
            if (xkaVar.h(getName(), i)) {
                this.t.H(xkaVar, xkaVar.e(this.t.getName(), i) + i, list, xkaVarA);
            }
        }
        if (xkaVar.g(getName(), i)) {
            if (!"__container".equals(getName())) {
                xkaVar2 = xkaVar2.a(getName());
                if (xkaVar.c(getName(), i)) {
                    list.add(xkaVar2.i(this));
                }
            }
            if (xkaVar.h(getName(), i)) {
                H(xkaVar, i + xkaVar.e(getName(), i), list, xkaVar2);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.s54
    public String getName() {
        return this.q.j();
    }

    @Override // com.oplus.aiunit.vision.zka
    @CallSuper
    public <T> void h(T t, @Nullable y5b<T> y5bVar) {
        this.x.c(t, y5bVar);
    }

    public void i(@Nullable ib1<?, ?> ib1Var) {
        if (ib1Var == null) {
            return;
        }
        this.w.add(ib1Var);
    }

    public final void j(Canvas canvas, Matrix matrix, ib1<s8i, Path> ib1Var, ib1<Integer, Integer> ib1Var2) {
        this.a.set(ib1Var.h());
        this.a.transform(matrix);
        this.d.setAlpha((int) (ib1Var2.h().intValue() * 2.55f));
        canvas.drawPath(this.a, this.d);
    }

    public final void k(Canvas canvas, Matrix matrix, ib1<s8i, Path> ib1Var, ib1<Integer, Integer> ib1Var2) {
        t9o.n(canvas, this.i, this.e);
        this.a.set(ib1Var.h());
        this.a.transform(matrix);
        this.d.setAlpha((int) (ib1Var2.h().intValue() * 2.55f));
        canvas.drawPath(this.a, this.d);
        canvas.restore();
    }

    public final void l(Canvas canvas, Matrix matrix, ib1<s8i, Path> ib1Var, ib1<Integer, Integer> ib1Var2) {
        t9o.n(canvas, this.i, this.d);
        canvas.drawRect(this.i, this.d);
        this.a.set(ib1Var.h());
        this.a.transform(matrix);
        this.d.setAlpha((int) (ib1Var2.h().intValue() * 2.55f));
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    public final void m(Canvas canvas, Matrix matrix, ib1<s8i, Path> ib1Var, ib1<Integer, Integer> ib1Var2) {
        t9o.n(canvas, this.i, this.e);
        canvas.drawRect(this.i, this.d);
        this.f.setAlpha((int) (ib1Var2.h().intValue() * 2.55f));
        this.a.set(ib1Var.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    public final void n(Canvas canvas, Matrix matrix, ib1<s8i, Path> ib1Var, ib1<Integer, Integer> ib1Var2) {
        t9o.n(canvas, this.i, this.f);
        canvas.drawRect(this.i, this.d);
        this.f.setAlpha((int) (ib1Var2.h().intValue() * 2.55f));
        this.a.set(ib1Var.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    public final void o(Canvas canvas, Matrix matrix) {
        if (vma.g()) {
            vma.b("Layer#saveLayer");
        }
        t9o.o(canvas, this.i, this.e, 19);
        if (vma.g()) {
            vma.c("Layer#saveLayer");
        }
        for (int i = 0; i < this.r.b().size(); i++) {
            Mask mask = this.r.b().get(i);
            ib1<s8i, Path> ib1Var = this.r.a().get(i);
            ib1<Integer, Integer> ib1Var2 = this.r.c().get(i);
            int i2 = C0147a.b[mask.a().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == 0) {
                        this.d.setColor(ViewCompat.MEASURED_STATE_MASK);
                        this.d.setAlpha(255);
                        canvas.drawRect(this.i, this.d);
                    }
                    if (mask.d()) {
                        n(canvas, matrix, ib1Var, ib1Var2);
                    } else {
                        p(canvas, matrix, ib1Var);
                    }
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (mask.d()) {
                            l(canvas, matrix, ib1Var, ib1Var2);
                        } else {
                            j(canvas, matrix, ib1Var, ib1Var2);
                        }
                    }
                } else if (mask.d()) {
                    m(canvas, matrix, ib1Var, ib1Var2);
                } else {
                    k(canvas, matrix, ib1Var, ib1Var2);
                }
            } else if (q()) {
                this.d.setAlpha(255);
                canvas.drawRect(this.i, this.d);
            }
        }
        if (vma.g()) {
            vma.b("Layer#restoreLayer");
        }
        canvas.restore();
        if (vma.g()) {
            vma.c("Layer#restoreLayer");
        }
    }

    public final void p(Canvas canvas, Matrix matrix, ib1<s8i, Path> ib1Var) {
        this.a.set(ib1Var.h());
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
        if (vma.g()) {
            vma.b("Layer#clearLayer");
        }
        RectF rectF = this.i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.h);
        if (vma.g()) {
            vma.c("Layer#clearLayer");
        }
    }

    public abstract void t(Canvas canvas, Matrix matrix, int i);

    public LBlendMode v() {
        return this.q.a();
    }

    @Nullable
    public cy1 w() {
        return this.q.b();
    }

    public BlurMaskFilter x(float f) {
        if (this.B == f) {
            return this.C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.C = blurMaskFilter;
        this.B = f;
        return blurMaskFilter;
    }

    @Nullable
    public rl6 y() {
        return this.q.d();
    }

    public Layer z() {
        return this.q;
    }
}
