package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class bgr {

    @Nullable
    public Long A;

    @Nullable
    public Long B;
    public long C;

    @Nullable
    public String D;
    public int E;
    public int F;
    public long G;
    public String H;
    public long I;
    public long J;
    public long K;
    public long L;
    public long M;
    public long N;

    @Nullable
    public String O;
    public boolean P;
    public long Q;
    public long R;
    public final bur a;
    public final String b;

    @Nullable
    public String c;

    @Nullable
    public String d;

    @Nullable
    public String e;

    @Nullable
    public String f;
    public long g;
    public long h;
    public long i;

    @Nullable
    public String j;
    public long k;

    @Nullable
    public String l;
    public long m;
    public long n;
    public boolean o;
    public boolean p;

    @Nullable
    public String q;

    @Nullable
    public Boolean r;
    public long s;

    @Nullable
    public List<String> t;

    @Nullable
    public String u;
    public boolean v;
    public long w;
    public long x;
    public int y;
    public boolean z;

    @WorkerThread
    public bgr(bur burVar, String str) {
        ise.l(burVar);
        ise.f(str);
        this.a = burVar;
        this.b = str;
        burVar.zzl().i();
    }

    @WorkerThread
    public final boolean A() {
        this.a.zzl().i();
        return this.P;
    }

    @WorkerThread
    public final void A0(long j) {
        this.a.zzl().i();
        this.P |= this.h != j;
        this.h = j;
    }

    @WorkerThread
    public final boolean B() {
        this.a.zzl().i();
        return this.v;
    }

    @WorkerThread
    public final long B0() {
        this.a.zzl().i();
        return this.i;
    }

    @WorkerThread
    public final boolean C() {
        this.a.zzl().i();
        return this.z;
    }

    @WorkerThread
    public final void C0(long j) {
        this.a.zzl().i();
        this.P |= this.x != j;
        this.x = j;
    }

    @WorkerThread
    public final int D() {
        this.a.zzl().i();
        return this.F;
    }

    @WorkerThread
    public final long D0() {
        this.a.zzl().i();
        return this.g;
    }

    @WorkerThread
    public final void E(int i) {
        this.a.zzl().i();
        this.P |= this.F != i;
        this.F = i;
    }

    @WorkerThread
    public final void E0(long j) {
        this.a.zzl().i();
        this.P |= this.w != j;
        this.w = j;
    }

    @WorkerThread
    public final void F(long j) {
        this.a.zzl().i();
        this.P |= this.k != j;
        this.k = j;
    }

    @WorkerThread
    public final long F0() {
        this.a.zzl().i();
        return this.h;
    }

    @WorkerThread
    public final void G(@Nullable Long l) {
        this.a.zzl().i();
        this.P |= !Objects.equals(this.B, l);
        this.B = l;
    }

    @WorkerThread
    public final long G0() {
        this.a.zzl().i();
        return this.x;
    }

    @WorkerThread
    public final void H(@Nullable String str) {
        this.a.zzl().i();
        this.P |= !Objects.equals(this.c, str);
        this.c = str;
    }

    @WorkerThread
    public final long H0() {
        this.a.zzl().i();
        return this.w;
    }

    @WorkerThread
    public final void I(boolean z) {
        this.a.zzl().i();
        this.P |= this.o != z;
        this.o = z;
    }

    @Nullable
    @WorkerThread
    public final Boolean I0() {
        this.a.zzl().i();
        return this.r;
    }

    @WorkerThread
    public final int J() {
        this.a.zzl().i();
        return this.E;
    }

    @Nullable
    @WorkerThread
    public final Long J0() {
        this.a.zzl().i();
        return this.A;
    }

    @WorkerThread
    public final void K(int i) {
        this.a.zzl().i();
        this.P |= this.E != i;
        this.E = i;
    }

    @Nullable
    @WorkerThread
    public final Long K0() {
        this.a.zzl().i();
        return this.B;
    }

    @WorkerThread
    public final void L(long j) {
        this.a.zzl().i();
        this.P |= this.C != j;
        this.C = j;
    }

    @WorkerThread
    public final void M(@Nullable String str) {
        this.a.zzl().i();
        this.P |= !Objects.equals(this.l, str);
        this.l = str;
    }

    @WorkerThread
    public final void N(boolean z) {
        this.a.zzl().i();
        this.P |= this.v != z;
        this.v = z;
    }

    @WorkerThread
    public final long O() {
        this.a.zzl().i();
        return 0L;
    }

    @WorkerThread
    public final void P(long j) {
        this.a.zzl().i();
        this.P |= this.Q != j;
        this.Q = j;
    }

    @WorkerThread
    public final void Q(@Nullable String str) {
        this.a.zzl().i();
        this.P |= !Objects.equals(this.j, str);
        this.j = str;
    }

    @WorkerThread
    public final void R(boolean z) {
        this.a.zzl().i();
        this.P |= this.z != z;
        this.z = z;
    }

    @WorkerThread
    public final long S() {
        this.a.zzl().i();
        return this.k;
    }

    @WorkerThread
    public final void T(long j) {
        this.a.zzl().i();
        this.P |= this.L != j;
        this.L = j;
    }

    @WorkerThread
    public final void U(@Nullable String str) {
        this.a.zzl().i();
        this.P |= !Objects.equals(this.f, str);
        this.f = str;
    }

    @WorkerThread
    public final long V() {
        this.a.zzl().i();
        return this.C;
    }

    @WorkerThread
    public final void W(long j) {
        this.a.zzl().i();
        this.P |= this.M != j;
        this.M = j;
    }

    @WorkerThread
    public final void X(@Nullable String str) {
        this.a.zzl().i();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.P |= !Objects.equals(this.d, str);
        this.d = str;
    }

    @WorkerThread
    public final long Y() {
        this.a.zzl().i();
        return this.Q;
    }

    @WorkerThread
    public final void Z(long j) {
        this.a.zzl().i();
        this.P |= this.K != j;
        this.K = j;
    }

    @WorkerThread
    public final int a() {
        this.a.zzl().i();
        return this.y;
    }

    @WorkerThread
    public final void a0(@Nullable String str) {
        this.a.zzl().i();
        this.P |= !Objects.equals(this.O, str);
        this.O = str;
    }

    @WorkerThread
    public final void b(int i) {
        this.a.zzl().i();
        this.P |= this.y != i;
        this.y = i;
    }

    @WorkerThread
    public final long b0() {
        this.a.zzl().i();
        return this.L;
    }

    @WorkerThread
    public final void c(long j) {
        this.a.zzl().i();
        long j2 = this.g + j;
        if (j2 > 2147483647L) {
            this.a.zzj().G().b("Bundle index overflow. appId", nkr.q(this.b));
            j2 = j - 1;
        }
        long j3 = this.G + 1;
        if (j3 > 2147483647L) {
            this.a.zzj().G().b("Delivery index overflow. appId", nkr.q(this.b));
            j3 = 0;
        }
        this.P = true;
        this.g = j2;
        this.G = j3;
    }

    @WorkerThread
    public final void c0(long j) {
        this.a.zzl().i();
        this.P |= this.J != j;
        this.J = j;
    }

    @WorkerThread
    public final void d(@Nullable Boolean bool) {
        this.a.zzl().i();
        this.P |= !Objects.equals(this.r, bool);
        this.r = bool;
    }

    @WorkerThread
    public final void d0(@Nullable String str) {
        this.a.zzl().i();
        this.P |= !Objects.equals(this.e, str);
        this.e = str;
    }

    @WorkerThread
    public final void e(@Nullable Long l) {
        this.a.zzl().i();
        this.P |= !Objects.equals(this.A, l);
        this.A = l;
    }

    @WorkerThread
    public final long e0() {
        this.a.zzl().i();
        return this.M;
    }

    @WorkerThread
    public final void f(@Nullable String str) {
        this.a.zzl().i();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.P |= !Objects.equals(this.q, str);
        this.q = str;
    }

    @WorkerThread
    public final void f0(long j) {
        this.a.zzl().i();
        this.P |= this.N != j;
        this.N = j;
    }

    @WorkerThread
    public final void g(@Nullable List<String> list) {
        this.a.zzl().i();
        if (Objects.equals(this.t, list)) {
            return;
        }
        this.P = true;
        this.t = list != null ? new ArrayList(list) : null;
    }

    @WorkerThread
    public final void g0(String str) {
        this.a.zzl().i();
        this.P |= this.H != str;
        this.H = str;
    }

    @WorkerThread
    public final void h(boolean z) {
        this.a.zzl().i();
        this.P |= this.p != z;
        this.p = z;
    }

    @WorkerThread
    public final long h0() {
        this.a.zzl().i();
        return this.K;
    }

    @Nullable
    @WorkerThread
    public final String i() {
        this.a.zzl().i();
        return this.q;
    }

    @WorkerThread
    public final void i0(long j) {
        this.a.zzl().i();
        this.P |= this.I != j;
        this.I = j;
    }

    @Nullable
    @WorkerThread
    public final String j() {
        this.a.zzl().i();
        String str = this.O;
        a0(null);
        return str;
    }

    @WorkerThread
    public final void j0(@Nullable String str) {
        this.a.zzl().i();
        this.P |= !Objects.equals(this.u, str);
        this.u = str;
    }

    @WorkerThread
    public final String k() {
        this.a.zzl().i();
        return this.b;
    }

    @WorkerThread
    public final long k0() {
        this.a.zzl().i();
        return this.J;
    }

    @Nullable
    @WorkerThread
    public final String l() {
        this.a.zzl().i();
        return this.c;
    }

    @WorkerThread
    public final void l0(long j) {
        this.a.zzl().i();
        this.P |= this.n != j;
        this.n = j;
    }

    @Nullable
    @WorkerThread
    public final String m() {
        this.a.zzl().i();
        return this.l;
    }

    @WorkerThread
    public final void m0(@Nullable String str) {
        this.a.zzl().i();
        this.P |= this.D != str;
        this.D = str;
    }

    @Nullable
    @WorkerThread
    public final String n() {
        this.a.zzl().i();
        return this.j;
    }

    @WorkerThread
    public final long n0() {
        this.a.zzl().i();
        return this.N;
    }

    @Nullable
    @WorkerThread
    public final String o() {
        this.a.zzl().i();
        return this.f;
    }

    @WorkerThread
    public final void o0(long j) {
        this.a.zzl().i();
        this.P |= this.s != j;
        this.s = j;
    }

    @Nullable
    @WorkerThread
    public final String p() {
        this.a.zzl().i();
        return this.d;
    }

    @WorkerThread
    public final long p0() {
        this.a.zzl().i();
        return this.I;
    }

    @Nullable
    @WorkerThread
    public final String q() {
        this.a.zzl().i();
        return this.O;
    }

    @WorkerThread
    public final void q0(long j) {
        this.a.zzl().i();
        this.P |= this.R != j;
        this.R = j;
    }

    @Nullable
    @WorkerThread
    public final String r() {
        this.a.zzl().i();
        return this.e;
    }

    @WorkerThread
    public final long r0() {
        this.a.zzl().i();
        return this.n;
    }

    @WorkerThread
    public final String s() {
        this.a.zzl().i();
        return this.H;
    }

    @WorkerThread
    public final void s0(long j) {
        this.a.zzl().i();
        this.P |= this.m != j;
        this.m = j;
    }

    @Nullable
    @WorkerThread
    public final String t() {
        this.a.zzl().i();
        return this.u;
    }

    @WorkerThread
    public final long t0() {
        this.a.zzl().i();
        return this.s;
    }

    @Nullable
    @WorkerThread
    public final String u() {
        this.a.zzl().i();
        return this.D;
    }

    @WorkerThread
    public final void u0(long j) {
        this.a.zzl().i();
        this.P |= this.G != j;
        this.G = j;
    }

    @Nullable
    @WorkerThread
    public final List<String> v() {
        this.a.zzl().i();
        return this.t;
    }

    @WorkerThread
    public final long v0() {
        this.a.zzl().i();
        return this.R;
    }

    @WorkerThread
    public final void w() {
        this.a.zzl().i();
        this.P = false;
    }

    @WorkerThread
    public final void w0(long j) {
        this.a.zzl().i();
        this.P |= this.i != j;
        this.i = j;
    }

    @WorkerThread
    public final void x() {
        this.a.zzl().i();
        long j = this.g + 1;
        if (j > 2147483647L) {
            this.a.zzj().G().b("Bundle index overflow. appId", nkr.q(this.b));
            j = 0;
        }
        this.P = true;
        this.g = j;
    }

    @WorkerThread
    public final long x0() {
        this.a.zzl().i();
        return this.m;
    }

    @WorkerThread
    public final boolean y() {
        this.a.zzl().i();
        return this.p;
    }

    @WorkerThread
    public final void y0(long j) {
        ise.a(j >= 0);
        this.a.zzl().i();
        this.P |= this.g != j;
        this.g = j;
    }

    @WorkerThread
    public final boolean z() {
        this.a.zzl().i();
        return this.o;
    }

    @WorkerThread
    public final long z0() {
        this.a.zzl().i();
        return this.G;
    }
}
