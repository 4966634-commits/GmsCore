package com.oplus.aiunit.vision;

import com.adobe.xmp.XMPException;
import com.heytap.accessory.pair.connectivity.ble.constant.BleConstants;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import okhttp3.HttpUrl;

/* loaded from: classes9.dex */
public class p0q {
    public static Map a;

    static {
        d();
    }

    public static void a(n0q n0qVar, n0q n0qVar2, boolean z) throws XMPException {
        if (!n0qVar.M().equals(n0qVar2.M()) || n0qVar.q() != n0qVar2.q()) {
            throw new XMPException("Mismatch between alias and base nodes", 203);
        }
        if (!z && (!n0qVar.B().equals(n0qVar2.B()) || !n0qVar.C().equals(n0qVar2.C()) || n0qVar.K() != n0qVar2.K())) {
            throw new XMPException("Mismatch between alias and base nodes", 203);
        }
        Iterator itT = n0qVar.T();
        Iterator itT2 = n0qVar2.T();
        while (itT.hasNext() && itT2.hasNext()) {
            a((n0q) itT.next(), (n0q) itT2.next(), false);
        }
        Iterator itU = n0qVar.U();
        Iterator itU2 = n0qVar2.U();
        while (itU.hasNext() && itU2.hasNext()) {
            a((n0q) itU.next(), (n0q) itU2.next(), false);
        }
    }

    public static void b(n0q n0qVar) {
        Iterator itT = n0qVar.T();
        while (itT.hasNext()) {
            if (!((n0q) itT.next()).N()) {
                itT.remove();
            }
        }
    }

    public static void c(n0q n0qVar) throws XMPException {
        n0q n0qVarE = o0q.e(n0qVar, "exif:GPSTimeStamp", false);
        if (n0qVarE == null) {
            return;
        }
        try {
            h0q h0qVarC = x0q.c(n0qVarE.M());
            if (h0qVarC.getYear() == 0 && h0qVarC.getMonth() == 0 && h0qVarC.getDay() == 0) {
                n0q n0qVarE2 = o0q.e(n0qVar, "exif:DateTimeOriginal", false);
                if (n0qVarE2 == null) {
                    n0qVarE2 = o0q.e(n0qVar, "exif:DateTimeDigitized", false);
                }
                h0q h0qVarC2 = x0q.c(n0qVarE2.M());
                Calendar calendarY = h0qVarC.y();
                calendarY.set(1, h0qVarC2.getYear());
                calendarY.set(2, h0qVarC2.getMonth());
                calendarY.set(5, h0qVarC2.getDay());
                n0qVarE.i0(x0q.a(new i0q(calendarY)));
            }
        } catch (XMPException unused) {
        }
    }

    public static void d() {
        a = new HashMap();
        m1f m1fVar = new m1f();
        m1fVar.s(true);
        a.put("dc:contributor", m1fVar);
        a.put("dc:language", m1fVar);
        a.put("dc:publisher", m1fVar);
        a.put("dc:relation", m1fVar);
        a.put("dc:subject", m1fVar);
        a.put("dc:type", m1fVar);
        m1f m1fVar2 = new m1f();
        m1fVar2.s(true);
        m1fVar2.v(true);
        a.put("dc:creator", m1fVar2);
        a.put("dc:date", m1fVar2);
        m1f m1fVar3 = new m1f();
        m1fVar3.s(true);
        m1fVar3.v(true);
        m1fVar3.u(true);
        m1fVar3.t(true);
        a.put("dc:description", m1fVar3);
        a.put("dc:rights", m1fVar3);
        a.put("dc:title", m1fVar3);
    }

