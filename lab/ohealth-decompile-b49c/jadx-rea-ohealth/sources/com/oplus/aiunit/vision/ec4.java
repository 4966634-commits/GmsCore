package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class ec4 extends dc4 {
    public int m;
    public boolean n;

    public ec4() {
    }

    public static List<dc4> a(List<ec4> list) {
        ArrayList arrayList = new ArrayList();
        for (ec4 ec4Var : list) {
            dc4 dc4Var = new dc4();
            dc4Var.a = ec4Var.a;
            dc4Var.b = ec4Var.b;
            dc4Var.c = ec4Var.c;
            dc4Var.d = ec4Var.d;
            dc4Var.e = ec4Var.e;
            dc4Var.f = ec4Var.f;
            dc4Var.g = ec4Var.g;
            dc4Var.h = ec4Var.h;
            dc4Var.i = ec4Var.i;
            dc4Var.j = ec4Var.j;
            dc4Var.k = ec4Var.k;
            arrayList.add(dc4Var);
        }
        return arrayList;
    }

    public static List<ec4> b(List<dc4> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<dc4> it = list.iterator();
        while (it.hasNext()) {
            ec4 ec4Var = new ec4(it.next());
            ec4Var.m = 0;
            arrayList.add(ec4Var);
        }
        return arrayList;
    }

    public dc4 c() {
        dc4 dc4Var = new dc4();
        dc4Var.a = this.a;
        dc4Var.b = this.b;
        dc4Var.c = this.c;
        dc4Var.d = this.d;
        dc4Var.e = this.e;
        dc4Var.f = this.f;
        dc4Var.g = this.g;
        dc4Var.h = this.h;
        dc4Var.i = this.i;
        dc4Var.j = this.j;
        dc4Var.k = this.k;
        return dc4Var;
    }

    public ec4(dc4 dc4Var) {
        this.a = dc4Var.a;
        this.b = dc4Var.b;
        this.c = dc4Var.c;
        this.d = dc4Var.d;
        this.e = dc4Var.e;
        this.f = dc4Var.f;
        this.g = dc4Var.g;
        this.h = dc4Var.h;
        this.i = dc4Var.i;
        this.j = dc4Var.j;
        this.k = dc4Var.k;
    }
}
