package com.oplus.aiunit.vision;

import com.google.android.gms.internal.wear_companion.zzfjm;

/* loaded from: classes12.dex */
public final class bo9 {
    public int a;
    public int[] b;
    public int[] c;

    public static void a(bo9 bo9Var, org.brotli.dec.a aVar) {
        int length = bo9Var.c.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            bo9Var.c[i2] = i;
            org.brotli.dec.c.n(bo9Var.a, bo9Var.b, i, aVar);
            i += zzfjm.zzF;
        }
    }

    public static void b(bo9 bo9Var, int i, int i2) {
        bo9Var.a = i;
        bo9Var.b = new int[i2 * zzfjm.zzF];
        bo9Var.c = new int[i2];
    }
}