    public static void e(j0q j0qVar, n0q n0qVar) {
        String str;
        try {
            n0q n0qVarJ = o0q.j(((l0q) j0qVar).c(), "http://purl.org/dc/elements/1.1/", true);
            String strM = n0qVar.M();
            n0q n0qVarE = o0q.e(n0qVarJ, "dc:rights", false);
            if (n0qVarE == null || !n0qVarE.N()) {
                j0qVar.S("http://purl.org/dc/elements/1.1/", "rights", "", "x-default", "\n\n" + strM, null);
            } else {
                int iM = o0q.m(n0qVarE, "x-default");
                if (iM < 0) {
                    j0qVar.S("http://purl.org/dc/elements/1.1/", "rights", "", "x-default", n0qVarE.o(1).M(), null);
                    iM = o0q.m(n0qVarE, "x-default");
                }
                n0q n0qVarO = n0qVarE.o(iM);
                String strM2 = n0qVarO.M();
                int iIndexOf = strM2.indexOf("\n\n");
                if (iIndexOf >= 0) {
                    int i = iIndexOf + 2;
                    if (!strM2.substring(i).equals(strM)) {
                        str = strM2.substring(0, i) + strM;
                        n0qVarO.i0(str);
                    }
                } else if (!strM.equals(strM2)) {
                    str = strM2 + "\n\n" + strM;
                    n0qVarO.i0(str);
                }
            }
            n0qVar.H().W(n0qVar);
        } catch (XMPException unused) {
        }
    }

    public static void f(n0q n0qVar, r8e r8eVar) throws XMPException {
        if (n0qVar.r()) {
            n0qVar.c0(false);
            boolean zM = r8eVar.m();
            for (n0q n0qVar2 : n0qVar.L()) {
                if (n0qVar2.r()) {
                    Iterator itT = n0qVar2.T();
                    while (itT.hasNext()) {
                        n0q n0qVar3 = (n0q) itT.next();
                        if (n0qVar3.P()) {
                            n0qVar3.b0(false);
                            g0q g0qVarD = k0q.a().d(n0qVar3.B());
                            if (g0qVarD != null) {
                                n0q n0qVarO = null;
                                n0q n0qVarI = o0q.i(n0qVar, g0qVarD.getNamespace(), null, true);
                                n0qVarI.e0(false);
                                n0q n0qVarE = o0q.e(n0qVarI, g0qVarD.getPrefix() + g0qVarD.a(), false);
                                if (n0qVarE != null) {
                                    if (!g0qVarD.b().j()) {
                                        if (g0qVarD.b().i()) {
                                            int iM = o0q.m(n0qVarE, "x-default");
                                            if (iM != -1) {
                                                n0qVarO = n0qVarE.o(iM);
                                            }
                                        } else if (n0qVarE.N()) {
                                            n0qVarO = n0qVarE.o(1);
                                        }
                                        if (n0qVarO == null) {
                                            k(itT, n0qVar3, n0qVarE);
                                        } else if (zM) {
                                            a(n0qVar3, n0qVarO, true);
                                        }
                                    } else if (zM) {
                                        a(n0qVar3, n0qVarE, true);
                                    }
                                    itT.remove();
                                } else if (g0qVarD.b().j()) {
                                    n0qVar3.f0(g0qVarD.getPrefix() + g0qVarD.a());
                                    n0qVarI.c(n0qVar3);
                                    itT.remove();
                                } else {
                                    n0q n0qVar4 = new n0q(g0qVarD.getPrefix() + g0qVarD.a(), g0qVarD.b().m());
                                    n0qVarI.c(n0qVar4);
                                    k(itT, n0qVar3, n0qVar4);
                                }
                            }
                        }
                    }
                    n0qVar2.c0(false);
                }
            }
        }
    }

