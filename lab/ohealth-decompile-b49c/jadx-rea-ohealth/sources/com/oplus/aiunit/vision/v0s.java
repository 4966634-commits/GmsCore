package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzhx;
import com.google.android.gms.internal.measurement.zzir;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class v0s implements kks {
    public final zzir a;

    public v0s(zzir zzirVar) {
        zzir zzirVar2 = (zzir) p4s.f(zzirVar, "output");
        this.a = zzirVar2;
        zzirVar2.a = this;
    }

    public static v0s I(zzir zzirVar) {
        v0s v0sVar = zzirVar.a;
        return v0sVar != null ? v0sVar : new v0s(zzirVar);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void A(int i, Object obj, yds ydsVar) throws IOException {
        zzir zzirVar = this.a;
        zzirVar.A0(i, 3);
        ydsVar.a((jas) obj, zzirVar.a);
        zzirVar.A0(i, 4);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void B(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof j4s)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.C0(i, list.get(i2).intValue());
                    i2++;
                }
                return;
            }
            this.a.A0(i, 2);
            int iO0 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iO0 += zzir.o0(list.get(i3).intValue());
            }
            this.a.B0(iO0);
            while (i2 < list.size()) {
                this.a.B0(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        j4s j4sVar = (j4s) list;
        if (!z) {
            while (i2 < j4sVar.size()) {
                this.a.C0(i, j4sVar.a(i2));
                i2++;
            }
            return;
        }
        this.a.A0(i, 2);
        int iO02 = 0;
        for (int i4 = 0; i4 < j4sVar.size(); i4++) {
            iO02 += zzir.o0(j4sVar.a(i4));
        }
        this.a.B0(iO02);
        while (i2 < j4sVar.size()) {
            this.a.B0(j4sVar.a(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void C(int i, List<?> list, yds ydsVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            A(i, list.get(i2), ydsVar);
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void D(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (!(list instanceof y7s)) {
            while (i2 < list.size()) {
                this.a.O(i, list.get(i2));
                i2++;
            }
            return;
        }
        y7s y7sVar = (y7s) list;
        while (i2 < list.size()) {
            Object objZza = y7sVar.zza(i2);
            if (objZza instanceof String) {
                this.a.O(i, (String) objZza);
            } else {
                this.a.X(i, (zzhx) objZza);
            }
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final <K, V> void E(int i, o9s<K, V> o9sVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.a.A0(i, 2);
            this.a.B0(d9s.a(o9sVar, entry.getKey(), entry.getValue()));
            d9s.b(this.a, o9sVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void F(int i, List<zzhx> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.X(i, list.get(i2));
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void G(int i, List<?> list, yds ydsVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            z(i, list.get(i2), ydsVar);
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void H(int i, zzhx zzhxVar) throws IOException {
        this.a.X(i, zzhxVar);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void a(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof j4s)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.t0(i, list.get(i2).intValue());
                    i2++;
                }
                return;
            }
            this.a.A0(i, 2);
            int iE = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iE += zzir.e(list.get(i3).intValue());
            }
            this.a.B0(iE);
            while (i2 < list.size()) {
                this.a.x0(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        j4s j4sVar = (j4s) list;
        if (!z) {
            while (i2 < j4sVar.size()) {
                this.a.t0(i, j4sVar.a(i2));
                i2++;
            }
            return;
        }
        this.a.A0(i, 2);
        int iE2 = 0;
        for (int i4 = 0; i4 < j4sVar.size(); i4++) {
            iE2 += zzir.e(j4sVar.a(i4));
        }
        this.a.B0(iE2);
        while (i2 < j4sVar.size()) {
            this.a.x0(j4sVar.a(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void b(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof r8s)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.q0(i, list.get(i2).longValue());
                    i2++;
                }
                return;
            }
            this.a.A0(i, 2);
            int iE0 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iE0 += zzir.e0(list.get(i3).longValue());
            }
            this.a.B0(iE0);
            while (i2 < list.size()) {
                this.a.r0(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        r8s r8sVar = (r8s) list;
        if (!z) {
            while (i2 < r8sVar.size()) {
                this.a.q0(i, r8sVar.zzb(i2));
                i2++;
            }
            return;
        }
        this.a.A0(i, 2);
        int iE02 = 0;
        for (int i4 = 0; i4 < r8sVar.size(); i4++) {
            iE02 += zzir.e0(r8sVar.zzb(i4));
        }
        this.a.B0(iE02);
        while (i2 < r8sVar.size()) {
            this.a.r0(r8sVar.zzb(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void c(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof r8s)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.m0(i, list.get(i2).longValue());
                    i2++;
                }
                return;
            }
            this.a.A0(i, 2);
            int iW = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iW += zzir.W(list.get(i3).longValue());
            }
            this.a.B0(iW);
            while (i2 < list.size()) {
                this.a.n0(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        r8s r8sVar = (r8s) list;
        if (!z) {
            while (i2 < r8sVar.size()) {
                this.a.m0(i, r8sVar.zzb(i2));
                i2++;
            }
            return;
        }
        this.a.A0(i, 2);
        int iW2 = 0;
        for (int i4 = 0; i4 < r8sVar.size(); i4++) {
            iW2 += zzir.W(r8sVar.zzb(i4));
        }
        this.a.B0(iW2);
        while (i2 < r8sVar.size()) {
            this.a.n0(r8sVar.zzb(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void d(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof j4s)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.t0(i, list.get(i2).intValue());
                    i2++;
                }
                return;
            }
            this.a.A0(i, 2);
            int iT = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iT += zzir.T(list.get(i3).intValue());
            }
            this.a.B0(iT);
            while (i2 < list.size()) {
                this.a.x0(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        j4s j4sVar = (j4s) list;
        if (!z) {
            while (i2 < j4sVar.size()) {
                this.a.t0(i, j4sVar.a(i2));
                i2++;
            }
            return;
        }
        this.a.A0(i, 2);
        int iT2 = 0;
        for (int i4 = 0; i4 < j4sVar.size(); i4++) {
            iT2 += zzir.T(j4sVar.a(i4));
        }
        this.a.B0(iT2);
        while (i2 < j4sVar.size()) {
            this.a.x0(j4sVar.a(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void e(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof r8s)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.u0(i, list.get(i2).longValue());
                    i2++;
                }
                return;
            }
            this.a.A0(i, 2);
            int iJ0 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iJ0 += zzir.j0(list.get(i3).longValue());
            }
            this.a.B0(iJ0);
            while (i2 < list.size()) {
                this.a.v0(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        r8s r8sVar = (r8s) list;
        if (!z) {
            while (i2 < r8sVar.size()) {
                this.a.u0(i, r8sVar.zzb(i2));
                i2++;
            }
            return;
        }
        this.a.A0(i, 2);
        int iJ02 = 0;
        for (int i4 = 0; i4 < r8sVar.size(); i4++) {
            iJ02 += zzir.j0(r8sVar.zzb(i4));
        }
        this.a.B0(iJ02);
        while (i2 < r8sVar.size()) {
            this.a.v0(r8sVar.zzb(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void f(int i, boolean z) throws IOException {
        this.a.P(i, z);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void g(int i, long j) throws IOException {
        this.a.u0(i, j);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void h(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof cwr)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.P(i, list.get(i2).booleanValue());
                    i2++;
                }
                return;
            }
            this.a.A0(i, 2);
            int iV = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iV += zzir.v(list.get(i3).booleanValue());
            }
            this.a.B0(iV);
            while (i2 < list.size()) {
                this.a.S(list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        cwr cwrVar = (cwr) list;
        if (!z) {
            while (i2 < cwrVar.size()) {
                this.a.P(i, cwrVar.b(i2));
                i2++;
            }
            return;
        }
        this.a.A0(i, 2);
        int iV2 = 0;
        for (int i4 = 0; i4 < cwrVar.size(); i4++) {
            iV2 += zzir.v(cwrVar.b(i4));
        }
        this.a.B0(iV2);
        while (i2 < cwrVar.size()) {
            this.a.S(cwrVar.b(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void i(int i, Object obj) throws IOException {
        if (obj instanceof zzhx) {
            this.a.f0(i, (zzhx) obj);
        } else {
            this.a.N(i, (jas) obj);
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void j(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof i1s)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.L(i, list.get(i2).doubleValue());
                    i2++;
                }
                return;
            }
            this.a.A0(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += zzir.c(list.get(i3).doubleValue());
            }
            this.a.B0(iC);
            while (i2 < list.size()) {
                this.a.J(list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        i1s i1sVar = (i1s) list;
        if (!z) {
            while (i2 < i1sVar.size()) {
                this.a.L(i, i1sVar.b(i2));
                i2++;
            }
            return;
        }
        this.a.A0(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < i1sVar.size(); i4++) {
            iC2 += zzir.c(i1sVar.b(i4));
        }
        this.a.B0(iC2);
        while (i2 < i1sVar.size()) {
            this.a.J(i1sVar.b(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void k(int i, int i2) throws IOException {
        this.a.t0(i, i2);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void l(int i, long j) throws IOException {
        this.a.m0(i, j);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void m(int i, double d) throws IOException {
        this.a.L(i, d);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void n(int i, float f) throws IOException {
        this.a.M(i, f);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void o(int i, int i2) throws IOException {
        this.a.C0(i, i2);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void p(int i, int i2) throws IOException {
        this.a.p0(i, i2);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void q(int i, int i2) throws IOException {
        this.a.y0(i, i2);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void r(int i, long j) throws IOException {
        this.a.u0(i, j);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void s(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof j4s)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.p0(i, list.get(i2).intValue());
                    i2++;
                }
                return;
            }
            this.a.A0(i, 2);
            int iB0 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB0 += zzir.b0(list.get(i3).intValue());
            }
            this.a.B0(iB0);
            while (i2 < list.size()) {
                this.a.s0(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        j4s j4sVar = (j4s) list;
        if (!z) {
            while (i2 < j4sVar.size()) {
                this.a.p0(i, j4sVar.a(i2));
                i2++;
            }
            return;
        }
        this.a.A0(i, 2);
        int iB02 = 0;
        for (int i4 = 0; i4 < j4sVar.size(); i4++) {
            iB02 += zzir.b0(j4sVar.a(i4));
        }
        this.a.B0(iB02);
        while (i2 < j4sVar.size()) {
            this.a.s0(j4sVar.a(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void t(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof r8s)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.u0(i, list.get(i2).longValue());
                    i2++;
                }
                return;
            }
            this.a.A0(i, 2);
            int iF = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iF += zzir.F(list.get(i3).longValue());
            }
            this.a.B0(iF);
            while (i2 < list.size()) {
                this.a.v0(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        r8s r8sVar = (r8s) list;
        if (!z) {
            while (i2 < r8sVar.size()) {
                this.a.u0(i, r8sVar.zzb(i2));
                i2++;
            }
            return;
        }
        this.a.A0(i, 2);
        int iF2 = 0;
        for (int i4 = 0; i4 < r8sVar.size(); i4++) {
            iF2 += zzir.F(r8sVar.zzb(i4));
        }
        this.a.B0(iF2);
        while (i2 < r8sVar.size()) {
            this.a.v0(r8sVar.zzb(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void u(int i, String str) throws IOException {
        this.a.O(i, str);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void v(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof j4s)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.y0(i, list.get(i2).intValue());
                    i2++;
                }
                return;
            }
            this.a.A0(i, 2);
            int iG0 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iG0 += zzir.g0(list.get(i3).intValue());
            }
            this.a.B0(iG0);
            while (i2 < list.size()) {
                this.a.z0(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        j4s j4sVar = (j4s) list;
        if (!z) {
            while (i2 < j4sVar.size()) {
                this.a.y0(i, j4sVar.a(i2));
                i2++;
            }
            return;
        }
        this.a.A0(i, 2);
        int iG02 = 0;
        for (int i4 = 0; i4 < j4sVar.size(); i4++) {
            iG02 += zzir.g0(j4sVar.a(i4));
        }
        this.a.B0(iG02);
        while (i2 < j4sVar.size()) {
            this.a.z0(j4sVar.a(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void w(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof r8s)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.m0(i, list.get(i2).longValue());
                    i2++;
                }
                return;
            }
            this.a.A0(i, 2);
            int iP = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iP += zzir.p(list.get(i3).longValue());
            }
            this.a.B0(iP);
            while (i2 < list.size()) {
                this.a.n0(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        r8s r8sVar = (r8s) list;
        if (!z) {
            while (i2 < r8sVar.size()) {
                this.a.m0(i, r8sVar.zzb(i2));
                i2++;
            }
            return;
        }
        this.a.A0(i, 2);
        int iP2 = 0;
        for (int i4 = 0; i4 < r8sVar.size(); i4++) {
            iP2 += zzir.p(r8sVar.zzb(i4));
        }
        this.a.B0(iP2);
        while (i2 < r8sVar.size()) {
            this.a.n0(r8sVar.zzb(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void x(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof j4s)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.p0(i, list.get(i2).intValue());
                    i2++;
                }
                return;
            }
            this.a.A0(i, 2);
            int iZ = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZ += zzir.z(list.get(i3).intValue());
            }
            this.a.B0(iZ);
            while (i2 < list.size()) {
                this.a.s0(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        j4s j4sVar = (j4s) list;
        if (!z) {
            while (i2 < j4sVar.size()) {
                this.a.p0(i, j4sVar.a(i2));
                i2++;
            }
            return;
        }
        this.a.A0(i, 2);
        int iZ2 = 0;
        for (int i4 = 0; i4 < j4sVar.size(); i4++) {
            iZ2 += zzir.z(j4sVar.a(i4));
        }
        this.a.B0(iZ2);
        while (i2 < j4sVar.size()) {
            this.a.s0(j4sVar.a(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void y(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof o3s)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.M(i, list.get(i2).floatValue());
                    i2++;
                }
                return;
            }
            this.a.A0(i, 2);
            int iD = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iD += zzir.d(list.get(i3).floatValue());
            }
            this.a.B0(iD);
            while (i2 < list.size()) {
                this.a.K(list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        o3s o3sVar = (o3s) list;
        if (!z) {
            while (i2 < o3sVar.size()) {
                this.a.M(i, o3sVar.b(i2));
                i2++;
            }
            return;
        }
        this.a.A0(i, 2);
        int iD2 = 0;
        for (int i4 = 0; i4 < o3sVar.size(); i4++) {
            iD2 += zzir.d(o3sVar.b(i4));
        }
        this.a.B0(iD2);
        while (i2 < o3sVar.size()) {
            this.a.K(o3sVar.b(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void z(int i, Object obj, yds ydsVar) throws IOException {
        this.a.Y(i, (jas) obj, ydsVar);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final int zza() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void zzb(int i, int i2) throws IOException {
        this.a.p0(i, i2);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void zzc(int i, int i2) throws IOException {
        this.a.t0(i, i2);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void zzd(int i, long j) throws IOException {
        this.a.q0(i, j);
    }

    @Override // com.oplus.aiunit.vision.kks
    @Deprecated
    public final void zza(int i) throws IOException {
        this.a.A0(i, 4);
    }

    @Override // com.oplus.aiunit.vision.kks
    @Deprecated
    public final void zzb(int i) throws IOException {
        this.a.A0(i, 3);
    }

    @Override // com.oplus.aiunit.vision.kks
    public final void zzc(int i, long j) throws IOException {
        this.a.m0(i, j);
    }
}
