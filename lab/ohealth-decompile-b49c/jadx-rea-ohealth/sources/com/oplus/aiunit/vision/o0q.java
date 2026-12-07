package com.oplus.aiunit.vision;

import com.adobe.xmp.XMPException;
import java.util.Iterator;
import okhttp3.HttpUrl;

/* loaded from: classes9.dex */
public class o0q {
    public static void a(n0q n0qVar, String str, String str2) throws XMPException {
        n0q n0qVar2 = new n0q(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, str2, null);
        n0q n0qVar3 = new n0q("xml:lang", str, null);
        n0qVar2.f(n0qVar3);
        if ("x-default".equals(n0qVar3.M())) {
            n0qVar.a(1, n0qVar2);
        } else {
            n0qVar.c(n0qVar2);
        }
    }

    public static Object[] b(n0q n0qVar, String str, String str2) throws XMPException {
        if (!n0qVar.C().j()) {
            throw new XMPException("Localized text array is not alt-text", 102);
        }
        int i = 0;
        n0q n0qVar2 = null;
        if (!n0qVar.N()) {
            return new Object[]{new Integer(0), null};
        }
        Iterator itT = n0qVar.T();
        n0q n0qVar3 = null;
        while (itT.hasNext()) {
            n0q n0qVar4 = (n0q) itT.next();
            if (n0qVar4.C().m()) {
                throw new XMPException("Alt-text array item is not simple", 102);
            }
            if (!n0qVar4.O() || !"xml:lang".equals(n0qVar4.I(1).B())) {
                throw new XMPException("Alt-text array item has no language qualifier", 102);
            }
            String strM = n0qVar4.I(1).M();
            if (str2.equals(strM)) {
                return new Object[]{new Integer(1), n0qVar4};
            }
            if (str != null && strM.startsWith(str)) {
                if (n0qVar2 == null) {
                    n0qVar2 = n0qVar4;
                }
                i++;
            } else if ("x-default".equals(strM)) {
                n0qVar3 = n0qVar4;
            }
        }
        return i == 1 ? new Object[]{new Integer(2), n0qVar2} : i > 1 ? new Object[]{new Integer(3), n0qVar2} : n0qVar3 != null ? new Object[]{new Integer(4), n0qVar3} : new Object[]{new Integer(5), n0qVar.o(1)};
    }

    public static void c(n0q n0qVar) {
        n0q n0qVarH = n0qVar.H();
        if (n0qVar.C().n()) {
            n0qVarH.Y(n0qVar);
        } else {
            n0qVarH.W(n0qVar);
        }
        if (n0qVarH.N() || !n0qVarH.C().o()) {
            return;
        }
        n0qVarH.H().W(n0qVarH);
    }

    public static void d(n0q n0qVar) {
        if (n0qVar.C().k() && n0qVar.N()) {
            Iterator itT = n0qVar.T();
            while (itT.hasNext()) {
                if (((n0q) itT.next()).C().h()) {
                    n0qVar.C().t(true);
                    o(n0qVar);
                    return;
                }
            }
        }
    }

    public static n0q e(n0q n0qVar, String str, boolean z) throws XMPException {
        if (!n0qVar.C().o() && !n0qVar.C().q()) {
            if (!n0qVar.Q()) {
                throw new XMPException("Named children only allowed for schemas and structs", 102);
            }
            if (n0qVar.C().i()) {
                throw new XMPException("Named children not allowed for arrays", 102);
            }
            if (z) {
                n0qVar.C().B(true);
            }
        }
        n0q n0qVarM = n0qVar.m(str);
        if (n0qVarM != null || !z) {
            return n0qVarM;
        }
        n0q n0qVar2 = new n0q(str, new m1f());
        n0qVar2.e0(true);
        n0qVar.c(n0qVar2);
        return n0qVar2;
    }

