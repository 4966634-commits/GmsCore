package com.oplus.aiunit.vision;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class jre {
    public View g;
    public View h;
    public String j;
    public Drawable l;
    public Drawable n;
    public String o;
    public String p;
    public String q;
    public ColorStateList r;
    public String s;
    public boolean t;
    public boolean u;
    public ArrayList<jre> v;
    public int a = -1;
    public int b = 0;
    public int c = 0;
    public int d = -1;
    public int e = 0;
    public int f = 7;
    public int i = -1;
    public int k = 0;
    public int m = 0;

    public static class a {
        public String n;
        public String o;
        public String p;
        public String q;
        public String r;
        public int a = -1;
        public int b = 0;
        public int c = 0;
        public int d = 0;
        public int e = -1;
        public int f = 7;
        public int g = 0;
        public int h = -1;
        public boolean i = true;
        public boolean j = false;
        public Drawable k = null;
        public Drawable l = null;
        public ColorStateList m = null;
        public ArrayList<jre> s = null;
        public View t = null;
        public View u = null;

        public a A(int i) {
            this.c = i;
            return this;
        }

        public a B(int i) {
            this.h = i;
            return this;
        }

        public a C(Drawable drawable) {
            this.k = drawable;
            return this;
        }

        public a D(int i) {
            this.a = i;
            return this;
        }

        public a E(boolean z) {
            this.j = z;
            return this;
        }

        public a F(boolean z) {
            this.i = z;
            return this;
        }

        public a G(int i) {
            this.e = i;
            return this;
        }

        public a H(ArrayList<jre> arrayList) {
            this.s = arrayList;
            return this;
        }

        public a I(String str) {
            this.n = str;
            return this;
        }

        public jre x() {
            jre jreVar = new jre();
            jreVar.b(this);
            return jreVar;
        }

        public a y() {
            this.a = -1;
            this.b = 0;
            this.k = null;
            this.i = true;
            this.n = null;
            this.q = null;
            this.g = 0;
            this.m = null;
            this.j = false;
            this.d = 0;
            this.l = null;
            this.h = -1;
            this.r = null;
            this.e = -1;
            this.f = 7;
            this.t = null;
            this.c = 0;
            this.s = null;
            this.u = null;
            return this;
        }

        public a z(String str) {
            this.q = str;
            return this;
        }
    }

    public void A(int i) {
        this.e = i;
    }

    public final void b(a aVar) {
        this.a = aVar.a;
        this.k = aVar.b;
        this.l = aVar.k;
        this.u = aVar.i;
        this.o = aVar.n;
        this.p = aVar.o;
        this.q = aVar.p;
        this.s = aVar.q;
        this.c = aVar.g;
        this.t = aVar.j;
        this.m = aVar.d;
        this.n = aVar.l;
        this.d = aVar.h;
        this.j = aVar.r;
        this.i = aVar.e;
        this.f = aVar.f;
        ColorStateList colorStateList = aVar.m;
        this.r = colorStateList;
        if (colorStateList != null) {
            this.f &= -3;
        }
        if (this.d == 1) {
            this.h = aVar.t;
            aVar.t = null;
        }
        this.b = aVar.c;
        if (aVar.s != null) {
            this.v = aVar.s;
            aVar.s = null;
        }
        this.g = aVar.u;
    }

    public View c() {
        return this.h;
    }

    public View d() {
        return this.g;
    }

    public String e() {
        return this.s;
    }

    public String f() {
        return this.q;
    }

    public int g() {
        return this.f;
    }

    public int h() {
        return this.b;
    }

    public int i() {
        return this.e;
    }

    public int j() {
        return this.d;
    }

    public Drawable k() {
        return this.l;
    }

    public int l() {
        return this.k;
    }

    public int m() {
        return this.c;
    }

    public int n() {
        return this.i;
    }

    public String o() {
        return this.j;
    }

    public Drawable p() {
        return this.n;
    }

    public int q() {
        return this.m;
    }

    public ArrayList<jre> r() {
        return this.v;
    }

    public String s() {
        return this.o;
    }

    public ColorStateList t() {
        return this.r;
    }

    public String u() {
        return this.p;
    }

    @Deprecated
    public boolean v() {
        return w();
    }

    public boolean w() {
        ArrayList<jre> arrayList = this.v;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public boolean x() {
        return this.t;
    }

    public boolean y() {
        return this.u;
    }

    public void z(boolean z) {
        this.t = z;
    }
}