    public static void g(n0q n0qVar) throws XMPException {
        for (int i = 1; i <= n0qVar.q(); i++) {
            n0q n0qVarO = n0qVar.o(i);
            m1f m1fVar = (m1f) a.get(n0qVarO.B());
            if (m1fVar != null) {
                if (n0qVarO.C().p()) {
                    n0q n0qVar2 = new n0q(n0qVarO.B(), m1fVar);
                    n0qVarO.f0(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                    n0qVar2.c(n0qVarO);
                    n0qVar.a0(i, n0qVar2);
                    if (m1fVar.j() && !n0qVarO.C().h()) {
                        n0qVarO.f(new n0q("xml:lang", "x-default", null));
                    }
                } else {
                    n0qVarO.C().f(BleConstants.MAXIMUM_TRANSPORT_SIZE_IN_BYTES, false);
                    n0qVarO.C().r(m1fVar);
                    if (m1fVar.j()) {
                        i(n0qVarO);
                    }
                }
            }
        }
    }

    public static j0q h(l0q l0qVar, r8e r8eVar) throws XMPException, NumberFormatException {
        n0q n0qVarC = l0qVar.c();
        j(l0qVar);
        f(n0qVarC, r8eVar);
        l(n0qVarC);
        b(n0qVarC);
        return l0qVar;
    }

    public static void i(n0q n0qVar) throws XMPException {
        if (n0qVar == null || !n0qVar.C().i()) {
            return;
        }
        n0qVar.C().v(true).u(true).t(true);
        Iterator itT = n0qVar.T();
        while (itT.hasNext()) {
            n0q n0qVar2 = (n0q) itT.next();
            if (!n0qVar2.C().m()) {
                if (!n0qVar2.C().h()) {
                    String strM = n0qVar2.M();
                    if (strM != null && strM.length() != 0) {
                        n0qVar2.f(new n0q("xml:lang", "x-repair", null));
                    }
                }
            }
            itT.remove();
        }
    }

    public static void j(l0q l0qVar) throws XMPException {
        n0q n0qVarE;
        o0q.j(l0qVar.c(), "http://purl.org/dc/elements/1.1/", true);
        Iterator itT = l0qVar.c().T();
        while (itT.hasNext()) {
            n0q n0qVar = (n0q) itT.next();
            if ("http://purl.org/dc/elements/1.1/".equals(n0qVar.B())) {
                g(n0qVar);
            } else if ("http://ns.adobe.com/exif/1.0/".equals(n0qVar.B())) {
                c(n0qVar);
                n0qVarE = o0q.e(n0qVar, "exif:UserComment", false);
                if (n0qVarE != null) {
                    i(n0qVarE);
                }
            } else if ("http://ns.adobe.com/xmp/1.0/DynamicMedia/".equals(n0qVar.B())) {
                n0q n0qVarE2 = o0q.e(n0qVar, "xmpDM:copyright", false);
                if (n0qVarE2 != null) {
                    e(l0qVar, n0qVarE2);
                }
            } else if ("http://ns.adobe.com/xap/1.0/rights/".equals(n0qVar.B()) && (n0qVarE = o0q.e(n0qVar, "xmpRights:UsageTerms", false)) != null) {
                i(n0qVarE);
            }
        }
    }

    public static void k(Iterator it, n0q n0qVar, n0q n0qVar2) throws XMPException {
        if (n0qVar2.C().j()) {
            if (n0qVar.C().h()) {
                throw new XMPException("Alias to x-default already has a language qualifier", 203);
            }
            n0qVar.f(new n0q("xml:lang", "x-default", null));
        }
        it.remove();
        n0qVar.f0(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        n0qVar2.c(n0qVar);
    }

    public static void l(n0q n0qVar) throws XMPException, NumberFormatException {
        if (n0qVar.B() == null || n0qVar.B().length() < 36) {
            return;
        }
        String lowerCase = n0qVar.B().toLowerCase();
        if (lowerCase.startsWith("uuid:")) {
            lowerCase = lowerCase.substring(5);
        }
        if (gao.a(lowerCase)) {
            n0q n0qVarG = o0q.g(n0qVar, s0q.a("http://ns.adobe.com/xap/1.0/mm/", "InstanceID"), true, null);
            if (n0qVarG == null) {
                throw new XMPException("Failure creating xmpMM:InstanceID", 9);
            }
            n0qVarG.g0(null);
            n0qVarG.i0("uuid:" + lowerCase);
            n0qVarG.X();
            n0qVarG.Z();
            n0qVar.f0(null);
        }
    }
}