    public static int f(n0q n0qVar, String str, boolean z) throws XMPException, NumberFormatException {
        try {
            int i = Integer.parseInt(str.substring(1, str.length() - 1));
            if (i < 1) {
                throw new XMPException("Array index must be larger than zero", 102);
            }
            if (z && i == n0qVar.q() + 1) {
                n0q n0qVar2 = new n0q(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, null);
                n0qVar2.e0(true);
                n0qVar.c(n0qVar2);
            }
            return i;
        } catch (NumberFormatException unused) {
            throw new XMPException("Array index not digits.", 102);
        }
    }

    public static n0q g(n0q n0qVar, q0q q0qVar, boolean z, m1f m1fVar) throws XMPException, NumberFormatException {
        n0q n0qVar2;
        if (q0qVar == null || q0qVar.c() == 0) {
            throw new XMPException("Empty XMPPath", 102);
        }
        n0q n0qVarJ = j(n0qVar, q0qVar.b(0).c(), z);
        if (n0qVarJ == null) {
            return null;
        }
        if (n0qVarJ.Q()) {
            n0qVarJ.e0(false);
            n0qVar2 = n0qVarJ;
        } else {
            n0qVar2 = null;
        }
        for (int i = 1; i < q0qVar.c(); i++) {
            try {
                n0qVarJ = k(n0qVarJ, q0qVar.b(i), z);
                if (n0qVarJ == null) {
                    if (z) {
                        c(n0qVar2);
                    }
                    return null;
                }
                if (n0qVarJ.Q()) {
                    n0qVarJ.e0(false);
                    if (i == 1 && q0qVar.b(i).d() && q0qVar.b(i).a() != 0) {
                        n0qVarJ.C().f(q0qVar.b(i).a(), true);
                    } else if (i < q0qVar.c() - 1 && q0qVar.b(i).b() == 1 && !n0qVarJ.C().m()) {
                        n0qVarJ.C().B(true);
                    }
                    if (n0qVar2 == null) {
                        n0qVar2 = n0qVarJ;
                    }
                }
            } catch (XMPException e) {
                if (n0qVar2 != null) {
                    c(n0qVar2);
                }
                throw e;
            }
        }
        if (n0qVar2 != null) {
            n0qVarJ.C().r(m1fVar);
            n0qVarJ.g0(n0qVarJ.C());
        }
        return n0qVarJ;
    }

    public static n0q h(n0q n0qVar, String str, boolean z) throws XMPException {
        n0q n0qVarN = n0qVar.n(str);
        if (n0qVarN != null || !z) {
            return n0qVarN;
        }
        n0q n0qVar2 = new n0q(str, null);
        n0qVar2.e0(true);
        n0qVar.f(n0qVar2);
        return n0qVar2;
    }

    public static n0q i(n0q n0qVar, String str, String str2, boolean z) throws XMPException {
        n0q n0qVarM = n0qVar.m(str);
        if (n0qVarM != null || !z) {
            return n0qVarM;
        }
        n0q n0qVar2 = new n0q(str, new m1f().A(true));
        n0qVar2.e0(true);
        String strA = k0q.a().a(str);
        if (strA == null) {
            if (str2 == null || str2.length() == 0) {
                throw new XMPException("Unregistered schema namespace URI", 101);
            }
            strA = k0q.a().b(str, str2);
        }
        n0qVar2.i0(strA);
        n0qVar.c(n0qVar2);
        return n0qVar2;
    }

    public static n0q j(n0q n0qVar, String str, boolean z) throws XMPException {
        return i(n0qVar, str, null, z);
    }

