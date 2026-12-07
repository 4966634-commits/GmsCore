package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.oplus.aiunit.vision.jb1;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.content.PolystarShape;
import com.oplus.anim.model.content.ShapeTrimPath;
import java.util.List;

/* loaded from: classes7.dex */
public class dre implements lae, jb1.b, ala {
    public final String b;
    public final EffectiveAnimationDrawable c;
    public final PolystarShape.Type d;
    public final boolean e;
    public final boolean f;
    public final jb1<?, Float> g;
    public final jb1<?, PointF> h;
    public final jb1<?, Float> i;

    @Nullable
    public final jb1<?, Float> j;
    public final jb1<?, Float> k;

    @Nullable
    public final jb1<?, Float> l;
    public final jb1<?, Float> m;
    public boolean o;
    public final Path a = new Path();
    public final nq3 n = new nq3();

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

    public dre(EffectiveAnimationDrawable effectiveAnimationDrawable, com.oplus.anim.model.layer.a aVar, PolystarShape polystarShape) {
        this.c = effectiveAnimationDrawable;
        this.b = polystarShape.d();
        PolystarShape.Type typeJ = polystarShape.j();
        this.d = typeJ;
        this.e = polystarShape.k();
        this.f = polystarShape.l();
        jb1<Float, Float> jb1VarA = polystarShape.g().a();
        this.g = jb1VarA;
        jb1<PointF, PointF> jb1VarA2 = polystarShape.h().a();
        this.h = jb1VarA2;
        jb1<Float, Float> jb1VarA3 = polystarShape.i().a();
        this.i = jb1VarA3;
        jb1<Float, Float> jb1VarA4 = polystarShape.e().a();
        this.k = jb1VarA4;
        jb1<Float, Float> jb1VarA5 = polystarShape.f().a();
        this.m = jb1VarA5;
        PolystarShape.Type type = PolystarShape.Type.STAR;
        if (typeJ == type) {
            this.j = polystarShape.b().a();
            this.l = polystarShape.c().a();
        } else {
            this.j = null;
            this.l = null;
        }
        aVar.i(jb1VarA);
        aVar.i(jb1VarA2);
        aVar.i(jb1VarA3);
        aVar.i(jb1VarA4);
        aVar.i(jb1VarA5);
        if (typeJ == type) {
            aVar.i(this.j);
            aVar.i(this.l);
        }
        jb1VarA.a(this);
        jb1VarA2.a(this);
        jb1VarA3.a(this);
        jb1VarA4.a(this);
        jb1VarA5.a(this);
        if (typeJ == type) {
            this.j.a(this);
            this.l.a(this);
        }
    }

    private void j() {
        this.o = false;
        this.c.invalidateSelf();
    }

    public final void b() {
        double d;
        int iFloor = (int) Math.floor(this.g.h().floatValue());
        double radians = Math.toRadians((this.i == null ? AudioStats.AUDIO_AMPLITUDE_NONE : r2.h().floatValue()) - 90.0d);
        double d2 = iFloor;
        float fFloatValue = this.m.h().floatValue() / 100.0f;
        float fFloatValue2 = this.k.h().floatValue();
        double d3 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d3);
        float fSin = (float) (Math.sin(radians) * d3);
        this.a.moveTo(fCos, fSin);
        double d4 = (float) (6.283185307179586d / d2);
        double d5 = radians + d4;
        double dCeil = Math.ceil(d2);
        int i = 0;
        while (i < dCeil) {
            float fCos2 = (float) (Math.cos(d5) * d3);
            int i2 = i;
            double d6 = d5;
            float fSin2 = (float) (d3 * Math.sin(d5));
            if (fFloatValue != 0.0f) {
                d = dCeil;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f = fFloatValue2 * fFloatValue * 0.25f;
                this.a.cubicTo(fCos - (f * fCos3), fSin - (f * fSin3), fCos2 + (((float) Math.cos(dAtan22)) * f), fSin2 + (f * ((float) Math.sin(dAtan22))), fCos2, fSin2);
                fCos = fCos2;
                fSin = fSin2;
            } else {
                fSin = fSin2;
                d = dCeil;
                fCos = fCos2;
                this.a.lineTo(fCos, fSin);
            }
            d5 = d6 + d4;
            i = i2 + 1;
            dCeil = d;
        }
        PointF pointFH = this.h.h();
        this.a.offset(pointFH.x, pointFH.y);
        this.a.close();
    }

    @Override // com.oplus.aiunit.vision.jb1.b
    public void d() {
        j();
    }

    @Override // com.oplus.aiunit.vision.r54
    public void e(List<r54> list, List<r54> list2) {
        for (int i = 0; i < list.size(); i++) {
            r54 r54Var = list.get(i);
            if (r54Var instanceof zvn) {
                zvn zvnVar = (zvn) r54Var;
                if (zvnVar.j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.n.a(zvnVar);
                    zvnVar.b(this);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yka
    public <T> void g(T t, @Nullable uu6<T> uu6Var) {
        jb1<?, Float> jb1Var;
        jb1<?, Float> jb1Var2;
        if (t == tt6.w) {
            this.g.n(uu6Var);
            return;
        }
        if (t == tt6.x) {
            this.i.n(uu6Var);
            return;
        }
        if (t == tt6.n) {
            this.h.n(uu6Var);
            return;
        }
        if (t == tt6.y && (jb1Var2 = this.j) != null) {
            jb1Var2.n(uu6Var);
            return;
        }
        if (t == tt6.z) {
            this.k.n(uu6Var);
            return;
        }
        if (t == tt6.A && (jb1Var = this.l) != null) {
            jb1Var.n(uu6Var);
        } else if (t == tt6.B) {
            this.m.n(uu6Var);
        }
    }

    @Override // com.oplus.aiunit.vision.r54
    public String getName() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.lae
    public Path getPath() {
        if (this.o) {
            return this.a;
        }
        this.a.reset();
        if (this.e) {
            this.o = true;
            return this.a;
        }
        int i = a.a[this.d.ordinal()];
        if (i == 1) {
            i();
        } else if (i == 2) {
            b();
        }
        this.a.close();
        this.n.b(this.a);
        this.o = true;
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.yka
    public void h(wka wkaVar, int i, List<wka> list, wka wkaVar2) {
        eac.k(wkaVar, i, list, wkaVar2, this);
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
        float fFloatValue = this.g.h().floatValue();
        double radians = Math.toRadians((this.i == null ? AudioStats.AUDIO_AMPLITUDE_NONE : r2.h().floatValue()) - 90.0d);
        double d4 = fFloatValue;
        float f11 = (float) (6.283185307179586d / d4);
        if (this.f) {
            f11 *= -1.0f;
        }
        float f12 = f11 / 2.0f;
        float f13 = fFloatValue - ((int) fFloatValue);
        int i3 = (f13 > 0.0f ? 1 : (f13 == 0.0f ? 0 : -1));
        if (i3 != 0) {
            radians += (1.0f - f13) * f12;
        }
        float fFloatValue2 = this.k.h().floatValue();
        float fFloatValue3 = this.j.h().floatValue();
        jb1<?, Float> jb1Var = this.l;
        float fFloatValue4 = jb1Var != null ? jb1Var.h().floatValue() / 100.0f : 0.0f;
        jb1<?, Float> jb1Var2 = this.m;
        float fFloatValue5 = jb1Var2 != null ? jb1Var2.h().floatValue() / 100.0f : 0.0f;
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
                PointF pointFH = this.h.h();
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
