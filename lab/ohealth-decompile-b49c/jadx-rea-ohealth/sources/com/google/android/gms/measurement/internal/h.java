package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import androidx.core.app.NotificationCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.measurement.internal.zzin;
import com.google.android.gms.measurement.internal.zzmu;
import com.oplus.aiunit.vision.a0s;
import com.oplus.aiunit.vision.arq;
import com.oplus.aiunit.vision.b6s;
import com.oplus.aiunit.vision.bkq;
import com.oplus.aiunit.vision.btr;
import com.oplus.aiunit.vision.bur;
import com.oplus.aiunit.vision.c1s;
import com.oplus.aiunit.vision.c5s;
import com.oplus.aiunit.vision.c8s;
import com.oplus.aiunit.vision.c9s;
import com.oplus.aiunit.vision.chq;
import com.oplus.aiunit.vision.cuq;
import com.oplus.aiunit.vision.d4s;
import com.oplus.aiunit.vision.df3;
import com.oplus.aiunit.vision.dql;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.ems;
import com.oplus.aiunit.vision.f6s;
import com.oplus.aiunit.vision.fkq;
import com.oplus.aiunit.vision.g9s;
import com.oplus.aiunit.vision.h8s;
import com.oplus.aiunit.vision.hkr;
import com.oplus.aiunit.vision.i4s;
import com.oplus.aiunit.vision.i5s;
import com.oplus.aiunit.vision.ins;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.k6s;
import com.oplus.aiunit.vision.l0s;
import com.oplus.aiunit.vision.lns;
import com.oplus.aiunit.vision.m8s;
import com.oplus.aiunit.vision.mzs;
import com.oplus.aiunit.vision.n4s;
import com.oplus.aiunit.vision.n5s;
import com.oplus.aiunit.vision.nkr;
import com.oplus.aiunit.vision.nlr;
import com.oplus.aiunit.vision.nls;
import com.oplus.aiunit.vision.ntr;
import com.oplus.aiunit.vision.oss;
import com.oplus.aiunit.vision.p0s;
import com.oplus.aiunit.vision.pjs;
import com.oplus.aiunit.vision.pps;
import com.oplus.aiunit.vision.q5s;
import com.oplus.aiunit.vision.q6s;
import com.oplus.aiunit.vision.q8s;
import com.oplus.aiunit.vision.ras;
import com.oplus.aiunit.vision.ror;
import com.oplus.aiunit.vision.s4s;
import com.oplus.aiunit.vision.srs;
import com.oplus.aiunit.vision.t7s;
import com.oplus.aiunit.vision.u6s;
import com.oplus.aiunit.vision.u8s;
import com.oplus.aiunit.vision.v3s;
import com.oplus.aiunit.vision.was;
import com.oplus.aiunit.vision.wis;
import com.oplus.aiunit.vision.wjr;
import com.oplus.aiunit.vision.wpq;
import com.oplus.aiunit.vision.x7s;
import com.oplus.aiunit.vision.xcs;
import com.oplus.aiunit.vision.y0s;
import com.oplus.aiunit.vision.y4s;
import com.oplus.aiunit.vision.y5s;
import com.oplus.aiunit.vision.y8s;
import com.oplus.aiunit.vision.y93;
import com.oplus.aiunit.vision.z3s;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import kotlin.Unit;

/* loaded from: classes3.dex */
public final class h extends nlr {

    @VisibleForTesting
    public c9s c;
    public c1s d;
    public final Set<y0s> e;
    public boolean f;
    public final AtomicReference<String> g;
    public final Object h;
    public boolean i;
    public int j;
    public wpq k;
    public PriorityQueue<zzmu> l;

    @GuardedBy("consentLock")
    public zzin m;
    public final AtomicLong n;
    public long o;
    public final mzs p;

    @VisibleForTesting
    public boolean q;
    public wpq r;
    public SharedPreferences.OnSharedPreferenceChangeListener s;
    public wpq t;
    public final ins u;

    public h(bur burVar) {
        super(burVar);
        this.e = new CopyOnWriteArraySet();
        this.h = new Object();
        this.i = false;
        this.j = 1;
        this.q = true;
        this.u = new t7s(this);
        this.g = new AtomicReference<>();
        this.m = zzin.c;
        this.o = -1L;
        this.n = new AtomicLong(0L);
        this.p = new mzs(burVar);
    }

    public static /* synthetic */ void H0(h hVar, int i) {
        if (hVar.k == null) {
            hVar.k = new d4s(hVar, hVar.a);
        }
        hVar.k.b(i * 1000);
    }

