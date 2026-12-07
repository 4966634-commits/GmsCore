package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.oplus.aiunit.vision.ib1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class p6h implements j9i, ib1.b {
    public final LottieDrawable a;
    public final String b;
    public final ib1<Float, Float> c;

    @Nullable
    public s8i d;

    public p6h(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, n6h n6hVar) {
        this.a = lottieDrawable;
        this.b = n6hVar.c();
        ib1<Float, Float> ib1VarA = n6hVar.b().a();
        this.c = ib1VarA;
        aVar.i(ib1VarA);
        ib1VarA.a(this);
    }

    public static int b(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }

    public static int f(int i, int i2) {
        return i - (b(i, i2) * i2);
    }

    @Override // com.oplus.aiunit.vision.ib1.b
    public void d() {
        this.a.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.s54
    public void e(List<s54> list, List<s54> list2) {
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    @Override // com.oplus.aiunit.vision.j9i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s8i g(s8i s8iVar) {
        boolean z;
        List<yc4> list;
        s8i s8iVar2;
        List<yc4> listA = s8iVar.a();
        if (listA.size() > 2) {
            float fFloatValue = this.c.h().floatValue();
            if (fFloatValue != 0.0f) {
                s8i s8iVarI = i(s8iVar);
                s8iVarI.f(s8iVar.b().x, s8iVar.b().y);
                List<yc4> listA2 = s8iVarI.a();
                boolean zD = s8iVar.d();
                int i = 0;
                int i2 = 0;
                while (i < listA.size()) {
                    yc4 yc4Var = listA.get(i);
                    yc4 yc4Var2 = listA.get(f(i - 1, listA.size()));
                    yc4 yc4Var3 = listA.get(f(i - 2, listA.size()));
                    PointF pointFC = (i != 0 || zD) ? yc4Var2.c() : s8iVar.b();
                    PointF pointFB = (i != 0 || zD) ? yc4Var2.b() : pointFC;
                    PointF pointFA = yc4Var.a();
                    PointF pointFC2 = yc4Var3.c();
                    PointF pointFC3 = yc4Var.c();
                    if (!s8iVar.d()) {
                        z = true;
                        if (i != 0 && i != listA.size() - 1) {
                            z = false;
                        }
                    }
                    if (pointFB.equals(pointFC) && pointFA.equals(pointFC) && !z) {
                        float f = pointFC.x;
                        float f2 = f - pointFC2.x;
                        float f3 = pointFC.y;
                        float f4 = f3 - pointFC2.y;
                        float f5 = pointFC3.x - f;
                        float f6 = pointFC3.y - f3;
                        list = listA;
                        s8i s8iVar3 = s8iVarI;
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
                        yc4 yc4Var4 = listA2.get(f(i2 - 1, listA2.size()));
                        yc4 yc4Var5 = listA2.get(i2);
                        yc4Var4.e(f8, f10);
                        yc4Var4.f(f8, f10);
                        s8iVar2 = s8iVar3;
                        if (i == 0) {
                            s8iVar2.f(f8, f10);
                        }
                        yc4Var5.d(f13, f14);
                        yc4 yc4Var6 = listA2.get(i2 + 1);
                        yc4Var5.e(f15, f16);
                        yc4Var5.f(f11, f12);
                        yc4Var6.d(f11, f12);
                        i2 += 2;
                    } else {
                        list = listA;
                        s8iVar2 = s8iVarI;
                        yc4 yc4Var7 = listA2.get(f(i2 - 1, listA2.size()));
                        yc4 yc4Var8 = listA2.get(i2);
                        yc4Var7.e(yc4Var2.b().x, yc4Var2.b().y);
                        yc4Var7.f(yc4Var2.c().x, yc4Var2.c().y);
                        yc4Var8.d(yc4Var.a().x, yc4Var.a().y);
                        i2++;
                    }
                    i++;
                    s8iVarI = s8iVar2;
                    listA = list;
                }
                return s8iVarI;
            }
        }
        return s8iVar;
    }

    public ib1<Float, Float> h() {
        return this.c;
    }

    @NonNull
    public final s8i i(s8i s8iVar) {
        List<yc4> listA = s8iVar.a();
        boolean zD = s8iVar.d();
        int size = listA.size() - 1;
        int i = 0;
        while (size >= 0) {
            yc4 yc4Var = listA.get(size);
            yc4 yc4Var2 = listA.get(f(size - 1, listA.size()));
            PointF pointFC = (size != 0 || zD) ? yc4Var2.c() : s8iVar.b();
            i = (((size != 0 || zD) ? yc4Var2.b() : pointFC).equals(pointFC) && yc4Var.a().equals(pointFC) && !(!s8iVar.d() && (size == 0 || size == listA.size() - 1))) ? i + 2 : i + 1;
            size--;
        }
        s8i s8iVar2 = this.d;
        if (s8iVar2 == null || s8iVar2.a().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new yc4());
            }
            this.d = new s8i(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.d.e(zD);
        return this.d;
    }
}
