package com.oplus.aiunit.vision;

import com.adobe.xmp.XMPException;

/* loaded from: classes9.dex */
public final class s0q {
    public static q0q a(String str, String str2) throws XMPException {
        if (str == null || str2 == null) {
            throw new XMPException("Parameter must not be null", 4);
        }
        q0q q0qVar = new q0q();
        wae waeVar = new wae();
        waeVar.a = str2;
        c(str, waeVar, q0qVar);
        while (waeVar.e < str2.length()) {
            waeVar.d = waeVar.e;
            e(str2, waeVar);
            int i = waeVar.d;
            waeVar.e = i;
            t0q t0qVarD = str2.charAt(i) != '[' ? d(waeVar) : b(waeVar);
            if (t0qVarD.b() == 1) {
                if (t0qVarD.c().charAt(0) == '@') {
                    t0qVarD.h("?" + t0qVarD.c().substring(1));
                    if (!"?xml:lang".equals(t0qVarD.c())) {
                        throw new XMPException("Only xml:lang allowed with '@'", 102);
                    }
                }
                if (t0qVarD.c().charAt(0) == '?') {
                    waeVar.b++;
                    t0qVarD.g(2);
                }
            } else {
                if (t0qVarD.b() != 6) {
                    continue;
                } else {
                    if (t0qVarD.c().charAt(1) == '@') {
                        t0qVarD.h("[?" + t0qVarD.c().substring(2));
                        if (!t0qVarD.c().startsWith("[?xml:lang=")) {
                            throw new XMPException("Only xml:lang allowed with '@'", 102);
                        }
                    }
                    if (t0qVarD.c().charAt(1) == '?') {
                        waeVar.b++;
                        t0qVarD.g(5);
                    }
                }
                q0qVar.a(t0qVarD);
            }
            f(waeVar.a.substring(waeVar.b, waeVar.c));
            q0qVar.a(t0qVarD);
        }
        return q0qVar;
    }

    public static t0q b(wae waeVar) throws XMPException {
        t0q t0qVar;
        int i = waeVar.e + 1;
        waeVar.e = i;
        if ('0' > waeVar.a.charAt(i) || waeVar.a.charAt(waeVar.e) > '9') {
            while (waeVar.e < waeVar.a.length() && waeVar.a.charAt(waeVar.e) != ']' && waeVar.a.charAt(waeVar.e) != '=') {
                waeVar.e++;
            }
            if (waeVar.e >= waeVar.a.length()) {
                throw new XMPException("Missing ']' or '=' for array index", 102);
            }
            if (waeVar.a.charAt(waeVar.e) != ']') {
                waeVar.b = waeVar.d + 1;
                int i2 = waeVar.e;
                waeVar.c = i2;
                int i3 = i2 + 1;
                waeVar.e = i3;
                char cCharAt = waeVar.a.charAt(i3);
                if (cCharAt != '\'' && cCharAt != '\"') {
                    throw new XMPException("Invalid quote in array selector", 102);
                }
                while (true) {
                    waeVar.e++;
                    if (waeVar.e >= waeVar.a.length()) {
                        break;
                    }
                    if (waeVar.a.charAt(waeVar.e) == cCharAt) {
                        if (waeVar.e + 1 >= waeVar.a.length() || waeVar.a.charAt(waeVar.e + 1) != cCharAt) {
                            break;
                        }
                        waeVar.e++;
                    }
                }
                if (waeVar.e >= waeVar.a.length()) {
                    throw new XMPException("No terminating quote for array selector", 102);
                }
                waeVar.e++;
                t0qVar = new t0q(null, 6);
            } else {
                if (!"[last()".equals(waeVar.a.substring(waeVar.d, waeVar.e))) {
                    throw new XMPException("Invalid non-numeric array index", 102);
                }
                t0qVar = new t0q(null, 4);
            }
        } else {
            while (waeVar.e < waeVar.a.length() && '0' <= waeVar.a.charAt(waeVar.e) && waeVar.a.charAt(waeVar.e) <= '9') {
                waeVar.e++;
            }
            t0qVar = new t0q(null, 3);
        }
        if (waeVar.e >= waeVar.a.length() || waeVar.a.charAt(waeVar.e) != ']') {
            throw new XMPException("Missing ']' for array index", 102);
        }
        int i4 = waeVar.e + 1;
        waeVar.e = i4;
        t0qVar.h(waeVar.a.substring(waeVar.d, i4));
        return t0qVar;
    }

