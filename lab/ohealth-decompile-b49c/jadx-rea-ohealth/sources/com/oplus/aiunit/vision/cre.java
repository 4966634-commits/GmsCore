package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.oplus.aiunit.vision.ib1;
import java.util.List;

/* loaded from: classes9.dex */
public class cre implements mae, ib1.b, bla {
    public final String e;
    public final LottieDrawable f;
    public final PolystarShape.Type g;
    public final boolean h;
    public final boolean i;
    public final ib1<?, Float> j;
    public final ib1<?, PointF> k;
    public final ib1<?, Float> l;

    @Nullable
    public final ib1<?, Float> m;
    public final ib1<?, Float> n;

    @Nullable
    public final ib1<?, Float> o;
    public final ib1<?, Float> p;
    public boolean r;
    public final Path a = new Path();
    public final Path b = new Path();
    public final PathMeasure c = new PathMeasure();
    public final float[] d = new float[2];
    public final oq3 q = new oq3();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            a = iArr;
            try {
                iArr[PolystarShape.Type.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[PolystarShape.Type.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public cre(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, PolystarShape polystarShape) {
        this.f = lottieDrawable;
        this.e = polystarShape.d();
        PolystarShape.Type typeJ = polystarShape.j();
        this.g = typeJ;
        this.h = polystarShape.k();
        this.i = polystarShape.l();
        sy7 sy7VarA = polystarShape.g().a();
        this.j = sy7VarA;
        ib1<PointF, PointF> ib1VarA = polystarShape.h().a();
        this.k = ib1VarA;
        sy7 sy7VarA2 = polystarShape.i().a();
        this.l = sy7VarA2;
        sy7 sy7VarA3 = polystarShape.e().a();
        this.n = sy7VarA3;
        sy7 sy7VarA4 = polystarShape.f().a();
        this.p = sy7VarA4;
        PolystarShape.Type type = PolystarShape.Type.STAR;
        if (typeJ == type) {
            this.m = polystarShape.b().a();
            this.o = polystarShape.c().a();
        } else {
            this.m = null;
            this.o = null;
        }
        aVar.i(sy7VarA);
        aVar.i(ib1VarA);
        aVar.i(sy7VarA2);
        aVar.i(sy7VarA3);
        aVar.i(sy7VarA4);
        if (typeJ == type) {
            aVar.i(this.m);
            aVar.i(this.o);
        }
        sy7VarA.a(this);
        ib1VarA.a(this);
        sy7VarA2.a(this);
        sy7VarA3.a(this);
        sy7VarA4.a(this);
        if (typeJ == type) {
            this.m.a(this);
            this.o.a(this);
        }
    }

    private void j() {
        this.r = false;
        this.f.invalidateSelf();
    }

    public final void b() {
        double d;
        float f;
        float f2;
        float f3;
        int iFloor = (int) Math.floor(this.j.h().floatValue());
        double radians = Math.toRadians((this.l == null ? AudioStats.AUDIO_AMPLITUDE_NONE : r2.h().floatValue()) - 90.0d);
        double d2 = iFloor;
        float fFloatValue = this.p.h().floatValue() / 100.0f;
        float fFloatValue2 = this.n.h().floatValue();
        double d3 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d3);
        float fSin = (float) (Math.sin(radians) * d3);
        this.a.moveTo(fCos, fSin);
        double d4 = (float) (6.283185307179586d / d2);
        double dCeil = Math.ceil(d2);
        double d5 = radians + d4;
        int i = 0;
        while (true) {
            double d6 = i;
            if (d6 >= dCeil) {
                PointF pointFH = this.k.h();
                this.a.offset(pointFH.x, pointFH.y);
                this.a.close();
                return;
            }
            float fCos2 = (float) (d3 * Math.cos(d5));
            float fSin2 = (float) (Math.sin(d5) * d3);
            if (fFloatValue != 0.0f) {
                d = dCeil;
                f = fFloatValue;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f4 = fFloatValue2 * f * 0.25f;
                float f5 = f4 * fCos3;
                float f6 = f4 * fSin3;
                float fCos4 = ((float) Math.cos(dAtan22)) * f4;
                float fSin4 = f4 * ((float) Math.sin(dAtan22));
                if (d6 == d - 1.0d) {
                    this.b.reset();
                    this.b.moveTo(fCos, fSin);
                    float f7 = fCos - f5;
                    float f8 = fSin - f6;
                    float f9 = fCos2 + fCos4;
                    float f10 = fSin2 + fSin4;
                    f2 = fCos2;
                    f3 = fSin2;
                    this.b.cubicTo(f7, f8, f9, f10, f2, f3);
                    this.c.setPath(this.b, false);
                    PathMeasure pathMeasure = this.c;
                    pathMeasure.getPosTan(pathMeasure.getLength() * 0.9999f, this.d, null);
                    Path path = this.a;
                    float[] fArr = this.d;
                    path.cubicTo(f7, f8, f9, f10, fArr[0], fArr[1]);
                } else {
                    f2 = fCos2;
                    f3 = fSin2;
                    this.a.cubicTo(fCos - f5, fSin - f6, f2 + fCos4, f3 + fSin4, f2, f3);
                }
                fCos = f2;
                fSin = f3;
            } else {
                fCos = fCos2;
                fSin = fSin2;
                d = dCeil;
                f = fFloatValue;
                if (d6 == d - 1.0d) {
                    i++;
                    dCeil = d;
                    fFloatValue = f;
                } else {
                    this.a.lineTo(fCos, fSin);
                }
            }
            d5 += d4;
            i++;
            dCeil = d;
            fFloatValue = f;
        }
    }

    @Override // com.oplus.aiunit.vision.ib1.b
    public void d() {
        j();
    }

    @Override // com.oplus.aiunit.vision.s54
    public void e(List<s54> list, List<s54> list2) {
        for (int i = 0; i < list.size(); i++) {
            s54 s54Var = list.get(i);
            if (s54Var instanceof awn) {
                awn awnVar = (awn) s54Var;
                if (awnVar.j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.q.a(awnVar);
                    awnVar.b(this);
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
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.mae
    public Path getPath() {
        if (this.r) {
            return this.a;
        }
        this.a.reset();
        if (this.h) {
            this.r = true;
            return this.a;
        }
        int i = a.a[this.g.ordinal()];
        if (i == 1) {
            i();
        } else if (i == 2) {
            b();
        }
        this.a.close();
        this.q.b(this.a);
        this.r = true;
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.zka
    public <T> void h(T t, @Nullable y5b<T> y5bVar) {
        ib1<?, Float> ib1Var;
        ib1<?, Float> ib1Var2;
        if (t == p5b.w) {
            this.j.o(y5bVar);
            return;
        }
        if (t == p5b.x) {
            this.l.o(y5bVar);
            return;
        }
        if (t == p5b.n) {
            this.k.o(y5bVar);
            return;
        }
        if (t == p5b.y && (ib1Var2 = this.m) != null) {
            ib1Var2.o(y5bVar);
            return;
        }
        if (t == p5b.z) {
            this.n.o(y5bVar);
            return;
        }
        if (t == p5b.A && (ib1Var = this.o) != null) {
            ib1Var.o(y5bVar);
        } else if (t == p5b.B) {
            this.p.o(y5bVar);
        }
    }

    public final void i() {
        float f;
        float f2;
        int i;
        float fCos;
        float fSin;
        float f3;
        float f4;
        double d;
        float f5;
        int i2;
        float f6;
        double d2;
        float f7;
        float f8;
        double d3;
        float f9;
        float f10;
        float fFloatValue = this.j.h().floatValue();
        double radians = Math.toRadians((this.l == null ? AudioStats.AUDIO_AMPLITUDE_NONE : r2.h().floatValue()) - 90.0d);
        double d4 = fFloatValue;
        float f11 = (float) (6.283185307179586d / d4);
        if (this.i) {
            f11 *= -1.0f;
        }
        float f12 = f11 / 2.0f;
        float f13 = fFloatValue - ((int) fFloatValue);
        int i3 = (f13 > 0.0f ? 1 : (f13 == 0.0f ? 0 : -1));
        if (i3 != 0) {
            radians += (1.0f - f13) * f12;
        }
        float fFloatValue2 = this.n.h().floatValue();
        float fFloatValue3 = this.m.h().floatValue();
        ib1<?, Float> ib1Var = this.o;
        float fFloatValue4 = ib1Var != null ? ib1Var.h().floatValue() / 100.0f : 0.0f;
        ib1<?, Float> ib1Var2 = this.p;
        float fFloatValue5 = ib1Var2 != null ? ib1Var2.h().floatValue() / 100.0f : 0.0f;
        if (i3 != 0) {
            f5 = ((fFloatValue2 - fFloatValue3) * f13) + fFloatValue3;
            f2 = 0.0f;
            i = i3;
            double d5 = f5;
            f = 2.0f;
            float fCos2 = (float) (d5 * Math.cos(radians));
            fSin = (float) (d5 * Math.sin(radians));
            this.a.moveTo(fCos2, fSin);
            d = radians + ((f11 * f13) / 2.0f);
            f3 = f13;
            fCos = fCos2;
            f4 = f12;
        } else {
            f = 2.0f;
            f2 = 0.0f;
            i = i3;
            double d6 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d6);
            fSin = (float) (d6 * Math.sin(radians));
            this.a.moveTo(fCos, fSin);
            f3 = f13;
            f4 = f12;
            d = radians + f4;
            f5 = 0.0f;
        }
        double dCeil = Math.ceil(d4) * 2.0d;
        int i4 = 0;
        boolean z = false;
        double d7 = d;
        float f14 = fSin;
        float f15 = fCos;
        double d8 = d7;
        while (true) {
            double d9 = i4;
            if (d9 >= dCeil) {
                PointF pointFH = this.k.h();
                this.a.offset(pointFH.x, pointFH.y);
                this.a.close();
                return;
            }
            float f16 = z ? fFloatValue2 : fFloatValue3;
            if (f5 == f2 || d9 != dCeil - 2.0d) {
                i2 = i4;
                f6 = f4;
            } else {
                i2 = i4;
                f6 = (f11 * f3) / f;
            }
            if (f5 == f2 || d9 != dCeil - 1.0d) {
                d2 = d9;
                f7 = f16;
            } else {
                d2 = d9;
                f7 = f5;
            }
            double d10 = f7;
            float fCos3 = (float) (d10 * Math.cos(d8));
            float f17 = f11;
            float fSin2 = (float) (d10 * Math.sin(d8));
            if (fFloatValue4 == f2 && fFloatValue5 == f2) {
                this.a.lineTo(fCos3, fSin2);
                f10 = fCos3;
                f9 = fSin2;
                f8 = f4;
                d3 = d8;
            } else {
                f8 = f4;
                d3 = d8;
                double dAtan2 = (float) (Math.atan2(f14, f15) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f18 = f15;
                float f19 = f14;
                f9 = fSin2;
                double dAtan22 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan22);
                float fSin4 = (float) Math.sin(dAtan22);
                float f20 = z ? fFloatValue4 : fFloatValue5;
                float f21 = z ? fFloatValue5 : fFloatValue4;
                float f22 = (z ? fFloatValue3 : fFloatValue2) * f20 * 0.47829f;
                float f23 = fCos4 * f22;
                float f24 = f22 * fSin3;
                float f25 = (z ? fFloatValue2 : fFloatValue3) * f21 * 0.47829f;
                float f26 = fCos5 * f25;
                float f27 = f25 * fSin4;
                if (i != 0) {
                    if (i2 == 0) {
                        f23 *= f3;
                        f24 *= f3;
                    } else if (d2 == dCeil - 1.0d) {
                        f26 *= f3;
                        f27 *= f3;
                    }
                }
                f10 = fCos3;
                this.a.cubicTo(f18 - f23, f19 - f24, fCos3 + f26, f9 + f27, f10, f9);
            }
            d8 = d3 + f6;
            z = !z;
            i4 = i2 + 1;
            f4 = f8;
            f15 = f10;
            f14 = f9;
            f11 = f17;
        }
    }
}
