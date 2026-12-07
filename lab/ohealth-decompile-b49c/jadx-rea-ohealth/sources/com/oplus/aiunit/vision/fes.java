package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzhx;
import com.google.android.gms.internal.measurement.zzir;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class fes {
    public static final rhs<?, ?> a = new com.google.android.gms.internal.measurement.y1();

    public static int A(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzir.i(i, 0L);
    }

    public static int B(List<?> list) {
        return list.size() << 3;
    }

    public static void C(int i, List<Integer> list, kks kksVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.x(i, list, z);
    }

    public static int D(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return E(list) + (size * zzir.k0(i));
    }

    public static int E(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof j4s)) {
            int iT = 0;
            while (i < size) {
                iT += zzir.T(list.get(i).intValue());
                i++;
            }
            return iT;
        }
        j4s j4sVar = (j4s) list;
        int iT2 = 0;
        while (i < size) {
            iT2 += zzir.T(j4sVar.a(i));
            i++;
        }
        return iT2;
    }

    public static void F(int i, List<Long> list, kks kksVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.w(i, list, z);
    }

    public static int G(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return H(list) + (list.size() * zzir.k0(i));
    }

    public static int H(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof r8s)) {
            int iF = 0;
            while (i < size) {
                iF += zzir.F(list.get(i).longValue());
                i++;
            }
            return iF;
        }
        r8s r8sVar = (r8s) list;
        int iF2 = 0;
        while (i < size) {
            iF2 += zzir.F(r8sVar.zzb(i));
            i++;
        }
        return iF2;
    }

    public static void I(int i, List<Float> list, kks kksVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.y(i, list, z);
    }

    public static int J(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return K(list) + (size * zzir.k0(i));
    }

    public static int K(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof j4s)) {
            int iG0 = 0;
            while (i < size) {
                iG0 += zzir.g0(list.get(i).intValue());
                i++;
            }
            return iG0;
        }
        j4s j4sVar = (j4s) list;
        int iG02 = 0;
        while (i < size) {
            iG02 += zzir.g0(j4sVar.a(i));
            i++;
        }
        return iG02;
    }

    public static void L(int i, List<Integer> list, kks kksVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.d(i, list, z);
    }

    public static int M(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return N(list) + (size * zzir.k0(i));
    }

    public static int N(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof r8s)) {
            int iE0 = 0;
            while (i < size) {
                iE0 += zzir.e0(list.get(i).longValue());
                i++;
            }
            return iE0;
        }
        r8s r8sVar = (r8s) list;
        int iE02 = 0;
        while (i < size) {
            iE02 += zzir.e0(r8sVar.zzb(i));
            i++;
        }
        return iE02;
    }

    public static void O(int i, List<Long> list, kks kksVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.t(i, list, z);
    }

    public static int P(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return Q(list) + (size * zzir.k0(i));
    }

    public static int Q(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof j4s)) {
            int iO0 = 0;
            while (i < size) {
                iO0 += zzir.o0(list.get(i).intValue());
                i++;
            }
            return iO0;
        }
        j4s j4sVar = (j4s) list;
        int iO02 = 0;
        while (i < size) {
            iO02 += zzir.o0(j4sVar.a(i));
            i++;
        }
        return iO02;
    }

    public static void R(int i, List<Integer> list, kks kksVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.s(i, list, z);
    }

    public static int S(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return T(list) + (size * zzir.k0(i));
    }

    public static int T(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof r8s)) {
            int iJ0 = 0;
            while (i < size) {
                iJ0 += zzir.j0(list.get(i).longValue());
                i++;
            }
            return iJ0;
        }
        r8s r8sVar = (r8s) list;
        int iJ02 = 0;
        while (i < size) {
            iJ02 += zzir.j0(r8sVar.zzb(i));
            i++;
        }
        return iJ02;
    }

    public static void U(int i, List<Long> list, kks kksVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.c(i, list, z);
    }

    public static void V(int i, List<Integer> list, kks kksVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.v(i, list, z);
    }

    public static void W(int i, List<Long> list, kks kksVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.b(i, list, z);
    }

    public static void X(int i, List<Integer> list, kks kksVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.B(i, list, z);
    }

    public static void Y(int i, List<Long> list, kks kksVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.e(i, list, z);
    }

    public static int a(int i, Object obj, yds ydsVar) {
        return obj instanceof n6s ? zzir.D(i, (n6s) obj) : zzir.E(i, (jas) obj, ydsVar);
    }

    public static int b(int i, List<zzhx> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iK0 = size * zzir.k0(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iK0 += zzir.q(list.get(i2));
        }
        return iK0;
    }

    public static int c(int i, List<jas> list, yds ydsVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iM += zzir.m(i, list.get(i2), ydsVar);
        }
        return iM;
    }

    public static int d(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzir.o(i, true);
    }

    public static int e(List<?> list) {
        return list.size();
    }

    public static rhs<?, ?> f() {
        return a;
    }

    public static <UT, UB> UB g(Object obj, int i, int i2, UB ub, rhs<UT, UB> rhsVar) {
        if (ub == null) {
            ub = rhsVar.i(obj);
        }
        rhsVar.f(ub, i, i2);
        return ub;
    }

    public static <UT, UB> UB h(Object obj, int i, List<Integer> list, d5s d5sVar, UB ub, rhs<UT, UB> rhsVar) {
        if (d5sVar == null) {
            return ub;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!d5sVar.zza(iIntValue)) {
                    ub = (UB) g(obj, i, iIntValue, ub, rhsVar);
                    it.remove();
                }
            }
            return ub;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = list.get(i3);
            int iIntValue2 = num.intValue();
            if (d5sVar.zza(iIntValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                ub = (UB) g(obj, i, iIntValue2, ub, rhsVar);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return ub;
    }

    public static void i(int i, List<zzhx> list, kks kksVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.F(i, list);
    }

    public static void j(int i, List<?> list, kks kksVar, yds ydsVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.C(i, list, ydsVar);
    }

    public static void k(int i, List<Boolean> list, kks kksVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.h(i, list, z);
    }

    public static <T, FT extends x2s<FT>> void l(t1s<FT> t1sVar, T t, T t2) {
        o2s<T> o2sVarB = t1sVar.b(t2);
        if (o2sVarB.a.isEmpty()) {
            return;
        }
        t1sVar.f(t).h(o2sVarB);
    }

    public static <T> void m(w9s w9sVar, T t, T t2, long j) {
        gis.j(t, j, w9sVar.c(gis.B(t, j), gis.B(t2, j)));
    }

    public static <T, UT, UB> void n(rhs<UT, UB> rhsVar, T t, T t2) {
        rhsVar.j(t, rhsVar.b(rhsVar.k(t), rhsVar.k(t2)));
    }

    public static void o(Class<?> cls) {
        com.google.android.gms.internal.measurement.u1.class.isAssignableFrom(cls);
    }

    public static boolean p(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int q(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iK0 = zzir.k0(i) * size;
        if (!(list instanceof y7s)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                iK0 += obj instanceof zzhx ? zzir.q((zzhx) obj) : zzir.u((String) obj);
                i2++;
            }
            return iK0;
        }
        y7s y7sVar = (y7s) list;
        while (i2 < size) {
            Object objZza = y7sVar.zza(i2);
            iK0 += objZza instanceof zzhx ? zzir.q((zzhx) objZza) : zzir.u((String) objZza);
            i2++;
        }
        return iK0;
    }

    public static int r(int i, List<?> list, yds ydsVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iK0 = zzir.k0(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iK0 += obj instanceof n6s ? zzir.r((n6s) obj) : zzir.t((jas) obj, ydsVar);
        }
        return iK0;
    }

    public static int s(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return t(list) + (size * zzir.k0(i));
    }

    public static int t(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof j4s)) {
            int iE = 0;
            while (i < size) {
                iE += zzir.e(list.get(i).intValue());
                i++;
            }
            return iE;
        }
        j4s j4sVar = (j4s) list;
        int iE2 = 0;
        while (i < size) {
            iE2 += zzir.e(j4sVar.a(i));
            i++;
        }
        return iE2;
    }

    public static void u(int i, List<String> list, kks kksVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.D(i, list);
    }

    public static void v(int i, List<?> list, kks kksVar, yds ydsVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.G(i, list, ydsVar);
    }

    public static void w(int i, List<Double> list, kks kksVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.j(i, list, z);
    }

    public static int x(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzir.A(i, 0);
    }

    public static int y(List<?> list) {
        return list.size() << 2;
    }

    public static void z(int i, List<Integer> list, kks kksVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        kksVar.a(i, list, z);
    }
}
