package com.oplus.aiunit.vision;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public class g2b {
    public long a;
    public String b;
    public String c;
    public String d;
    public long e;
    public long f;
    public long g;
    public long h;
    public byte[] i;
    public byte[] j;
    public int k;
    public qm6 l;

    public static final class b {
        public qm6 a;
        public String b;
        public String c;
        public byte[] f;
        public byte[] g;
        public long k;
        public long d = 8388608;
        public long e = 604800000;
        public long h = 52428800;
        public String i = "";
        public long j = 500;
        public int l = 10000;

        public g2b a() {
            g2b g2bVar = new g2b();
            g2bVar.m(this.b);
            g2bVar.w(this.c);
            g2bVar.t(this.d);
            g2bVar.v(this.h);
            g2bVar.n(this.e);
            g2bVar.q(this.f);
            g2bVar.p(this.g);
            g2bVar.r(this.i);
            g2bVar.o(this.a);
            g2bVar.u(this.j);
            g2bVar.l(this.k);
            g2bVar.s(this.l);
            return g2bVar;
        }

        public b b(long j) {
            if (j < 83886080) {
                j = 83886080;
            }
            this.k = j;
            return this;
        }

        public b c(String str) {
            this.b = str;
            return this;
        }

        public b d(long j) {
            this.e = j * 86400000;
            return this;
        }

        public b e(byte[] bArr) {
            this.g = bArr;
            return this;
        }

        public b f(byte[] bArr) {
            this.f = bArr;
            return this;
        }

        public b g(String str) {
            this.i = str;
            return this;
        }

        public b h(int i) {
            if (i > 10000) {
                this.l = i;
            }
            return this;
        }

        public b i(long j) {
            this.d = j * 1048576;
            return this;
        }

        public b j(long j) {
            this.j = j;
            return this;
        }

        public b k(long j) {
            if (j < 52428800) {
                j = 52428800;
            }
            this.h = j;
            return this;
        }

        public b l(String str) {
            this.c = str;
            return this;
        }
    }

    public int j() {
        return this.k;
    }

    public boolean k() {
        return (TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.c) || this.i == null || this.j == null) ? false : true;
    }

    public void l(long j) {
        if (j < 83886080) {
            j = 83886080;
        }
        this.a = j;
    }

    public final void m(String str) {
        this.b = str;
    }

    public final void n(long j) {
        this.f = j;
    }

    public void o(qm6 qm6Var) {
        this.l = qm6Var;
    }

    public final void p(byte[] bArr) {
        this.j = bArr;
    }

    public final void q(byte[] bArr) {
        this.i = bArr;
    }

    public final void r(String str) {
        this.d = str;
    }

    public void s(int i) {
        if (i > 10000) {
            this.k = i;
        }
    }

    public final void t(long j) {
        this.e = j;
    }

    public final void u(long j) {
        if (j < 500) {
            return;
        }
        this.g = j;
    }

    public final void v(long j) {
        if (j < 52428800) {
            j = 52428800;
        }
        this.h = j;
    }

    public final void w(String str) {
        this.c = str;
    }

    public g2b() {
        this.a = 1761607680L;
        this.d = "";
        this.e = 8388608L;
        this.f = 604800000L;
        this.g = 500L;
        this.h = 52428800L;
        this.i = "0123456789012345".getBytes();
        this.j = "0123456789012345".getBytes();
        this.k = 50000;
    }
}
