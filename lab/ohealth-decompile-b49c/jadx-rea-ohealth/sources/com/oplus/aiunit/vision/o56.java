package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.es5;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class o56 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String[] j;
    public static final String[] k;
    public static final String[] l;
    public static final String[] m;
    public static final String[] n;
    public static final String[] o;
    public static final String[] p;
    public static final String[] q;
    public static final String[] r;

    static {
        es5.Companion bVar = es5.INSTANCE;
        String strC = bVar.c();
        a = strC;
        String strS = bVar.s();
        b = strS;
        String strL = bVar.l();
        c = strL;
        String strK = bVar.k();
        d = strK;
        String strA = bVar.A();
        e = strA;
        String strZ = bVar.z();
        f = strZ;
        String strR = bVar.r();
        g = strR;
        String strH = bVar.H();
        h = strH;
        i = bVar.v();
        j = new String[]{"Phone", "mobile", ""};
        k = new String[]{"Band", "Watch", "WATCH2", "WATCH3", "WATCH3PRO", "WATCH_GT", "BAND2", "REALME_GT", "BANDHSB", "WATCH3SE", "WATCH4PRO", "WATCH4", "WATCHWUYI", "WATCH_STAR_RIVER", "WATCH_BAGEL", strC, strS, strL, strK, strA, strZ, strR, strH};
        l = new String[]{"Watch", "WATCH2", "WATCH3", "WATCH3PRO", "WATCH3SE", "WATCH4PRO", "WATCH4", "WATCHWUYI", "WATCH_STAR_RIVER", "WATCH_BAGEL", strC, strS, strL, strK, strA, strZ};
        m = new String[]{"Band", "BAND2", "BANDHSB"};
        n = new String[]{"WATCH_GT", "REALME_GT"};
        o = new String[]{"WATCH_GT", "REALME_GT", "WATCHWUYI", "WATCH_STAR_RIVER", "WATCH_BAGEL", strC, strS, strL, strK, strA, strZ, strH};
        p = new String[]{"Watch", "WATCH2", "WATCH3", "WATCH3PRO", "WATCH3SE", "WATCH4PRO", "WATCH4", strR};
        q = new String[]{"Band", "BAND2", "BANDHSB"};
        r = new String[]{"Phone", "Band", "WATCH_GT"};
    }

    public static boolean a(String str) {
        return Arrays.asList(o).contains(str);
    }

    public static boolean b(String str) {
        return Arrays.asList(q).contains(str);
    }

    public static boolean c(String str) {
        return Arrays.asList(p).contains(str);
    }

    public static boolean d(String str) {
        if (l80.a(str)) {
            return false;
        }
        return Arrays.asList(k).contains(str);
    }

    public static boolean e(String str) {
        if (l80.a(str)) {
            return false;
        }
        return Arrays.asList(r).contains(str);
    }
}