    public static n0q k(n0q n0qVar, t0q t0qVar, boolean z) throws XMPException, NumberFormatException {
        int iN;
        int iB = t0qVar.b();
        if (iB == 1) {
            return e(n0qVar, t0qVar.c(), z);
        }
        if (iB == 2) {
            return h(n0qVar, t0qVar.c().substring(1), z);
        }
        if (!n0qVar.C().i()) {
            throw new XMPException("Indexing applied to non-array", 102);
        }
        if (iB == 3) {
            iN = f(n0qVar, t0qVar.c(), z);
        } else if (iB == 4) {
            iN = n0qVar.q();
        } else if (iB == 6) {
            String[] strArrI = gao.i(t0qVar.c());
            iN = l(n0qVar, strArrI[0], strArrI[1]);
        } else {
            if (iB != 5) {
                throw new XMPException("Unknown array indexing step in FollowXPathStep", 9);
            }
            String[] strArrI2 = gao.i(t0qVar.c());
            iN = n(n0qVar, strArrI2[0], strArrI2[1], t0qVar.a());
        }
        if (1 > iN || iN > n0qVar.q()) {
            return null;
        }
        return n0qVar.o(iN);
    }

    public static int l(n0q n0qVar, String str, String str2) throws XMPException {
        int i = -1;
        for (int i2 = 1; i2 <= n0qVar.q() && i < 0; i2++) {
            n0q n0qVarO = n0qVar.o(i2);
            if (!n0qVarO.C().q()) {
                throw new XMPException("Field selector must be used on array of struct", 102);
            }
            int i3 = 1;
            while (true) {
                if (i3 <= n0qVarO.q()) {
                    n0q n0qVarO2 = n0qVarO.o(i3);
                    if (str.equals(n0qVarO2.B()) && str2.equals(n0qVarO2.M())) {
                        i = i2;
                        break;
                    }
                    i3++;
                }
            }
        }
        return i;
    }

    public static int m(n0q n0qVar, String str) throws XMPException {
        if (!n0qVar.C().i()) {
            throw new XMPException("Language item must be used on array", 102);
        }
        for (int i = 1; i <= n0qVar.q(); i++) {
            n0q n0qVarO = n0qVar.o(i);
            if (n0qVarO.O() && "xml:lang".equals(n0qVarO.I(1).B()) && str.equals(n0qVarO.I(1).M())) {
                return i;
            }
        }
        return -1;
    }

    public static int n(n0q n0qVar, String str, String str2, int i) throws XMPException {
        if ("xml:lang".equals(str)) {
            int iM = m(n0qVar, gao.h(str2));
            if (iM >= 0 || (i & 4096) <= 0) {
                return iM;
            }
            n0q n0qVar2 = new n0q(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, null);
            n0qVar2.f(new n0q("xml:lang", "x-default", null));
            n0qVar.a(1, n0qVar2);
            return 1;
        }
        for (int i2 = 1; i2 < n0qVar.q(); i2++) {
            Iterator itU = n0qVar.o(i2).U();
            while (itU.hasNext()) {
                n0q n0qVar3 = (n0q) itU.next();
                if (str.equals(n0qVar3.B()) && str2.equals(n0qVar3.M())) {
                    return i2;
                }
            }
        }
        return -1;
    }

    public static void o(n0q n0qVar) {
        if (n0qVar.C().j()) {
            for (int i = 2; i <= n0qVar.q(); i++) {
                n0q n0qVarO = n0qVar.o(i);
                if (n0qVarO.O() && "x-default".equals(n0qVarO.I(1).M())) {
                    try {
                        n0qVar.V(i);
                        n0qVar.a(1, n0qVarO);
                    } catch (XMPException unused) {
                    }
                    if (i == 2) {
                        n0qVar.o(2).i0(n0qVarO.M());
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static m1f p(m1f m1fVar, Object obj) throws XMPException {
        if (m1fVar == null) {
            m1fVar = new m1f();
        }
        if (m1fVar.j()) {
            m1fVar.u(true);
        }
        if (m1fVar.k()) {
            m1fVar.v(true);
        }
        if (m1fVar.l()) {
            m1fVar.s(true);
        }
        if (m1fVar.m() && obj != null && obj.toString().length() > 0) {
            throw new XMPException("Structs and arrays can't have values", 103);
        }
        m1fVar.a(m1fVar.d());
        return m1fVar;
    }
}
