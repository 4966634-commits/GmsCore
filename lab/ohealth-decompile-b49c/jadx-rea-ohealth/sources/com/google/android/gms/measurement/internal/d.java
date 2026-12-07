package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import androidx.collection.LruCache;
import com.google.android.gms.internal.measurement.k0;
import com.google.android.gms.internal.measurement.k1;
import com.google.android.gms.internal.measurement.l0;
import com.google.android.gms.internal.measurement.l1;
import com.google.android.gms.internal.measurement.m0;
import com.google.android.gms.internal.measurement.p0;
import com.google.android.gms.internal.measurement.u1;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzfj$zza;
import com.google.android.gms.internal.measurement.zzjt;
import com.google.android.gms.measurement.internal.zzin;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.arq;
import com.oplus.aiunit.vision.bkq;
import com.oplus.aiunit.vision.elq;
import com.oplus.aiunit.vision.fkq;
import com.oplus.aiunit.vision.foq;
import com.oplus.aiunit.vision.gtr;
import com.oplus.aiunit.vision.h2t;
import com.oplus.aiunit.vision.hkr;
import com.oplus.aiunit.vision.hrq;
import com.oplus.aiunit.vision.hrr;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.jls;
import com.oplus.aiunit.vision.l0s;
import com.oplus.aiunit.vision.lns;
import com.oplus.aiunit.vision.mls;
import com.oplus.aiunit.vision.nkr;
import com.oplus.aiunit.vision.ntr;
import com.oplus.aiunit.vision.qhs;
import com.oplus.aiunit.vision.rnq;
import com.oplus.aiunit.vision.ror;
import com.oplus.aiunit.vision.vws;
import com.oplus.aiunit.vision.wsr;
import com.oplus.aiunit.vision.y93;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class d extends mls implements elq {
    public final Map<String, Map<String, String>> d;

    @VisibleForTesting
    public final Map<String, Set<String>> e;

    @VisibleForTesting
    public final Map<String, Map<String, Boolean>> f;

    @VisibleForTesting
    public final Map<String, Map<String, Boolean>> g;
    public final Map<String, m0> h;
    public final Map<String, Map<String, Integer>> i;

    @VisibleForTesting
    public final LruCache<String, hrq> j;
    public final h2t k;
    public final Map<String, String> l;
    public final Map<String, String> m;
    public final Map<String, String> n;

    public d(n nVar) {
        super(nVar);
        this.d = new ArrayMap();
        this.e = new ArrayMap();
        this.f = new ArrayMap();
        this.g = new ArrayMap();
        this.h = new ArrayMap();
        this.l = new ArrayMap();
        this.m = new ArrayMap();
        this.n = new ArrayMap();
        this.i = new ArrayMap();
        this.j = new hrr(this, 20);
        this.k = new wsr(this);
    }

    public static zzin.zza v(zzfj$zza.zze zzeVar) {
        int i = gtr.b[zzeVar.ordinal()];
        if (i == 1) {
            return zzin.zza.AD_STORAGE;
        }
        if (i == 2) {
            return zzin.zza.ANALYTICS_STORAGE;
        }
        if (i == 3) {
            return zzin.zza.AD_USER_DATA;
        }
        if (i != 4) {
            return null;
        }
        return zzin.zza.AD_PERSONALIZATION;
    }

    public static /* synthetic */ hrq x(d dVar, String str) {
        dVar.p();
        ise.f(str);
        if (!dVar.S(str)) {
            return null;
        }
        if (!dVar.h.containsKey(str) || dVar.h.get(str) == null) {
            dVar.c0(str);
        } else {
            dVar.B(str, dVar.h.get(str));
        }
        return dVar.j.snapshot().get(str);
    }

    public static Map<String, String> y(m0 m0Var) {
        ArrayMap arrayMap = new ArrayMap();
        if (m0Var != null) {
            for (p0 p0Var : m0Var.U()) {
                arrayMap.put(p0Var.F(), p0Var.G());
            }
        }
        return arrayMap;
    }

    public final void A(String str, m0.a aVar) {
        HashSet hashSet = new HashSet();
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        ArrayMap arrayMap3 = new ArrayMap();
        if (aVar != null) {
            Iterator<k0> it = aVar.w().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().F());
            }
            for (int i = 0; i < aVar.q(); i++) {
                l0.a aVarW = aVar.r(i).w();
                if (aVarW.s().isEmpty()) {
                    zzj().G().a("EventConfig contained null event name");
                } else {
                    String strS = aVarW.s();
                    String strB = l0s.b(aVarW.s());
                    if (!TextUtils.isEmpty(strB)) {
                        aVarW = aVarW.r(strB);
                        aVar.s(i, aVarW);
                    }
                    if (aVarW.u() && aVarW.zzc()) {
                        arrayMap.put(strS, Boolean.TRUE);
                    }
                    if (aVarW.v() && aVarW.t()) {
                        arrayMap2.put(aVarW.s(), Boolean.TRUE);
                    }
                    if (aVarW.w()) {
                        if (aVarW.q() < 2 || aVarW.q() > 65535) {
                            zzj().G().c("Invalid sampling rate. Event name, sample rate", aVarW.s(), Integer.valueOf(aVarW.q()));
                        } else {
                            arrayMap3.put(aVarW.s(), Integer.valueOf(aVarW.q()));
                        }
                    }
                }
            }
        }
        this.e.put(str, hashSet);
        this.f.put(str, arrayMap);
        this.g.put(str, arrayMap2);
        this.i.put(str, arrayMap3);
    }

    @WorkerThread
    public final void B(final String str, m0 m0Var) {
        if (m0Var.l() == 0) {
            this.j.remove(str);
            return;
        }
        zzj().F().b("EES programs found", Integer.valueOf(m0Var.l()));
        l1 l1Var = m0Var.T().get(0);
        try {
            hrq hrqVar = new hrq();
            hrqVar.c("internal.remoteConfig", new Callable() { // from class: com.oplus.aiunit.vision.crr
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new bhs("internal.remoteConfig", new qsr(this.i, str));
                }
            });
            hrqVar.c("internal.appMetadata", new Callable() { // from class: com.oplus.aiunit.vision.xqr
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final com.google.android.gms.measurement.internal.d dVar = this.i;
                    final String str2 = str;
                    return new n5t("internal.appMetadata", new Callable() { // from class: com.oplus.aiunit.vision.oqr
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            com.google.android.gms.measurement.internal.d dVar2 = dVar;
                            String str3 = str2;
                            bgr bgrVarC0 = dVar2.l().C0(str3);
                            HashMap map = new HashMap();
                            map.put("platform", "android");
                            map.put(DBTableConstants.DisturbSleep.PACKAGE_NAME, str3);
                            map.put("gmp_version", 95001L);
                            if (bgrVarC0 != null) {
                                String strN = bgrVarC0.n();
                                if (strN != null) {
                                    map.put(DBTableConstants.ECGRecordTable.APPVERSION, strN);
                                }
                                map.put("app_version_int", Long.valueOf(bgrVarC0.S()));
                                map.put("dynamite_version", Long.valueOf(bgrVarC0.t0()));
                            }
                            return map;
                        }
                    });
                }
            });
            hrqVar.c("internal.logger", new Callable() { // from class: com.oplus.aiunit.vision.ksr
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new ovs(this.i.k);
                }
            });
            hrqVar.b(l1Var);
            this.j.put(str, hrqVar);
            zzj().F().c("EES program loaded for appId, activities", str, Integer.valueOf(l1Var.E().l()));
            Iterator<k1> it = l1Var.E().G().iterator();
            while (it.hasNext()) {
                zzj().F().b("EES program activity", it.next().F());
            }
        } catch (zzc unused) {
            zzj().B().b("Failed to load EES program. appId", str);
        }
    }

    @WorkerThread
    public final boolean C(String str, byte[] bArr, String str2, String str3) {
        p();
        i();
        ise.f(str);
        m0.a aVarW = u(str, bArr).w();
        if (aVarW == null) {
            return false;
        }
        A(str, aVarW);
        B(str, (m0) ((u1) aVarW.zzag()));
        this.h.put(str, (m0) ((u1) aVarW.zzag()));
        this.l.put(str, aVarW.u());
        this.m.put(str, str2);
        this.n.put(str, str3);
        this.d.put(str, y((m0) ((u1) aVarW.zzag())));
        l().V(str, new ArrayList(aVarW.v()));
        try {
            aVarW.t();
            bArr = ((m0) ((u1) aVarW.zzag())).j();
        } catch (RuntimeException e) {
            zzj().G().c("Unable to serialize reduced-size config. Storing full config instead. appId", nkr.q(str), e);
        }
        rnq rnqVarL = l();
        ise.f(str);
        rnqVarL.i();
        rnqVarL.p();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        contentValues.put("e_tag", str3);
        try {
            if (rnqVarL.w().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                rnqVarL.zzj().B().b("Failed to update remote config (got 0). appId", nkr.q(str));
            }
        } catch (SQLiteException e2) {
            rnqVarL.zzj().B().c("Error storing remote config. appId", nkr.q(str), e2);
        }
        this.h.put(str, (m0) ((u1) aVarW.zzag()));
        return true;
    }

    @WorkerThread
    public final int D(String str, String str2) {
        Integer num;
        i();
        c0(str);
        Map<String, Integer> map = this.i.get(str);
        if (map == null || (num = map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    @WorkerThread
    public final zzfj$zza E(String str) {
        i();
        c0(str);
        m0 m0VarG = G(str);
        if (m0VarG == null || !m0VarG.W()) {
            return null;
        }
        return m0VarG.K();
    }

    @WorkerThread
    public final zzin.zza F(String str, zzin.zza zzaVar) {
        i();
        c0(str);
        zzfj$zza zzfj_zzaE = E(str);
        if (zzfj_zzaE == null) {
            return null;
        }
        for (zzfj$zza.c cVar : zzfj_zzaE.I()) {
            if (zzaVar == v(cVar.G())) {
                return v(cVar.F());
            }
        }
        return null;
    }

    @WorkerThread
    public final m0 G(String str) {
        p();
        i();
        ise.f(str);
        c0(str);
        return this.h.get(str);
    }

    @WorkerThread
    public final boolean H(String str, zzin.zza zzaVar) {
        i();
        c0(str);
        zzfj$zza zzfj_zzaE = E(str);
        if (zzfj_zzaE == null) {
            return false;
        }
        Iterator<zzfj$zza.b> it = zzfj_zzaE.H().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zzfj$zza.b next = it.next();
            if (zzaVar == v(next.G())) {
                if (next.F() == zzfj$zza.zzd.GRANTED) {
                    return true;
                }
            }
        }
        return false;
    }

    @WorkerThread
    public final boolean I(String str, String str2) {
        Boolean bool;
        i();
        c0(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.g.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @WorkerThread
    public final String J(String str) {
        i();
        return this.n.get(str);
    }

    @WorkerThread
    public final boolean K(String str, String str2) {
        Boolean bool;
        i();
        c0(str);
        if (T(str) && lns.E0(str2)) {
            return true;
        }
        if (V(str) && lns.G0(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.f.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @WorkerThread
    public final String L(String str) {
        i();
        return this.m.get(str);
    }

    @WorkerThread
    public final String M(String str) {
        i();
        c0(str);
        return this.l.get(str);
    }

    @WorkerThread
    public final Set<String> N(String str) {
        i();
        c0(str);
        return this.e.get(str);
    }

    @WorkerThread
    public final SortedSet<String> O(String str) {
        i();
        c0(str);
        TreeSet treeSet = new TreeSet();
        zzfj$zza zzfj_zzaE = E(str);
        if (zzfj_zzaE != null) {
            Iterator<zzfj$zza.d> it = zzfj_zzaE.G().iterator();
            while (it.hasNext()) {
                treeSet.add(it.next().F());
            }
        }
        return treeSet;
    }

    @WorkerThread
    public final void P(String str) {
        i();
        this.m.put(str, null);
    }

    @WorkerThread
    public final void Q(String str) {
        i();
        this.h.remove(str);
    }

    @WorkerThread
    public final boolean R(String str) {
        i();
        m0 m0VarG = G(str);
        if (m0VarG == null) {
            return false;
        }
        return m0VarG.V();
    }

    public final boolean S(String str) {
        m0 m0Var;
        return (TextUtils.isEmpty(str) || (m0Var = this.h.get(str)) == null || m0Var.l() == 0) ? false : true;
    }

    public final boolean T(String str) {
        return "1".equals(a(str, "measurement.upload.blacklist_internal"));
    }

    @WorkerThread
    public final boolean U(String str) {
        i();
        c0(str);
        zzfj$zza zzfj_zzaE = E(str);
        return zzfj_zzaE == null || !zzfj_zzaE.L() || zzfj_zzaE.K();
    }

    public final boolean V(String str) {
        return "1".equals(a(str, "measurement.upload.blacklist_public"));
    }

    @WorkerThread
    public final boolean W(String str) {
        i();
        c0(str);
        return this.e.get(str) != null && this.e.get(str).contains("app_instance_id");
    }

    @WorkerThread
    public final boolean X(String str) {
        i();
        c0(str);
        if (this.e.get(str) != null) {
            return this.e.get(str).contains("device_model") || this.e.get(str).contains("device_info");
        }
        return false;
    }

    @WorkerThread
    public final boolean Y(String str) {
        i();
        c0(str);
        return this.e.get(str) != null && this.e.get(str).contains("enhanced_user_id");
    }

    @WorkerThread
    public final boolean Z(String str) {
        i();
        c0(str);
        return this.e.get(str) != null && this.e.get(str).contains("google_signals");
    }

    @Override // com.oplus.aiunit.vision.elq
    @WorkerThread
    public final String a(String str, String str2) {
        i();
        c0(str);
        Map<String, String> map = this.d.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    @WorkerThread
    public final boolean a0(String str) {
        i();
        c0(str);
        if (this.e.get(str) != null) {
            return this.e.get(str).contains(DBTableConstants.UserBoundDeviceTable.OS_VERSION) || this.e.get(str).contains("device_info");
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ fkq b() {
        return super.b();
    }

    @WorkerThread
    public final boolean b0(String str) {
        i();
        c0(str);
        return this.e.get(str) != null && this.e.get(str).contains("user_id");
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ arq c() {
        return super.c();
    }

    @WorkerThread
    public final void c0(String str) {
        p();
        i();
        ise.f(str);
        if (this.h.get(str) == null) {
            foq foqVarE0 = l().E0(str);
            if (foqVarE0 != null) {
                m0.a aVarW = u(str, foqVarE0.a).w();
                A(str, aVarW);
                this.d.put(str, y((m0) ((u1) aVarW.zzag())));
                this.h.put(str, (m0) ((u1) aVarW.zzag()));
                B(str, (m0) ((u1) aVarW.zzag()));
                this.l.put(str, aVarW.u());
                this.m.put(str, foqVarE0.b);
                this.n.put(str, foqVarE0.c);
                return;
            }
            this.d.put(str, null);
            this.f.put(str, null);
            this.e.put(str, null);
            this.g.put(str, null);
            this.h.put(str, null);
            this.l.put(str, null);
            this.m.put(str, null);
            this.n.put(str, null);
            this.i.put(str, null);
        }
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ hkr d() {
        return super.d();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ ror e() {
        return super.e();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ lns f() {
        return super.f();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void h() {
        super.h();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void i() {
        super.i();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ o j() {
        return super.j();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ vws k() {
        return super.k();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ rnq l() {
        return super.l();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ d m() {
        return super.m();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ qhs n() {
        return super.n();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ jls o() {
        return super.o();
    }

    @Override // com.oplus.aiunit.vision.mls
    public final boolean s() {
        return false;
    }

    @WorkerThread
    public final long t(String str) {
        String strA = a(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(strA)) {
            return 0L;
        }
        try {
            return Long.parseLong(strA);
        } catch (NumberFormatException e) {
            this.zzj().G().c("Unable to parse timezone offset. appId", nkr.q(str), e);
            return 0L;
        }
    }

    @WorkerThread
    public final m0 u(String str, byte[] bArr) {
        if (bArr == null) {
            return m0.N();
        }
        try {
            m0 m0Var = (m0) ((u1) ((m0.a) o.D(m0.L(), bArr)).zzag());
            zzj().F().c("Parsed config. version, gmp_app_id", m0Var.a0() ? Long.valueOf(m0Var.J()) : null, m0Var.X() ? m0Var.P() : null);
            return m0Var;
        } catch (zzjt e) {
            zzj().G().c("Unable to merge remote config. appId", nkr.q(str), e);
            return m0.N();
        } catch (RuntimeException e2) {
            zzj().G().c("Unable to merge remote config. appId", nkr.q(str), e2);
            return m0.N();
        }
    }

    @WorkerThread
    public final zziq w(String str, zzin.zza zzaVar) {
        i();
        c0(str);
        zzfj$zza zzfj_zzaE = E(str);
        if (zzfj_zzaE == null) {
            return zziq.UNINITIALIZED;
        }
        for (zzfj$zza.b bVar : zzfj_zzaE.J()) {
            if (v(bVar.G()) == zzaVar) {
                int i = gtr.c[bVar.F().ordinal()];
                return i != 1 ? i != 2 ? zziq.UNINITIALIZED : zziq.GRANTED : zziq.DENIED;
            }
        }
        return zziq.UNINITIALIZED;
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ y93 zzb() {
        return super.zzb();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ bkq zzd() {
        return super.zzd();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ nkr zzj() {
        return super.zzj();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ ntr zzl() {
        return super.zzl();
    }
}
