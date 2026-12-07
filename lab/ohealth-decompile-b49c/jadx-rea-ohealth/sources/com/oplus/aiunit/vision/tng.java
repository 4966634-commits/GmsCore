package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.oplus.aiunit.vision.ib1;
import java.util.List;

/* loaded from: classes9.dex */
public class tng implements ib1.b, bla, mae {
    public final String c;
    public final boolean d;
    public final LottieDrawable e;
    public final ib1<?, PointF> f;
    public final ib1<?, PointF> g;
    public final ib1<?, Float> h;
    public boolean k;
    public final Path a = new Path();
    public final RectF b = new RectF();
    public final oq3 i = new oq3();

    @Nullable
    public ib1<Float, Float> j = null;

    public tng(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, vng vngVar) {
        this.c = vngVar.c();
        this.d = vngVar.f();
        this.e = lottieDrawable;
        ib1<PointF, PointF> ib1VarA = vngVar.d().a();
        this.f = ib1VarA;
        ib1<PointF, PointF> ib1VarA2 = vngVar.e().a();
        this.g = ib1VarA2;
        sy7 sy7VarA = vngVar.b().a();
        this.h = sy7VarA;
        aVar.i(ib1VarA);
        aVar.i(ib1VarA2);
        aVar.i(sy7VarA);
        ib1VarA.a(this);
        ib1VarA2.a(this);
        sy7VarA.a(this);
    }

    private void b() {
        this.k = false;
        this.e.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.ib1.b
    public void d() {
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // com.oplus.aiunit.vision.s54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(List<s54> list, List<s54> list2) {
        for (int i = 0; i < list.size(); i++) {
            s54 s54Var = list.get(i);
            if (s54Var instanceof awn) {
                awn awnVar = (awn) s54Var;
                if (awnVar.j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.i.a(awnVar);
                    awnVar.b(this);
                } else if (s54Var instanceof p6h) {
                    this.j = ((p6h) s54Var).h();
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zka
    public void f(xka xkaVar, int i, List<xka> list, xka xkaVar2) {
        fac.k(xkaVar, i, list, xkaVar2, this);
    }

    @Override // com.oplus.aiunit.vision.s54
    public String getName() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.mae
    public Path getPath() {
        ib1<Float, Float> ib1Var;
        if (this.k) {
            return this.a;
        }
        this.a.reset();
        if (this.d) {
            this.k = true;
            return this.a;
        }
        PointF pointFH = this.g.h();
        float f = pointFH.x / 2.0f;
        float f2 = pointFH.y / 2.0f;
        ib1<?, Float> ib1Var2 = this.h;
        float fQ = ib1Var2 == null ? 0.0f : ((sy7) ib1Var2).q();
        if (fQ == 0.0f && (ib1Var = this.j) != null) {
            fQ = Math.min(ib1Var.h().floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (fQ > fMin) {
            fQ = fMin;
        }
        PointF pointFH2 = this.f.h();
        this.a.moveTo(pointFH2.x + f, (pointFH2.y - f2) + fQ);
        this.a.lineTo(pointFH2.x + f, (pointFH2.y + f2) - fQ);
        if (fQ > 0.0f) {
            RectF rectF = this.b;
            float f3 = pointFH2.x;
            float f4 = fQ * 2.0f;
            float f5 = pointFH2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.a.arcTo(this.b, 0.0f, 90.0f, false);
        }
        this.a.lineTo((pointFH2.x - f) + fQ, pointFH2.y + f2);
        if (fQ > 0.0f) {
            RectF rectF2 = this.b;
            float f6 = pointFH2.x;
            float f7 = pointFH2.y;
            float f8 = fQ * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.a.arcTo(this.b, 90.0f, 90.0f, false);
        }
        this.a.lineTo(pointFH2.x - f, (pointFH2.y - f2) + fQ);
        if (fQ > 0.0f) {
            RectF rectF3 = this.b;
            float f9 = pointFH2.x;
            float f10 = pointFH2.y;
            float f11 = fQ * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.a.arcTo(this.b, 180.0f, 90.0f, false);
        }
        this.a.lineTo((pointFH2.x + f) - fQ, pointFH2.y - f2);
        if (fQ > 0.0f) {
            RectF rectF4 = this.b;
            float f12 = pointFH2.x;
            float f13 = fQ * 2.0f;
            float f14 = pointFH2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.a.arcTo(this.b, 270.0f, 90.0f, false);
        }
        this.a.close();
        this.i.b(this.a);
        this.k = true;
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.zka
    public <T> void h(T t, @Nullable y5b<T> y5bVar) {
        if (t == p5b.l) {
            this.g.o(y5bVar);
        } else if (t == p5b.n) {
            this.f.o(y5bVar);
        } else if (t == p5b.m) {
            this.h.o(y5bVar);
        }
    }
}
