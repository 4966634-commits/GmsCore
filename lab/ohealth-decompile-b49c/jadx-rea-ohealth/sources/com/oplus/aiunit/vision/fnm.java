package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;
import androidx.camera.video.AudioStats;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public final class fnm {
    public final dp8 a;
    public dp8 b;
    public List<dp8> c;
    public List<dp8> d;
    public Map<dp8, Double> e;

    public fnm(dp8 dp8Var) {
        this.a = dp8Var;
    }

    public static boolean j(double d, double d2, double d3) {
        return d2 < d3 ? d2 <= d && d <= d3 : d2 <= d || d <= d3;
    }

    public static double k(dp8 dp8Var) {
        double[] dArrJ = yg3.j(dp8Var.h());
        return ((Math.pow(Math.hypot(dArrJ[1], dArrJ[2]), 1.07d) * 0.02d) * Math.cos(Math.toRadians(pib.f(pib.f(Math.toDegrees(Math.atan2(dArrJ[2], dArrJ[1]))) - 50.0d)))) - 0.5d;
    }

    public List<dp8> b(int i, int i2) {
        int iRound = (int) Math.round(this.a.d());
        dp8 dp8Var = e().get(iRound);
        double dG = g(dp8Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(dp8Var);
        double dAbs = AudioStats.AUDIO_AMPLITUDE_NONE;
        double dAbs2 = 0.0d;
        int i3 = 0;
        while (i3 < 360) {
            double dG2 = g(e().get(pib.g(iRound + i3)));
            dAbs2 += Math.abs(dG2 - dG);
            i3++;
            dG = dG2;
        }
        double d = dAbs2 / i2;
        double dG3 = g(dp8Var);
        int i4 = 1;
        while (true) {
            if (arrayList.size() >= i2) {
                break;
            }
            dp8 dp8Var2 = e().get(pib.g(iRound + i4));
            double dG4 = g(dp8Var2);
            dAbs += Math.abs(dG4 - dG3);
            boolean z = dAbs >= ((double) arrayList.size()) * d;
            int i5 = 1;
            while (z && arrayList.size() < i2) {
                arrayList.add(dp8Var2);
                int i6 = i4;
                z = dAbs >= ((double) (arrayList.size() + i5)) * d;
                i5++;
                i4 = i6;
            }
            i4++;
            if (i4 > 360) {
                while (arrayList.size() < i2) {
                    arrayList.add(dp8Var2);
                }
            } else {
                dG3 = dG4;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.a);
        int iFloor = (int) Math.floor((i - 1.0d) / 2.0d);
        for (int i7 = 1; i7 < iFloor + 1; i7++) {
            int size = 0 - i7;
            while (size < 0) {
                size += arrayList.size();
            }
            if (size >= arrayList.size()) {
                size %= arrayList.size();
            }
            arrayList2.add(0, (dp8) arrayList.get(size));
        }
        int i8 = i - iFloor;
        for (int i9 = 1; i9 < i8; i9++) {
            int size2 = i9;
            while (size2 < 0) {
                size2 += arrayList.size();
            }
            if (size2 >= arrayList.size()) {
                size2 %= arrayList.size();
            }
            arrayList2.add((dp8) arrayList.get(size2));
        }
        return arrayList2;
    }

    public final dp8 c() {
        return f().get(0);
    }

    public dp8 d() {
        double d;
        dp8 dp8Var = this.b;
        if (dp8Var != null) {
            return dp8Var;
        }
        double d2 = c().d();
        double dDoubleValue = h().get(c()).doubleValue();
        double d3 = i().d();
        double dDoubleValue2 = h().get(i()).doubleValue() - dDoubleValue;
        boolean zJ = j(this.a.d(), d2, d3);
        double d4 = zJ ? d3 : d2;
        double d5 = zJ ? d2 : d3;
        dp8 dp8Var2 = e().get((int) Math.round(this.a.d()));
        double d6 = 1.0d;
        double dG = 1.0d - g(this.a);
        double d7 = 1000.0d;
        double d8 = 0.0d;
        while (d8 <= 360.0d) {
            double dF = pib.f((d6 * d8) + d4);
            if (j(dF, d4, d5)) {
                d = d6;
                dp8 dp8Var3 = e().get((int) Math.round(dF));
                double dAbs = Math.abs(dG - ((h().get(dp8Var3).doubleValue() - dDoubleValue) / dDoubleValue2));
                if (dAbs < d7) {
                    dp8Var2 = dp8Var3;
                    d7 = dAbs;
                }
            } else {
                d = d6;
            }
            d8 += d;
            d6 = d;
        }
        this.b = dp8Var2;
        return dp8Var2;
    }

    public final List<dp8> e() {
        List<dp8> list = this.d;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (double d = 0.0d; d <= 360.0d; d += 1.0d) {
            arrayList.add(dp8.a(d, this.a.c(), this.a.e()));
        }
        List<dp8> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        this.d = listUnmodifiableList;
        return listUnmodifiableList;
    }

    public final List<dp8> f() {
        List<dp8> list = this.c;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList(e());
        arrayList.add(this.a);
        Collections.sort(arrayList, Comparator.comparing(new Function() { // from class: com.oplus.aiunit.vision.cnm
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.h().get((dp8) obj);
            }
        }, new enm()));
        this.c = arrayList;
        return arrayList;
    }

    public double g(dp8 dp8Var) {
        double dDoubleValue = h().get(i()).doubleValue() - h().get(c()).doubleValue();
        double dDoubleValue2 = h().get(dp8Var).doubleValue() - h().get(c()).doubleValue();
        if (dDoubleValue == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return 0.5d;
        }
        return dDoubleValue2 / dDoubleValue;
    }

    public final Map<dp8, Double> h() {
        Map<dp8, Double> map = this.e;
        if (map != null) {
            return map;
        }
        ArrayList<dp8> arrayList = new ArrayList(e());
        arrayList.add(this.a);
        HashMap map2 = new HashMap();
        for (dp8 dp8Var : arrayList) {
            map2.put(dp8Var, Double.valueOf(k(dp8Var)));
        }
        this.e = map2;
        return map2;
    }

    public final dp8 i() {
        return f().get(f().size() - 1);
    }
}
