package com.oplus.aiunit.vision;

import com.adobe.xmp.XMPException;
import com.heytap.accessory.pair.connectivity.ble.constant.BleConstants;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class l0q implements j0q {
    public n0q i;
    public String j;

    public class a implements u0q {
        public final /* synthetic */ Object a;
        public final /* synthetic */ n0q b;

        public a(Object obj, n0q n0qVar) {
            this.a = obj;
            this.b = n0qVar;
        }

        @Override // com.oplus.aiunit.vision.u0q
        public String getValue() {
            Object obj = this.a;
            if (obj != null) {
                return obj.toString();
            }
            return null;
        }

        public String toString() {
            return this.a.toString();
        }
    }

    public l0q() {
        this.j = null;
        this.i = new n0q(null, null, null);
    }

    @Override // com.oplus.aiunit.vision.j0q
    public u0q B(String str, String str2, String str3, String str4) throws XMPException {
        p7e.e(str);
        p7e.g(str2);
        return W(str, str2 + r0q.c(str3, str4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0096, code lost:
    
        throw new com.adobe.xmp.XMPException("Language qualifier must be first", 102);
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0107  */
    @Override // com.oplus.aiunit.vision.j0q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void S(String str, String str2, String str3, String str4, String str5, m1f m1fVar) throws XMPException, NumberFormatException {
        n0q n0qVar;
        boolean z;
        p7e.e(str);
        p7e.a(str2);
        p7e.f(str4);
        String strH = str3 != null ? gao.h(str3) : null;
        String strH2 = gao.h(str4);
        n0q n0qVarG = o0q.g(this.i, s0q.a(str, str2), true, new m1f(BleConstants.MAXIMUM_TRANSPORT_SIZE_IN_BYTES));
        if (n0qVarG == null) {
            throw new XMPException("Failed to find or create array node", 102);
        }
        if (!n0qVarG.C().j()) {
            if (n0qVarG.N() || !n0qVarG.C().k()) {
                throw new XMPException("Specified property is no alt-text array", 102);
            }
            n0qVarG.C().t(true);
        }
        Iterator itT = n0qVarG.T();
        while (true) {
            if (!itT.hasNext()) {
                n0qVar = null;
                z = false;
                break;
            }
            n0qVar = (n0q) itT.next();
            if (!n0qVar.O() || !"xml:lang".equals(n0qVar.I(1).B())) {
                break;
            } else if ("x-default".equals(n0qVar.I(1).M())) {
                z = true;
                break;
            }
        }
        if (n0qVar != null && n0qVarG.q() > 1) {
            n0qVarG.W(n0qVar);
            n0qVarG.a(1, n0qVar);
        }
        Object[] objArrB = o0q.b(n0qVarG, strH, strH2);
        int iIntValue = ((Integer) objArrB[0]).intValue();
        n0q n0qVar2 = (n0q) objArrB[1];
        boolean zEquals = "x-default".equals(strH2);
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue == 2) {
                    if (z && n0qVar != n0qVar2 && n0qVar != null && n0qVar.M().equals(n0qVar2.M())) {
                        n0qVar.i0(str5);
                    }
                    n0qVar2.i0(str5);
                } else if (iIntValue == 3) {
                    o0q.a(n0qVarG, strH2, str5);
                    if (zEquals) {
                    }
                } else if (iIntValue == 4) {
                    if (n0qVar != null && n0qVarG.q() == 1) {
                        n0qVar.i0(str5);
                    }
                    o0q.a(n0qVarG, strH2, str5);
                } else {
                    if (iIntValue != 5) {
                        throw new XMPException("Unexpected result from ChooseLocalizedText", 9);
                    }
                    o0q.a(n0qVarG, strH2, str5);
                    if (zEquals) {
                    }
                }
            } else if (zEquals) {
                Iterator itT2 = n0qVarG.T();
                while (itT2.hasNext()) {
                    n0q n0qVar3 = (n0q) itT2.next();
                    if (n0qVar3 != n0qVar) {
                        if (n0qVar3.M().equals(n0qVar != null ? n0qVar.M() : null)) {
                            n0qVar3.i0(str5);
                        }
                    }
                }
                if (n0qVar != null) {
                    n0qVar.i0(str5);
                }
            } else {
                if (z && n0qVar != n0qVar2 && n0qVar != null && n0qVar.M().equals(n0qVar2.M())) {
                }
                n0qVar2.i0(str5);
            }
            if (z && n0qVarG.q() == 1) {
                o0q.a(n0qVarG, "x-default", str5);
                return;
            }
        }
        o0q.a(n0qVarG, "x-default", str5);
        if (!zEquals) {
            o0q.a(n0qVarG, strH2, str5);
        }
        z = true;
        if (z) {
        }
    }

    @Override // com.oplus.aiunit.vision.j0q
    public int T(String str, String str2) throws XMPException, NumberFormatException {
        p7e.e(str);
        p7e.a(str2);
        n0q n0qVarG = o0q.g(this.i, s0q.a(str, str2), false, null);
        if (n0qVarG == null) {
            return 0;
        }
        if (n0qVarG.C().i()) {
            return n0qVarG.q();
        }
        throw new XMPException("The named property is not an array", 102);
    }

    @Override // com.oplus.aiunit.vision.j0q
    public u0q W(String str, String str2) throws XMPException {
        return b(str, str2, 0);
    }

    public final Object a(int i, n0q n0qVar) throws XMPException {
        String strM = n0qVar.M();
        switch (i) {
            case 1:
                return new Boolean(x0q.b(strM));
            case 2:
                return new Integer(x0q.e(strM));
            case 3:
                return new Long(x0q.f(strM));
            case 4:
                return new Double(x0q.d(strM));
            case 5:
                return x0q.c(strM);
            case 6:
                return x0q.c(strM).y();
            case 7:
                return x0q.g(strM);
            default:
                return (strM != null || n0qVar.C().m()) ? strM : "";
        }
    }

    public u0q b(String str, String str2, int i) throws XMPException, NumberFormatException {
        p7e.e(str);
        p7e.d(str2);
        n0q n0qVarG = o0q.g(this.i, s0q.a(str, str2), false, null);
        if (n0qVarG == null) {
            return null;
        }
        if (i == 0 || !n0qVarG.C().m()) {
            return new a(a(i, n0qVarG), n0qVarG);
        }
        throw new XMPException("Property must be simple when a value type is requested", 102);
    }

    public n0q c() {
        return this.i;
    }

    public Object clone() {
        return new l0q((n0q) this.i.clone());
    }

    public void d(String str) {
        this.j = str;
    }

    public l0q(n0q n0qVar) {
        this.j = null;
        this.i = n0qVar;
    }
}