    public static void c(String str, wae waeVar, q0q q0qVar) throws XMPException {
        t0q t0qVar;
        while (waeVar.e < waeVar.a.length() && "/[*".indexOf(waeVar.a.charAt(waeVar.e)) < 0) {
            waeVar.e++;
        }
        int i = waeVar.e;
        int i2 = waeVar.d;
        if (i == i2) {
            throw new XMPException("Empty initial XMPPath step", 102);
        }
        String strH = h(str, waeVar.a.substring(i2, i));
        g0q g0qVarD = k0q.a().d(strH);
        if (g0qVarD == null) {
            q0qVar.a(new t0q(str, Integer.MIN_VALUE));
            t0qVar = new t0q(strH, 1);
        } else {
            q0qVar.a(new t0q(g0qVarD.getNamespace(), Integer.MIN_VALUE));
            t0q t0qVar2 = new t0q(h(g0qVarD.getNamespace(), g0qVarD.a()), 1);
            t0qVar2.e(true);
            t0qVar2.f(g0qVarD.b().d());
            q0qVar.a(t0qVar2);
            if (g0qVarD.b().i()) {
                t0qVar = new t0q("[?xml:lang='x-default']", 5);
            } else if (!g0qVarD.b().h()) {
                return;
            } else {
                t0qVar = new t0q("[1]", 3);
            }
            t0qVar.e(true);
            t0qVar.f(g0qVarD.b().d());
        }
        q0qVar.a(t0qVar);
    }

    public static t0q d(wae waeVar) throws XMPException {
        waeVar.b = waeVar.d;
        while (waeVar.e < waeVar.a.length() && "/[*".indexOf(waeVar.a.charAt(waeVar.e)) < 0) {
            waeVar.e++;
        }
        int i = waeVar.e;
        waeVar.c = i;
        int i2 = waeVar.d;
        if (i != i2) {
            return new t0q(waeVar.a.substring(i2, i), 1);
        }
        throw new XMPException("Empty XMPPath segment", 102);
    }

    public static void e(String str, wae waeVar) throws XMPException {
        if (str.charAt(waeVar.d) == '/') {
            int i = waeVar.d + 1;
            waeVar.d = i;
            if (i >= str.length()) {
                throw new XMPException("Empty XMPPath segment", 102);
            }
        }
        if (str.charAt(waeVar.d) == '*') {
            int i2 = waeVar.d + 1;
            waeVar.d = i2;
            if (i2 >= str.length() || str.charAt(waeVar.d) != '[') {
                throw new XMPException("Missing '[' after '*'", 102);
            }
        }
    }

    public static void f(String str) throws XMPException {
        int iIndexOf = str.indexOf(58);
        if (iIndexOf > 0) {
            String strSubstring = str.substring(0, iIndexOf);
            if (gao.g(strSubstring)) {
                if (k0q.a().c(strSubstring) == null) {
                    throw new XMPException("Unknown namespace prefix for qualified name", 102);
                }
                return;
            }
        }
        throw new XMPException("Ill-formed qualified name", 102);
    }

    public static void g(String str) throws XMPException {
        if (!gao.f(str)) {
            throw new XMPException("Bad XML name", 102);
        }
    }

    public static String h(String str, String str2) throws XMPException {
        if (str == null || str.length() == 0) {
            throw new XMPException("Schema namespace URI is required", 101);
        }
        if (str2.charAt(0) == '?' || str2.charAt(0) == '@') {
            throw new XMPException("Top level name must not be a qualifier", 102);
        }
        if (str2.indexOf(47) >= 0 || str2.indexOf(91) >= 0) {
            throw new XMPException("Top level name must be simple", 102);
        }
        String strA = k0q.a().a(str);
        if (strA == null) {
            throw new XMPException("Unregistered schema namespace URI", 101);
        }
        int iIndexOf = str2.indexOf(58);
        if (iIndexOf < 0) {
            g(str2);
            return strA + str2;
        }
        g(str2.substring(0, iIndexOf));
        g(str2.substring(iIndexOf));
        String strSubstring = str2.substring(0, iIndexOf + 1);
        String strA2 = k0q.a().a(str);
        if (strA2 == null) {
            throw new XMPException("Unknown schema namespace prefix", 101);
        }
        if (strSubstring.equals(strA2)) {
            return str2;
        }
        throw new XMPException("Schema namespace URI and prefix mismatch", 101);
    }
}
