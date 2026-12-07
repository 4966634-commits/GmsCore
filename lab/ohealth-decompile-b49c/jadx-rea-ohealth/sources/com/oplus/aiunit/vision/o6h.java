package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.jb1;
import com.oplus.anim.EffectiveAnimationDrawable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class o6h implements i9i, jb1.b {
    public final EffectiveAnimationDrawable a;
    public final String b;
    public final jb1<Float, Float> c;

    @Nullable
    public r8i d;

    public o6h(EffectiveAnimationDrawable effectiveAnimationDrawable, com.oplus.anim.model.layer.a aVar, m6h m6hVar) {
        this.a = effectiveAnimationDrawable;
        this.b = m6hVar.c();
        jb1<Float, Float> jb1VarA = m6hVar.b().a();
        this.c = jb1VarA;
        aVar.i(jb1VarA);
        jb1VarA.a(this);
    }

    public static int b(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }

    public static int g(int i, int i2) {
        return i - (b(i, i2) * i2);
    }

    @Override // com.oplus.aiunit.vision.jb1.b
    public void d() {
        this.a.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.r54
    public void e(List<r54> list, List<r54> list2) {
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    @Override // com.oplus.aiunit.vision.i9i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r8i f(r8i r8iVar) {
        boolean z;
        int i;
        List<xc4> listA = r8iVar.a();
        if (listA.size() > 2) {
            float fFloatValue = this.c.h().floatValue();
            if (fFloatValue != 0.0f) {
                r8i r8iVarI = i(r8iVar);
                r8iVarI.f(r8iVar.b().x, r8iVar.b().y);
                List<xc4> listA2 = r8iVarI.a();
                boolean zD = r8iVar.d();
                int i2 = 0;
                int i3 = 0;
                while (i2 < listA.size()) {
                    xc4 xc4Var = listA.get(i2);
                    xc4 xc4Var2 = listA.get(g(i2 - 1, listA.size()));
                    xc4 xc4Var3 = listA.get(g(i2 - 2, listA.size()));
                    PointF pointFC = (i2 != 0 || zD) ? xc4Var2.c() : r8iVar.b();
                    PointF pointFB = (i2 != 0 || zD) ? xc4Var2.b() : pointFC;
                    PointF pointFA = xc4Var.a();
                    PointF pointFC2 = xc4Var3.c();
                    PointF pointFC3 = xc4Var.c();
                    if (r8iVar.d() || i2 != 0) {
                        z = false;
                    } else {
                        z = true;
                        if (i2 != listA.size() - 1) {
                        }
                    }
                    if (pointFB.equals(pointFC) && pointFA.equals(pointFC) && !z) {
                        float f = pointFC.x;
                        float f2 = f - pointFC2.x;
                        float f3 = pointFC.y;
                        float f4 = f3 - pointFC2.y;
                        float f5 = pointFC3.x - f;
                        float f6 = pointFC3.y - f3;
                        i = i2;
                        float fHypot = (float) Math.hypot(f2, f4);
                        float fHypot2 = (float) Math.hypot(f5, f6);
                        float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                        float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                        float f7 = pointFC.x;
                        float f8 = ((pointFC2.x - f7) * fMin) + f7;
                        float f9 = pointFC.y;
                        float f10 = ((pointFC2.y - f9) * fMin) + f9;
                        float f11 = ((pointFC3.x - f7) * fMin2) + f7;
                        float f12 = ((pointFC3.y - f9) * fMin2) + f9;
                        float f13 = f8 - ((f8 - f7) * 0.5519f);
                        float f14 = f10 - ((f10 - f9) * 0.5519f);
                        float f15 = f11 - ((f11 - f7) * 0.5519f);
                        float f16 = f12 - ((f12 - f9) * 0.5519f);
                        xc4 xc4Var4 = listA2.get(g(i3 - 1, listA2.size()));
                        xc4 xc4Var5 = listA2.get(i3);
                        xc4Var4.e(f8, f10);
                        xc4Var4.f(f8, f10);
                        if (i == 0) {
                            r8iVarI.f(f8, f10);
                        }
                        xc4Var5.d(f13, f14);
                        xc4 xc4Var6 = listA2.get(i3 + 1);
                        xc4Var5.e(f15, f16);
                        xc4Var5.f(f11, f12);
                        xc4Var6.d(f11, f12);
                        i3 += 2;
                    } else {
                        i = i2;
                        xc4 xc4Var7 = listA2.get(g(i3 - 1, listA2.size()));
                        xc4 xc4Var8 = listA2.get(i3);
                        xc4Var7.e(xc4Var2.b().x, xc4Var2.b().y);
                        xc4Var7.f(xc4Var2.c().x, xc4Var2.c().y);
                        xc4Var8.d(xc4Var.a().x, xc4Var.a().y);
                        i3++;
                    }
                    i2 = i + 1;
                }
                return r8iVarI;
            }
        }
        return r8iVar;
    }

    public jb1<Float, Float> h() {
        return this.c;
    }

    @NonNull
    public final r8i i(r8i r8iVar) {
        List<xc4> listA = r8iVar.a();
        boolean zD = r8iVar.d();
        int size = listA.size() - 1;
        int i = 0;
        while (size >= 0) {
            xc4 xc4Var = listA.get(size);
            xc4 xc4Var2 = listA.get(g(size - 1, listA.size()));
            PointF pointFC = (size != 0 || zD) ? xc4Var2.c() : r8iVar.b();
            i = (((size != 0 || zD) ? xc4Var2.b() : pointFC).equals(pointFC) && xc4Var.a().equals(pointFC) && !(!r8iVar.d() && size == 0 && size == listA.size() - 1)) ? i + 2 : i + 1;
            size--;
        }
        r8i r8iVar2 = this.d;
        if (r8iVar2 == null || r8iVar2.a().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new xc4());
            }
            this.d = new r8i(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.d.e(zD);
        return this.d;
    }
}