    public static /* synthetic */ void I0(h hVar, Bundle bundle) {
        hVar.i();
        hVar.q();
        ise.l(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString(TtmlNode.ATTR_TTS_ORIGIN);
        ise.f(string);
        ise.f(string2);
        ise.l(bundle.get("value"));
        if (!hVar.a.k()) {
            hVar.zzj().F().a("Conditional property not set since app measurement is disabled");
            return;
        }
        zzno zznoVar = new zzno(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            zzbf zzbfVarC = hVar.f().C(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            hVar.o().C(new zzac(bundle.getString("app_id"), string2, zznoVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), hVar.f().C(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), zzbfVarC, bundle.getLong("time_to_live"), hVar.f().C(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }

    public static /* synthetic */ void O(h hVar, Bundle bundle) {
        hVar.i();
        hVar.q();
        ise.l(bundle);
        String strF = ise.f(bundle.getString("name"));
        if (!hVar.a.k()) {
            hVar.zzj().F().a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            hVar.o().C(new zzac(bundle.getString("app_id"), "", new zzno(strF, 0L, null, ""), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), hVar.f().C(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }

    public static /* synthetic */ void P(h hVar, zzin zzinVar, long j, boolean z, boolean z2) {
        hVar.i();
        hVar.q();
        zzin zzinVarH = hVar.e().H();
        if (j <= hVar.o && zzin.l(zzinVarH.b(), zzinVar.b())) {
            hVar.zzj().E().b("Dropped out-of-date consent setting, proposed settings", zzinVar);
            return;
        }
        if (!hVar.e().w(zzinVar)) {
            hVar.zzj().E().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(zzinVar.b()));
            return;
        }
        hVar.zzj().F().b("Setting storage consent. consent", zzinVar);
        hVar.o = j;
        if (hVar.b().o(cuq.M0) && hVar.o().d0()) {
            hVar.o().i0(z);
        } else {
            hVar.o().P(z);
        }
        if (z2) {
            hVar.o().L(new AtomicReference<>());
        }
    }

    public static /* synthetic */ void Q(h hVar, zzin zzinVar, zzin zzinVar2) {
        if (ems.a() && hVar.b().o(cuq.c1)) {
            return;
        }
        zzin.zza zzaVar = zzin.zza.ANALYTICS_STORAGE;
        zzin.zza zzaVar2 = zzin.zza.AD_STORAGE;
        boolean zN = zzinVar.n(zzinVar2, zzaVar, zzaVar2);
        boolean zS = zzinVar.s(zzinVar2, zzaVar, zzaVar2);
        if (zN || zS) {
            hVar.k().D();
        }
    }

    public static int y(String str) {
        ise.f(str);
        return 25;
    }

    public final ArrayList<Bundle> A(String str, String str2) {
        if (zzl().E()) {
            zzj().B().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList<>(0);
        }
        if (bkq.a()) {
            zzj().B().a("Cannot get conditional user properties from main thread");
            return new ArrayList<>(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.a.zzl().q(atomicReference, 5000L, "get conditional user properties", new u6s(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return lns.o0(list);
        }
        zzj().B().b("Timed out waiting for get conditional user properties", null);
        return new ArrayList<>();
    }

    @TargetApi(30)
    @WorkerThread
    public final void A0() {
        zzmu zzmuVarPoll;
        MeasurementManagerFutures measurementManagerFuturesN0;
        i();
        if (u0().isEmpty() || this.i || (zzmuVarPoll = u0().poll()) == null || (measurementManagerFuturesN0 = f().N0()) == null) {
            return;
        }
        this.i = true;
        zzj().F().b("Registering trigger URI", zzmuVarPoll.zza);
        dwa<Unit> dwaVarRegisterTriggerAsync = measurementManagerFuturesN0.registerTriggerAsync(Uri.parse(zzmuVarPoll.zza));
        if (dwaVarRegisterTriggerAsync == null) {
            this.i = false;
            u0().add(zzmuVarPoll);
            return;
        }
        if (!b().o(cuq.H0)) {
            SparseArray<Long> sparseArrayF = e().F();
            sparseArrayF.put(zzmuVarPoll.zzc, Long.valueOf(zzmuVarPoll.zzb));
            e().q(sparseArrayF);
        }
        com.google.common.util.concurrent.f.a(dwaVarRegisterTriggerAsync, new i4s(this, zzmuVarPoll), new v3s(this));
    }

    public final Map<String, Object> B(String str, String str2, boolean z) {
        if (zzl().E()) {
            zzj().B().a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (bkq.a()) {
            zzj().B().a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.a.zzl().q(atomicReference, 5000L, "get user properties", new q6s(this, atomicReference, null, str, str2, z));
        List<zzno> list = (List) atomicReference.get();
        if (list == null) {
            zzj().B().b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.EMPTY_MAP;
        }
        ArrayMap arrayMap = new ArrayMap(list.size());
        for (zzno zznoVar : list) {
            Object objZza = zznoVar.zza();
            if (objZza != null) {
                arrayMap.put(zznoVar.zza, objZza);
            }
        }
        return arrayMap;
    }

    @WorkerThread
    public final void B0() {
        i();
        zzj().A().a("Register tcfPrefChangeListener.");
        if (this.s == null) {
            this.t = new y4s(this, this.a);
            this.s = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.oplus.aiunit.vision.q3s
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                    this.a.F(sharedPreferences, str);
                }
            };
        }
        e().C().registerOnSharedPreferenceChangeListener(this.s);
    }

    public final void C(long j) throws IllegalStateException {
        S0(null);
        zzl().y(new y5s(this, j));
    }

    @WorkerThread
    public final void C0() throws IllegalStateException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        h hVar;
        i();
        String strA = e().o.a();
        if (strA == null) {
            hVar = this;
        } else if ("unset".equals(strA)) {
            hVar = this;
            hVar.e0(zzfjs.zzaA, "_npa", null, zzb().currentTimeMillis());
        } else {
            hVar = this;
            hVar.e0(zzfjs.zzaA, "_npa", Long.valueOf("true".equals(strA) ? 1L : 0L), hVar.zzb().currentTimeMillis());
        }
        if (!hVar.a.k() || !hVar.q) {
            hVar.zzj().A().a("Updating Scion state (FE)");
            hVar.o().Z();
        } else {
            hVar.zzj().A().a("Recording app launch after enabling measurement for the first time (FE)");
            hVar.v0();
            hVar.p().e.a();
            hVar.zzl().y(new n4s(hVar));
        }
    }

    public final void D(long j, boolean z) {
        i();
        q();
        zzj().A().a("Resetting analytics data (FE)");
        wis wisVarP = p();
        wisVarP.i();
        wisVarP.f.b();
        k().D();
        boolean zK = this.a.k();
        ror rorVarE = e();
        rorVarE.g.b(j);
        if (!TextUtils.isEmpty(rorVarE.e().x.a())) {
            rorVarE.x.b(null);
        }
        rorVarE.r.b(0L);
        rorVarE.s.b(0L);
        if (!rorVarE.b().P()) {
            rorVarE.B(!zK);
        }
        rorVarE.y.b(null);
        rorVarE.z.b(0L);
        rorVarE.A.b(null);
        if (z) {
            o().X();
        }
        p().e.a();
        this.q = !zK;
    }

    @WorkerThread
    public final void E(Intent intent) {
        if (oss.a() && b().o(cuq.w0)) {
            Uri data = intent.getData();
            if (data == null) {
                zzj().E().a("Activity intent has no data. Preview Mode was not enabled.");
                return;
            }
            String queryParameter = data.getQueryParameter("sgtm_debug_enable");
            if (queryParameter == null || !queryParameter.equals("1")) {
                zzj().E().a("Preview Mode was not enabled.");
                b().F(null);
                return;
            }
            String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
            if (TextUtils.isEmpty(queryParameter2)) {
                return;
            }
            zzj().E().b("Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
            b().F(queryParameter2);
        }
    }

    @WorkerThread
    public final void E0(long j) {
        D(j, true);
    }

    public final /* synthetic */ void F(SharedPreferences sharedPreferences, String str) {
        if ("IABTCF_TCString".equals(str)) {
            zzj().F().a("IABTCF_TCString change picked up in listener.");
            ((wpq) ise.l(this.t)).b(500L);
        }
    }

    public final void F0(Bundle bundle) throws IllegalStateException {
        G0(bundle, zzb().currentTimeMillis());
    }

    public final /* synthetic */ void G(Bundle bundle) {
        if (bundle == null) {
            e().A.b(new Bundle());
            return;
        }
        Bundle bundleA = e().A.a();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                f();
                if (lns.c0(obj)) {
                    f();
                    lns.T(this.u, 27, null, null, 0);
                }
                zzj().H().c("Invalid default event parameter type. Name, value", str, obj);
            } else if (lns.E0(str)) {
                zzj().H().b("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                bundleA.remove(str);
            } else if (f().g0("param", str, b().m(null, false), obj)) {
                f().J(bundleA, str, obj);
            }
        }
        f();
        if (lns.b0(bundleA, b().B())) {
            f();
            lns.T(this.u, 26, null, null, 0);
            zzj().H().a("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        e().A.b(bundleA);
        o().x(bundleA);
    }

    public final void G0(Bundle bundle, long j) throws IllegalStateException {
        ise.l(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            zzj().G().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        ise.l(bundle2);
        a0s.a(bundle2, "app_id", String.class, null);
        a0s.a(bundle2, TtmlNode.ATTR_TTS_ORIGIN, String.class, null);
        a0s.a(bundle2, "name", String.class, null);
        a0s.a(bundle2, "value", Object.class, null);
        a0s.a(bundle2, "trigger_event_name", String.class, null);
        a0s.a(bundle2, "trigger_timeout", Long.class, 0L);
        a0s.a(bundle2, "timed_out_event_name", String.class, null);
        a0s.a(bundle2, "timed_out_event_params", Bundle.class, null);
        a0s.a(bundle2, "triggered_event_name", String.class, null);
        a0s.a(bundle2, "triggered_event_params", Bundle.class, null);
        a0s.a(bundle2, "time_to_live", Long.class, 0L);
        a0s.a(bundle2, "expired_event_name", String.class, null);
        a0s.a(bundle2, "expired_event_params", Bundle.class, null);
        ise.f(bundle2.getString("name"));
        ise.f(bundle2.getString(TtmlNode.ATTR_TTS_ORIGIN));
        ise.l(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (f().m0(string) != 0) {
            zzj().B().b("Invalid conditional user property name", d().g(string));
            return;
        }
        if (f().r(string, obj) != 0) {
            zzj().B().c("Invalid conditional user property value", d().g(string), obj);
            return;
        }
        Object objV0 = f().v0(string, obj);
        if (objV0 == null) {
            zzj().B().c("Unable to normalize conditional user property value", d().g(string), obj);
            return;
        }
        a0s.b(bundle2, objV0);
        long j2 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j2 > 15552000000L || j2 < 1)) {
            zzj().B().c("Invalid conditional user property timeout", d().g(string), Long.valueOf(j2));
            return;
        }
        long j3 = bundle2.getLong("time_to_live");
        if (j3 > 15552000000L || j3 < 1) {
            zzj().B().c("Invalid conditional user property time to live", d().g(string), Long.valueOf(j3));
        } else {
            zzl().y(new k6s(this, bundle2));
        }
    }

    @VisibleForTesting
    public final void H(Bundle bundle, int i, long j) throws IllegalStateException {
        q();
        String strK = zzin.k(bundle);
        if (strK != null) {
            zzj().H().b("Ignoring invalid consent setting", strK);
            zzj().H().a("Valid consent values are 'granted', 'denied'");
        }
        boolean z = b().o(cuq.N0) && zzl().E();
        zzin zzinVarC = zzin.c(bundle, i);
        if (zzinVarC.C()) {
            M(zzinVarC, j, z);
        }
        b bVarB = b.b(bundle, i);
        if (bVarB.k()) {
            K(bVarB, z);
        }
        Boolean boolE = b.e(bundle);
        if (boolE != null) {
            f0(i == -30 ? "tcf" : zzfjs.zzaA, "allow_personalized_ads", boolE.toString(), false);
        }
    }

    public final /* synthetic */ void I(Bundle bundle, long j) throws IllegalStateException {
        if (TextUtils.isEmpty(k().B())) {
            H(bundle, 0, j);
        } else {
            zzj().H().a("Using developer consent only; google app id found");
        }
    }

    public final void J(zzdd zzddVar) throws IllegalStateException, RemoteException {
        zzl().y(new x7s(this, zzddVar));
    }

    public final void J0(y0s y0sVar) {
        q();
        ise.l(y0sVar);
        if (this.e.remove(y0sVar)) {
            return;
        }
        zzj().G().a("OnEventListener had not been registered");
    }

    public final void K(b bVar, boolean z) throws IllegalStateException {
        y8s y8sVar = new y8s(this, bVar);
        if (!z) {
            zzl().y(y8sVar);
        } else {
            i();
            y8sVar.run();
        }
    }

    public final /* synthetic */ void K0(String str) {
        if (k().F(str)) {
            k().D();
        }
    }

    @WorkerThread
    public final void L(zzin zzinVar) throws IllegalStateException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        i();
        boolean z = (zzinVar.B() && zzinVar.A()) || o().c0();
        if (z != this.a.l()) {
            this.a.r(z);
            Boolean boolJ = e().J();
            if (!z || boolJ == null || boolJ.booleanValue()) {
                W(Boolean.valueOf(z), false);
            }
        }
    }

    public final void L0(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) throws IllegalStateException {
        zzl().y(new n5s(this, str, str2, j, lns.y(bundle), z, z2, z3, str3));
    }

    public final void M(zzin zzinVar, long j, boolean z) throws IllegalStateException {
        zzin zzinVar2;
        boolean z2;
        zzin zzinVarP;
        boolean zU;
        boolean z3;
        q();
        int iB = zzinVar.b();
        if (nls.a() && b().o(cuq.Y0)) {
            if (iB != -10) {
                zziq zziqVarT = zzinVar.t();
                zziq zziqVar = zziq.UNINITIALIZED;
                if (zziqVarT == zziqVar && zzinVar.v() == zziqVar) {
                    zzj().H().a("Ignoring empty consent settings");
                    return;
                }
            }
        } else if (iB != -10 && zzinVar.w() == null && zzinVar.x() == null) {
            zzj().H().a("Discarding empty consent settings");
            return;
        }
        synchronized (this.h) {
            try {
                zzinVar2 = this.m;
                z2 = false;
                if (zzin.l(iB, zzinVar2.b())) {
                    zU = zzinVar.u(this.m);
                    if (zzinVar.B() && !this.m.B()) {
                        z2 = true;
                    }
                    zzinVarP = zzinVar.p(this.m);
                    this.m = zzinVarP;
                    z3 = z2;
                    z2 = true;
                } else {
                    zzinVarP = zzinVar;
                    zU = false;
                    z3 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            zzj().E().b("Ignoring lower-priority consent settings, proposed settings", zzinVarP);
            return;
        }
        long andIncrement = this.n.getAndIncrement();
        if (zU) {
            S0(null);
            u8s u8sVar = new u8s(this, zzinVarP, j, andIncrement, z3, zzinVar2);
            if (!z) {
                zzl().B(u8sVar);
                return;
            } else {
                i();
                u8sVar.run();
                return;
            }
        }
        g9s g9sVar = new g9s(this, zzinVarP, andIncrement, z3, zzinVar2);
        if (z) {
            i();
            g9sVar.run();
        } else if (iB == 30 || iB == -10) {
            zzl().B(g9sVar);
        } else {
            zzl().y(g9sVar);
        }
    }

    public final void M0(String str, String str2, Bundle bundle) throws IllegalStateException {
        d0(str, str2, bundle, true, true, zzb().currentTimeMillis());
    }

    public final void N0(boolean z) {
        if (zza().getApplicationContext() instanceof Application) {
            Application application = (Application) zza().getApplicationContext();
            if (this.c == null) {
                this.c = new c9s(this);
            }
            if (z) {
                application.unregisterActivityLifecycleCallbacks(this.c);
                application.registerActivityLifecycleCallbacks(this.c);
                zzj().F().a("Registered activity lifecycle callback");
            }
        }
    }

    public final void O0(long j) throws IllegalStateException {
        zzl().y(new c5s(this, j));
    }

    public final void P0(Bundle bundle) throws IllegalStateException {
        final Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        zzl().y(new Runnable() { // from class: com.oplus.aiunit.vision.w2s
            @Override // java.lang.Runnable
            public final void run() {
                this.i.G(bundle2);
            }
        });
    }

    public final void Q0(final Bundle bundle, final long j) throws IllegalStateException {
        zzl().B(new Runnable() { // from class: com.oplus.aiunit.vision.i3s
            @Override // java.lang.Runnable
            public final void run() throws IllegalStateException {
                this.i.I(bundle, j);
            }
        });
    }

    public final void S0(String str) {
        this.g.set(str);
    }

    public final void T(y0s y0sVar) {
        q();
        ise.l(y0sVar);
        if (this.e.add(y0sVar)) {
            return;
        }
        zzj().G().a("OnEventListener already registered");
    }

    @WorkerThread
    public final void T0(String str, String str2, Bundle bundle) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        i();
        Y(str, str2, zzb().currentTimeMillis(), bundle);
    }

    @WorkerThread
    public final void U(c1s c1sVar) {
        c1s c1sVar2;
        i();
        q();
        if (c1sVar != null && c1sVar != (c1sVar2 = this.d)) {
            ise.s(c1sVar2 == null, "EventInterceptor already set.");
        }
        this.d = c1sVar;
    }

    public final void U0(boolean z) throws IllegalStateException {
        q();
        zzl().y(new s4s(this, z));
    }

    public final void V(Boolean bool) throws IllegalStateException {
        q();
        zzl().y(new m8s(this, bool));
    }

    public final void V0(Bundle bundle, long j) throws IllegalStateException {
        H(bundle, -20, j);
    }

    @WorkerThread
    public final void W(Boolean bool, boolean z) throws IllegalStateException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        i();
        q();
        zzj().A().b("Setting app measurement enabled (FE)", bool);
        e().r(bool);
        if (z) {
            e().z(bool);
        }
        if (this.a.l() || !(bool == null || bool.booleanValue())) {
            C0();
        }
    }

    public final void X(final String str, long j) throws IllegalStateException {
        if (str != null && TextUtils.isEmpty(str)) {
            this.a.zzj().G().a("User ID must be non-empty or null");
        } else {
            zzl().y(new Runnable() { // from class: com.oplus.aiunit.vision.n3s
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.K0(str);
                }
            });
            g0(null, "_id", str, true, j);
        }
    }

    @WorkerThread
    public final void Y(String str, String str2, long j, Bundle bundle) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        i();
        Z(str, str2, j, bundle, true, this.d == null || lns.E0(str2), true, null);
    }

    @WorkerThread
    public final void Z(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        h hVar;
        boolean z4;
        long j2;
        ArrayList arrayList;
        long j3;
        String str4;
        Object obj;
        int length;
        h hVar2 = this;
        String str5 = str;
        ise.f(str5);
        ise.l(bundle);
        hVar2.i();
        hVar2.q();
        if (!hVar2.a.k()) {
            hVar2.zzj().A().a("Event not sent since app measurement is disabled");
            return;
        }
        List<String> listC = hVar2.k().C();
        if (listC != null && !listC.contains(str2)) {
            hVar2.zzj().A().c("Dropping non-safelisted event. event name, origin", str2, str5);
            return;
        }
        if (!hVar2.f) {
            hVar2.f = true;
            try {
                try {
                    (!hVar2.a.o() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, hVar2.zza().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, hVar2.zza());
                } catch (Exception e) {
                    hVar2.zzj().G().b("Failed to invoke Tag Manager's initialize() method", e);
                }
            } catch (ClassNotFoundException unused) {
                hVar2.zzj().E().a("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2)) {
            if (bundle.containsKey("gclid")) {
                hVar2.e0("auto", "_lgclid", bundle.getString("gclid"), hVar2.zzb().currentTimeMillis());
                if (b().o(cuq.m0)) {
                    e0("auto", "_dl_gclid", bundle.getString("gclid"), zzb().currentTimeMillis());
                }
            }
            if (pps.a() && b().o(cuq.P0) && bundle.containsKey("gbraid")) {
                hVar2 = this;
                hVar2.e0("auto", b().o(cuq.R0) ? "_dl_gbraid" : "_gbraid", bundle.getString("gbraid"), zzb().currentTimeMillis());
                hVar = hVar2;
            } else {
                hVar = this;
            }
        } else {
            hVar = hVar2;
        }
        if (z && lns.I0(str2)) {
            hVar.f().I(bundle, hVar.e().A.a());
        }
        if (!z3 && !"_iap".equals(str2)) {
            lns lnsVarG = hVar.a.G();
            int i = 2;
            if (lnsVarG.x0(NotificationCompat.CATEGORY_EVENT, str2)) {
                if (!lnsVarG.k0(NotificationCompat.CATEGORY_EVENT, l0s.a, l0s.b, str2)) {
                    i = 13;
                } else if (lnsVarG.e0(NotificationCompat.CATEGORY_EVENT, 40, str2)) {
                    i = 0;
                }
            }
            if (i != 0) {
                hVar.zzj().C().b("Invalid public event name. Event will not be logged (FE)", hVar.d().c(str2));
                hVar.a.G();
                String strE = lns.E(str2, 40, true);
                length = str2 != null ? str2.length() : 0;
                hVar.a.G();
                lns.T(hVar.u, i, "_ev", strE, length);
                return;
            }
        }
        was wasVarX = hVar.n().x(false);
        if (wasVarX != null && !bundle.containsKey("_sc")) {
            wasVarX.d = true;
        }
        lns.S(wasVarX, bundle, z && !z3);
        boolean zEquals = "am".equals(str5);
        boolean zE0 = lns.E0(str2);
        if (z && hVar.d != null && !zE0 && !zEquals) {
            hVar.zzj().A().c("Passing event to registered event handler (FE)", hVar.d().c(str2), hVar.d().a(bundle));
            ise.l(hVar.d);
            hVar.d.a(str5, str2, bundle, j);
            return;
        }
        long j4 = j;
        if (hVar.a.n()) {
            int iQ = hVar.f().q(str2);
            if (iQ != 0) {
                hVar.zzj().C().b("Invalid event name. Event will not be logged (FE)", hVar.d().c(str2));
                hVar.f();
                String strE2 = lns.E(str2, 40, true);
                length = str2 != null ? str2.length() : 0;
                hVar.a.G();
                lns.U(hVar.u, str3, iQ, "_ev", strE2, length);
                return;
            }
            Bundle bundleA = hVar.f().A(str3, str2, bundle, df3.c("_o", "_sn", "_sc", "_si"), z3);
            ise.l(bundleA);
            if (hVar.n().x(false) == null || !"_ae".equals(str2)) {
                z4 = zEquals;
                j2 = 0;
            } else {
                pjs pjsVar = hVar.p().f;
                j2 = 0;
                long jElapsedRealtime = pjsVar.d.zzb().elapsedRealtime();
                z4 = zEquals;
                long j5 = jElapsedRealtime - pjsVar.b;
                pjsVar.b = jElapsedRealtime;
                if (j5 > 0) {
                    hVar.f().H(bundleA, j5);
                }
            }
            if (!"auto".equals(str5) && "_ssr".equals(str2)) {
                lns lnsVarF = hVar.f();
                String string = bundleA.getString("_ffr");
                if (dql.a(string)) {
                    string = null;
                } else if (string != null) {
                    string = string.trim();
                }
                if (Objects.equals(string, lnsVarF.e().x.a())) {
                    lnsVarF.zzj().A().a("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                lnsVarF.e().x.b(string);
            } else if ("_ae".equals(str2)) {
                String strA = hVar.f().e().x.a();
                if (!TextUtils.isEmpty(strA)) {
                    bundleA.putString("_ffr", strA);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(bundleA);
            boolean zA = hVar.b().o(cuq.I0) ? hVar.p().A() : hVar.e().u.b();
            if (hVar.e().r.a() > j2 && hVar.e().u(j4) && zA) {
                hVar.zzj().F().a("Current session is expired, remove the session number, ID, and engagement time");
                long j6 = j2;
                arrayList = arrayList2;
                j3 = j6;
                str4 = "_ae";
                e0("auto", "_sid", null, hVar.zzb().currentTimeMillis());
                e0("auto", "_sno", null, zzb().currentTimeMillis());
                e0("auto", "_se", null, zzb().currentTimeMillis());
                hVar = this;
                hVar.e().s.b(j3);
            } else {
                long j7 = j2;
                arrayList = arrayList2;
                j3 = j7;
                str4 = "_ae";
            }
            if (bundleA.getLong("extend_session", j3) == 1) {
                hVar.zzj().F().a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                hVar.a.F().e.b(j4, true);
            }
            ArrayList arrayList3 = new ArrayList(bundleA.keySet());
            Collections.sort(arrayList3);
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                String str6 = (String) obj2;
                if (str6 != null) {
                    hVar.f();
                    Bundle[] bundleArrS0 = lns.s0(bundleA.get(str6));
                    if (bundleArrS0 != null) {
                        bundleA.putParcelableArray(str6, bundleArrS0);
                    }
                }
            }
            int i3 = 0;
            while (i3 < arrayList.size()) {
                ArrayList arrayList4 = arrayList;
                Bundle bundleZ = (Bundle) arrayList4.get(i3);
                String str7 = i3 != 0 ? "_ep" : str2;
                bundleZ.putString("_o", str5);
                if (z2) {
                    obj = null;
                    bundleZ = hVar.f().z(bundleZ, null);
                } else {
                    obj = null;
                }
                String str8 = str5;
                Bundle bundle2 = bundleZ;
                hVar.o().D(new zzbf(str7, new zzba(bundleZ), str8, j4), str3);
                if (!z4) {
                    Iterator<y0s> it = hVar.e.iterator();
                    while (it.hasNext()) {
                        it.next().a(str, str2, new Bundle(bundle2), j);
                    }
                }
                i3++;
                str5 = str;
                j4 = j;
                arrayList = arrayList4;
            }
            if (hVar.n().x(false) == null || !str4.equals(str2)) {
                return;
            }
            hVar.p().z(true, true, hVar.zzb().elapsedRealtime());
        }
    }

    public final void a0(String str, String str2, long j, Object obj) throws IllegalStateException {
        zzl().y(new i5s(this, str, str2, obj, j));
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ fkq b() {
        return super.b();
    }

    public final void b0(String str, String str2, Bundle bundle) throws IllegalStateException {
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        ise.f(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        zzl().y(new f6s(this, bundle2));
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ arq c() {
        return super.c();
    }

    public final void c0(String str, String str2, Bundle bundle, String str3) throws IllegalStateException {
        h();
        L0(str, str2, zzb().currentTimeMillis(), bundle, false, true, true, str3);
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ hkr d() {
        return super.d();
    }

    public final void d0(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws IllegalStateException {
        if (str == null) {
            str = zzfjs.zzaA;
        }
        String str3 = str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (Objects.equals(str2, "screen_view")) {
            n().D(bundle2, j);
        } else {
            L0(str3, str2, j, bundle2, z2, !z2 || this.d == null || lns.E0(str2), z, null);
        }
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ ror e() {
        return super.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e0(String str, String str2, Object obj, long j) {
        ise.f(str);
        ise.f(str2);
        i();
        q();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (TextUtils.isEmpty(str3)) {
                    if (obj == null) {
                        e().o.b("unset");
                    }
                    zzj().F().c("Setting _npa user property (which is the inverse of AD_PERSONALIZATION consent or allow_personalized_ads user property)", obj, str);
                } else {
                    Long lValueOf = Long.valueOf("false".equals(str3.toLowerCase(Locale.ENGLISH)) ? 1L : 0L);
                    e().o.b(lValueOf.longValue() == 1 ? "true" : "false");
                    obj = lValueOf;
                }
                str2 = "_npa";
                zzj().F().c("Setting _npa user property (which is the inverse of AD_PERSONALIZATION consent or allow_personalized_ads user property)", obj, str);
            }
        }
        String str4 = str2;
        Object obj2 = obj;
        if (!this.a.k()) {
            zzj().F().a("User property not set since app measurement is disabled");
        } else if (this.a.n()) {
            o().G(new zzno(str4, j, obj2, str));
        }
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ lns f() {
        return super.f();
    }

    public final void f0(String str, String str2, Object obj, boolean z) throws IllegalStateException {
        g0(str, str2, obj, z, zzb().currentTimeMillis());
    }

    @Override // com.oplus.aiunit.vision.p4r, com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0(String str, String str2, Object obj, boolean z, long j) throws IllegalStateException {
        int iM0;
        int length;
        if (str == null) {
            str = zzfjs.zzaA;
        }
        String str3 = str;
        if (z) {
            iM0 = f().m0(str2);
        } else {
            lns lnsVarF = f();
            if (lnsVarF.x0("user property", str2)) {
                iM0 = !lnsVarF.j0("user property", p0s.a, str2) ? 15 : !lnsVarF.e0("user property", 24, str2) ? 6 : 0;
            }
        }
        if (iM0 != 0) {
            f();
            String strE = lns.E(str2, 24, true);
            length = str2 != null ? str2.length() : 0;
            this.a.G();
            lns.T(this.u, iM0, "_ev", strE, length);
            return;
        }
        if (obj == null) {
            a0(str3, str2, j, null);
            return;
        }
        int iR = f().r(str2, obj);
        if (iR == 0) {
            Object objV0 = f().v0(str2, obj);
            if (objV0 != null) {
                a0(str3, str2, j, objV0);
                return;
            }
            return;
        }
        f();
        String strE2 = lns.E(str2, 24, true);
        length = ((obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0;
        this.a.G();
        lns.T(this.u, iR, "_ev", strE2, length);
    }

    @Override // com.oplus.aiunit.vision.p4r, com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void h() {
        super.h();
    }

    public final /* synthetic */ void h0(List list) {
        i();
        if (Build.VERSION.SDK_INT >= 30) {
            SparseArray<Long> sparseArrayF = e().F();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzmu zzmuVar = (zzmu) it.next();
                if (!sparseArrayF.contains(zzmuVar.zzc) || sparseArrayF.get(zzmuVar.zzc).longValue() < zzmuVar.zzb) {
                    u0().add(zzmuVar);
                }
            }
            A0();
        }
    }

    @Override // com.oplus.aiunit.vision.p4r, com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void i() {
        super.i();
    }

    public final /* synthetic */ void i0(AtomicReference atomicReference) {
        Bundle bundleA = e().p.a();
        xcs xcsVarO = o();
        if (bundleA == null) {
            bundleA = new Bundle();
        }
        xcsVarO.M(atomicReference, bundleA);
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ chq j() {
        return super.j();
    }

    public final Application.ActivityLifecycleCallbacks j0() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ c k() {
        return super.k();
    }

    @WorkerThread
    public final zzal k0() {
        i();
        return o().Q();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ wjr l() {
        return super.l();
    }

    public final Boolean l0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) zzl().q(atomicReference, 15000L, "boolean test flag value", new z3s(this, atomicReference));
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ h m() {
        return super.m();
    }

    public final Double m0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) zzl().q(atomicReference, 15000L, "double test flag value", new q8s(this, atomicReference));
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ ras n() {
        return super.n();
    }

    public final Integer n0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) zzl().q(atomicReference, 15000L, "int test flag value", new c8s(this, atomicReference));
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ xcs o() {
        return super.o();
    }

    public final Long o0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) zzl().q(atomicReference, 15000L, "long test flag value", new h8s(this, atomicReference));
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ wis p() {
        return super.p();
    }

    public final String p0() {
        return this.g.get();
    }

    public final String q0() {
        was wasVarK = this.a.D().K();
        if (wasVarK != null) {
            return wasVarK.b;
        }
        return null;
    }

    public final String r0() {
        was wasVarK = this.a.D().K();
        if (wasVarK != null) {
            return wasVarK.a;
        }
        return null;
    }

    public final String s0() {
        if (this.a.H() != null) {
            return this.a.H();
        }
        try {
            return new btr(zza(), this.a.K()).b("google_app_id");
        } catch (IllegalStateException e) {
            this.a.zzj().B().b("getGoogleAppId failed with exception", e);
            return null;
        }
    }

    public final String t0() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) zzl().q(atomicReference, 15000L, "String test flag value", new q5s(this, atomicReference));
    }

    @TargetApi(30)
    public final PriorityQueue<zzmu> u0() {
        if (this.l == null) {
            this.l = new PriorityQueue<>(Comparator.comparing(new Function() { // from class: com.oplus.aiunit.vision.o1s
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Long.valueOf(((zzmu) obj).zzb);
                }
            }, new Comparator() { // from class: com.oplus.aiunit.vision.r2s
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
                }
            }));
        }
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.nlr
    public final boolean v() {
        return false;
    }

    @WorkerThread
    public final void v0() throws IllegalStateException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        i();
        q();
        if (this.a.n()) {
            Boolean boolZ = b().z("google_analytics_deferred_deep_link_enabled");
            if (boolZ != null && boolZ.booleanValue()) {
                zzj().A().a("Deferred Deep Link feature enabled.");
                zzl().y(new Runnable() { // from class: com.oplus.aiunit.vision.f3s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.y0();
                    }
                });
            }
            o().S();
            this.q = false;
            String strL = e().L();
            if (TextUtils.isEmpty(strL)) {
                return;
            }
            c().k();
            if (strL.equals(Build.VERSION.RELEASE)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", strL);
            T0("auto", "_ou", bundle);
        }
    }

    public final void w0() {
        if (!(zza().getApplicationContext() instanceof Application) || this.c == null) {
            return;
        }
        ((Application) zza().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.c);
    }

    public final void x0() throws IllegalStateException {
        if (srs.a() && b().o(cuq.D0)) {
            if (zzl().E()) {
                zzj().B().a("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (bkq.a()) {
                zzj().B().a("Cannot get trigger URIs from main thread");
                return;
            }
            q();
            zzj().F().a("Getting trigger URIs (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            zzl().q(atomicReference, 5000L, "get trigger URIs", new Runnable() { // from class: com.oplus.aiunit.vision.n2s
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.i0(atomicReference);
                }
            });
            final List list = (List) atomicReference.get();
            if (list == null) {
                zzj().B().a("Timed out waiting for get trigger URIs");
            } else {
                zzl().y(new Runnable() { // from class: com.oplus.aiunit.vision.a3s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.h0(list);
                    }
                });
            }
        }
    }

    @WorkerThread
    public final void y0() {
        i();
        if (e().v.b()) {
            zzj().A().a("Deferred Deep Link already retrieved. Not fetching again.");
            return;
        }
        long jA = e().w.a();
        e().w.b(1 + jA);
        if (jA >= 5) {
            zzj().G().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
            e().v.a(true);
        } else {
            if (this.r == null) {
                this.r = new b6s(this, this.a);
            }
            this.r.b(0L);
        }
    }

    @WorkerThread
    public final void z0() throws IllegalStateException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        i();
        zzj().A().a("Handle tcf update.");
        m mVarC = m.c(e().C());
        zzj().F().b("Tcf preferences read", mVarC);
        if (e().x(mVarC)) {
            Bundle bundleB = mVarC.b();
            zzj().F().b("Consent generated from Tcf", bundleB);
            if (bundleB != Bundle.EMPTY) {
                H(bundleB, -30, zzb().currentTimeMillis());
            }
            Bundle bundle = new Bundle();
            bundle.putString("_tcfd", mVarC.e());
            T0("auto", "_tcf", bundle);
        }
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
