package com.oplus.aiunit.vision;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.measurement.a1;
import com.google.android.gms.internal.measurement.c1;
import com.google.android.gms.internal.measurement.f1;
import com.google.android.gms.internal.measurement.y0;
import com.google.android.gms.internal.measurement.zzfn$zzi;
import com.google.android.gms.internal.measurement.zzfn$zzk;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzin;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class mas extends mls {
    public mas(com.google.android.gms.measurement.internal.n nVar) {
        super(nVar);
    }

    private static String a(String str, String str2) {
        throw new SecurityException("This implementation should not be used.");
    }

    @Override // com.oplus.aiunit.vision.mls
    public final boolean s() {
        return false;
    }

    @WorkerThread
    public final byte[] t(@NonNull zzbf zzbfVar, @Size(min = 1) String str) {
        cns next;
        List<cns> list;
        zzfn$zzi.a aVar;
        Bundle bundle;
        byte[] bArr;
        bgr bgrVar;
        c1.a aVar2;
        vsq vsqVarA;
        long j;
        i();
        this.a.L();
        ise.l(zzbfVar);
        ise.f(str);
        if (!b().y(str, cuq.g0)) {
            zzj().A().b("Generating ScionPayload disabled. packageName", str);
            return new byte[0];
        }
        if (!"_iap".equals(zzbfVar.zza) && !"_iapx".equals(zzbfVar.zza)) {
            zzj().A().c("Generating a payload for this event is not available. package_name, event_name", str, zzbfVar.zza);
            return null;
        }
        zzfn$zzi.a aVarJ = zzfn$zzi.J();
        l().S0();
        try {
            bgr bgrVarC0 = l().C0(str);
            if (bgrVarC0 == null) {
                zzj().A().b("Log and bundle not available. package_name", str);
                return new byte[0];
            }
            if (!bgrVarC0.z()) {
                zzj().A().b("Log and bundle disabled. package_name", str);
                return new byte[0];
            }
            c1.a aVarR0 = com.google.android.gms.internal.measurement.c1.C3().s0(1).R0("android");
            if (!TextUtils.isEmpty(bgrVarC0.k())) {
                aVarR0.M(bgrVarC0.k());
            }
            if (!TextUtils.isEmpty(bgrVarC0.m())) {
                aVarR0.c0((String) ise.l(bgrVarC0.m()));
            }
            if (!TextUtils.isEmpty(bgrVarC0.n())) {
                aVarR0.i0((String) ise.l(bgrVarC0.n()));
            }
            if (bgrVarC0.S() != -2147483648L) {
                aVarR0.f0((int) bgrVarC0.S());
            }
            aVarR0.l0(bgrVarC0.x0()).a0(bgrVarC0.t0());
            String strP = bgrVarC0.p();
            String strI = bgrVarC0.i();
            if (!TextUtils.isEmpty(strP)) {
                aVarR0.L0(strP);
            } else if (!TextUtils.isEmpty(strI)) {
                aVarR0.D(strI);
            }
            aVarR0.B0(bgrVarC0.H0());
            zzin zzinVarO = this.b.O(str);
            aVarR0.Q(bgrVarC0.r0());
            if (this.a.k() && b().H(aVarR0.X0()) && zzinVarO.A() && !TextUtils.isEmpty(null)) {
                aVarR0.C0(null);
            }
            aVarR0.q0(zzinVarO.y());
            if (zzinVarO.A() && bgrVarC0.y()) {
                Pair<String, Boolean> pairU = n().u(bgrVarC0.k(), zzinVarO);
                if (bgrVarC0.y() && pairU != null && !TextUtils.isEmpty((CharSequence) pairU.first)) {
                    aVarR0.T0(a((String) pairU.first, Long.toString(zzbfVar.zzd)));
                    Object obj = pairU.second;
                    if (obj != null) {
                        aVarR0.V(((Boolean) obj).booleanValue());
                    }
                }
            }
            c().k();
            c1.a aVarY0 = aVarR0.y0(Build.MODEL);
            c().k();
            aVarY0.P0(Build.VERSION.RELEASE).A0((int) c().q()).W0(c().r());
            if (zzinVarO.B() && bgrVarC0.l() != null) {
                aVarR0.U(a((String) ise.l(bgrVarC0.l()), Long.toString(zzbfVar.zzd)));
            }
            if (!TextUtils.isEmpty(bgrVarC0.o())) {
                aVarR0.J0((String) ise.l(bgrVarC0.o()));
            }
            String strK = bgrVarC0.k();
            List<cns> listN0 = l().N0(strK);
            Iterator<cns> it = listN0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if ("_lte".equals(next.c)) {
                    break;
                }
            }
            if (next == null || next.e == null) {
                list = listN0;
                cns cnsVar = new cns(strK, "auto", "_lte", zzb().currentTimeMillis(), 0L);
                list.add(cnsVar);
                l().a0(cnsVar);
            } else {
                list = listN0;
            }
            com.google.android.gms.internal.measurement.f1[] f1VarArr = new com.google.android.gms.internal.measurement.f1[list.size()];
            for (int i = 0; i < list.size(); i++) {
                f1.a aVarV = com.google.android.gms.internal.measurement.f1.V().t(list.get(i).c).v(list.get(i).d);
                j().Q(aVarV, list.get(i).e);
                f1VarArr[i] = (com.google.android.gms.internal.measurement.f1) ((com.google.android.gms.internal.measurement.u1) aVarV.zzag());
            }
            aVarR0.h0(Arrays.asList(f1VarArr));
            j().P(aVarR0);
            this.b.u(bgrVarC0, aVarR0);
            kmr kmrVarB = kmr.b(zzbfVar);
            f().I(kmrVarB.d, l().A0(str));
            f().R(kmrVarB, b().p(str));
            Bundle bundle2 = kmrVarB.d;
            bundle2.putLong("_c", 1L);
            zzj().A().a("Marking in-app purchase as real-time");
            bundle2.putLong("_r", 1L);
            bundle2.putString("_o", zzbfVar.zzc);
            if (f().z0(aVarR0.X0(), bgrVarC0.u())) {
                f().J(bundle2, "_dbg", 1L);
                f().J(bundle2, "_r", 1L);
            }
            vsq vsqVarB0 = l().B0(str, zzbfVar.zza);
            if (vsqVarB0 == null) {
                bgrVar = bgrVarC0;
                bArr = null;
                bundle = bundle2;
                aVar2 = aVarR0;
                aVar = aVarJ;
                vsqVarA = new vsq(str, zzbfVar.zza, 0L, 0L, zzbfVar.zzd, 0L, null, null, null, null);
                j = 0;
            } else {
                aVar = aVarJ;
                bundle = bundle2;
                bArr = null;
                bgrVar = bgrVarC0;
                aVar2 = aVarR0;
                long j2 = vsqVarB0.f;
                vsqVarA = vsqVarB0.a(zzbfVar.zzd);
                j = j2;
            }
            vsq vsqVar = vsqVarA;
            l().P(vsqVar);
            rqq rqqVar = new rqq(this.a, zzbfVar.zzc, str, zzbfVar.zza, zzbfVar.zzd, j, bundle);
            y0.a aVarU = com.google.android.gms.internal.measurement.y0.X().A(rqqVar.d).y(rqqVar.b).u(rqqVar.e);
            Iterator<String> it2 = rqqVar.f.iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                a1.a aVarV2 = com.google.android.gms.internal.measurement.a1.X().v(next2);
                Object objZzc = rqqVar.f.zzc(next2);
                if (objZzc != null) {
                    j().O(aVarV2, objZzc);
                    aVarU.v(aVarV2);
                }
            }
            c1.a aVar3 = aVar2;
            aVar3.x(aVarU).y(zzfn$zzk.E().q(com.google.android.gms.internal.measurement.z0.E().q(vsqVar.c).r(zzbfVar.zza)));
            aVar3.C(k().u(bgrVar.k(), Collections.EMPTY_LIST, aVar3.F(), Long.valueOf(aVarU.D()), Long.valueOf(aVarU.D())));
            if (aVarU.H()) {
                aVar3.x0(aVarU.D()).g0(aVarU.D());
            }
            long jB0 = bgrVar.B0();
            if (jB0 != 0) {
                aVar3.p0(jB0);
            }
            long jF0 = bgrVar.F0();
            if (jF0 != 0) {
                aVar3.t0(jF0);
            } else if (jB0 != 0) {
                aVar3.t0(jB0);
            }
            String strT = bgrVar.t();
            if (css.a() && b().y(str, cuq.u0) && strT != null) {
                aVar3.V0(strT);
            }
            bgrVar.x();
            aVar3.k0((int) bgrVar.D0()).I0(95001L).E0(zzb().currentTimeMillis()).d0(true);
            this.b.y(aVar3.X0(), aVar3);
            zzfn$zzi.a aVar4 = aVar;
            aVar4.r(aVar3);
            bgr bgrVar2 = bgrVar;
            bgrVar2.A0(aVar3.j0());
            bgrVar2.w0(aVar3.e0());
            l().Q(bgrVar2, false, false);
            l().W0();
            try {
                return j().c0(((zzfn$zzi) ((com.google.android.gms.internal.measurement.u1) aVar4.zzag())).j());
            } catch (IOException e) {
                zzj().B().c("Data loss. Failed to bundle and serialize. appId", nkr.q(str), e);
                return bArr;
            }
        } catch (SecurityException e2) {
            zzj().A().b("Resettable device id encryption failed", e2.getMessage());
            return new byte[0];
        } catch (SecurityException e3) {
            zzj().A().b("app instance id encryption failed", e3.getMessage());
            return new byte[0];
        } finally {
            l().U0();
        }
    }
}
