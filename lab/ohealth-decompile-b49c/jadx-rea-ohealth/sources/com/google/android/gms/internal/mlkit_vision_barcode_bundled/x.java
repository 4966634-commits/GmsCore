package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.chr;
import com.oplus.aiunit.vision.dnr;
import com.oplus.aiunit.vision.eqr;
import com.oplus.aiunit.vision.g9r;
import com.oplus.aiunit.vision.m8r;
import com.oplus.aiunit.vision.qtr;
import com.oplus.aiunit.vision.xbr;
import com.oplus.aiunit.vision.xir;
import com.oplus.aiunit.vision.ypr;
import com.oplus.aiunit.vision.zjr;
import java.io.IOException;
import java.util.List;

/* loaded from: classes3.dex */
public final class x {
    public static final ypr a;

    static {
        zjr zjrVar = zjr.c;
        a = new y();
    }

    public static void A(int i, List list, qtr qtrVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtrVar.w(i, list, z);
    }

    public static void B(int i, List list, qtr qtrVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtrVar.t(i, list, z);
    }

    public static void C(int i, List list, qtr qtrVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtrVar.z(i, list, z);
    }

    public static void D(int i, List list, qtr qtrVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtrVar.zzy(i, list, z);
    }

    public static void E(int i, List list, qtr qtrVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtrVar.zzA(i, list, z);
    }

    public static void a(int i, List list, qtr qtrVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtrVar.zzC(i, list, z);
    }

    public static void b(int i, List list, qtr qtrVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtrVar.zzE(i, list, z);
    }

    public static void c(int i, List list, qtr qtrVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtrVar.zzJ(i, list, z);
    }

    public static void d(int i, List list, qtr qtrVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtrVar.zzL(i, list, z);
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof xbr)) {
            int iB = 0;
            while (i < size) {
                iB += k.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return iB;
        }
        xbr xbrVar = (xbr) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += k.b(xbrVar.a(i));
            i++;
        }
        return iB2;
    }

    public static int g(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (k.a(i << 3) + 4);
    }

    public static int h(List list) {
        return list.size() * 4;
    }

    public static int i(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (k.a(i << 3) + 8);
    }

    public static int j(List list) {
        return list.size() * 8;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof xbr)) {
            int iB = 0;
            while (i < size) {
                iB += k.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return iB;
        }
        xbr xbrVar = (xbr) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += k.b(xbrVar.a(i));
            i++;
        }
        return iB2;
    }

    public static int l(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof chr)) {
            int iB = 0;
            while (i < size) {
                iB += k.b(((Long) list.get(i)).longValue());
                i++;
            }
            return iB;
        }
        chr chrVar = (chr) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += k.b(chrVar.a(i));
            i++;
        }
        return iB2;
    }

    public static int m(int i, Object obj, dnr dnrVar) {
        int i2 = i << 3;
        if (!(obj instanceof p)) {
            return k.a(i2) + k.B((xir) obj, dnrVar);
        }
        int iA = k.a(i2);
        int iA2 = ((p) obj).a();
        return iA + k.a(iA2) + iA2;
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof xbr)) {
            int iA = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iA += k.a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iA;
        }
        xbr xbrVar = (xbr) list;
        int iA2 = 0;
        while (i < size) {
            int iA3 = xbrVar.a(i);
            iA2 += k.a((iA3 >> 31) ^ (iA3 + iA3));
            i++;
        }
        return iA2;
    }

    public static int o(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof chr)) {
            int iB = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iB += k.b((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iB;
        }
        chr chrVar = (chr) list;
        int iB2 = 0;
        while (i < size) {
            long jA = chrVar.a(i);
            iB2 += k.b((jA >> 63) ^ (jA + jA));
            i++;
        }
        return iB2;
    }

    public static int p(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof xbr)) {
            int iA = 0;
            while (i < size) {
                iA += k.a(((Integer) list.get(i)).intValue());
                i++;
            }
            return iA;
        }
        xbr xbrVar = (xbr) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += k.a(xbrVar.a(i));
            i++;
        }
        return iA2;
    }

    public static int q(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof chr)) {
            int iB = 0;
            while (i < size) {
                iB += k.b(((Long) list.get(i)).longValue());
                i++;
            }
            return iB;
        }
        chr chrVar = (chr) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += k.b(chrVar.a(i));
            i++;
        }
        return iB2;
    }

    public static ypr r() {
        return a;
    }

    public static Object s(Object obj, int i, int i2, Object obj2, ypr yprVar) {
        Object obj3 = obj2;
        if (obj2 == null) {
            o oVar = (o) obj;
            eqr eqrVar = oVar.zzc;
            obj3 = eqrVar;
            if (eqrVar == eqr.c()) {
                eqr eqrVarF = eqr.f();
                oVar.zzc = eqrVarF;
                obj3 = eqrVarF;
            }
        }
        ((eqr) obj3).j(i << 3, Long.valueOf(i2));
        return obj3;
    }

    public static void t(m8r m8rVar, Object obj, Object obj2) {
        g9r g9rVar = ((n) obj2).zzb;
        if (g9rVar.a.isEmpty()) {
            return;
        }
        ((n) obj).C().h(g9rVar);
    }

    public static void u(ypr yprVar, Object obj, Object obj2) {
        o oVar = (o) obj;
        eqr eqrVarE = oVar.zzc;
        eqr eqrVar = ((o) obj2).zzc;
        if (!eqr.c().equals(eqrVar)) {
            if (eqr.c().equals(eqrVarE)) {
                eqrVarE = eqr.e(eqrVarE, eqrVar);
            } else {
                eqrVarE.d(eqrVar);
            }
        }
        oVar.zzc = eqrVarE;
    }

    public static void v(int i, List list, qtr qtrVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtrVar.a(i, list, z);
    }

    public static void w(int i, List list, qtr qtrVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtrVar.d(i, list, z);
    }

    public static void x(int i, List list, qtr qtrVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtrVar.c(i, list, z);
    }

    public static void y(int i, List list, qtr qtrVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtrVar.b(i, list, z);
    }

    public static void z(int i, List list, qtr qtrVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtrVar.e(i, list, z);
    }
}
