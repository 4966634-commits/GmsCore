package com.oplus.aiunit.vision;

import com.adobe.xmp.XMPException;

/* loaded from: classes9.dex */
public final class r0q {
    public static void a(String str) throws XMPException {
        if (str == null || str.length() == 0) {
            throw new XMPException("Empty field namespace URI", 101);
        }
    }

    public static void b(String str) throws XMPException {
        if (str == null || str.length() == 0) {
            throw new XMPException("Empty f name", 102);
        }
    }

    public static String c(String str, String str2) throws XMPException {
        a(str);
        b(str2);
        q0q q0qVarA = s0q.a(str, str2);
        if (q0qVarA.c() != 2) {
            throw new XMPException("The field name must be simple", 102);
        }
        return '/' + q0qVarA.b(1).c();
    }
}
