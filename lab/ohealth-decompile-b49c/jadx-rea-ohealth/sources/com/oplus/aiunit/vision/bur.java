package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.camera.video.AudioStats;
import androidx.core.content.ContextCompat;
import com.google.android.gms.internal.measurement.zzdl;
import com.google.android.gms.measurement.internal.zzal;
import com.google.android.gms.measurement.internal.zzin;
import com.google.android.gms.measurement.internal.zziq;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class bur implements ozr {
    public static volatile bur I;
    public volatile Boolean A;

    @VisibleForTesting
    public Boolean B;

    @VisibleForTesting
    public Boolean C;
    public volatile boolean D;
    public int E;
    public int F;

    @VisibleForTesting
    public final long H;
    public final Context a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final bkq f;
    public final fkq g;
    public final ror h;
    public final nkr i;
    public final ntr j;
    public final wis k;
    public final lns l;
    public final hkr m;
    public final y93 n;
    public final ras o;
    public final com.google.android.gms.measurement.internal.h p;
    public final chq q;
    public final v9s r;
    public final String s;
    public wjr t;
    public xcs u;
    public arq v;
    public com.google.android.gms.measurement.internal.c w;
    public Boolean y;
    public long z;
    public boolean x = false;
    public AtomicInteger G = new AtomicInteger(0);

    public bur(k1s k1sVar) throws IllegalStateException {
        Bundle bundle;
        boolean z = false;
        ise.l(k1sVar);
        bkq bkqVar = new bkq(k1sVar.a);
        this.f = bkqVar;
        qir.a = bkqVar;
        Context context = k1sVar.a;
        this.a = context;
        this.b = k1sVar.b;
        this.c = k1sVar.c;
        this.d = k1sVar.d;
        this.e = k1sVar.h;
        this.A = k1sVar.e;
        this.s = k1sVar.j;
        this.D = true;
        zzdl zzdlVar = k1sVar.g;
        if (zzdlVar != null && (bundle = zzdlVar.zzg) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.B = (Boolean) obj;
            }
            Object obj2 = zzdlVar.zzg.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.C = (Boolean) obj2;
            }
        }
        tqr.l(context);
        y93 y93VarA = oc5.a();
        this.n = y93VarA;
        Long l = k1sVar.i;
        this.H = l != null ? l.longValue() : y93VarA.currentTimeMillis();
        this.g = new fkq(this);
        ror rorVar = new ror(this);
        rorVar.l();
        this.h = rorVar;
        nkr nkrVar = new nkr(this);
        nkrVar.l();
        this.i = nkrVar;
        lns lnsVar = new lns(this);
        lnsVar.l();
        this.l = lnsVar;
        this.m = new hkr(new h1s(k1sVar, this));
        this.q = new chq(this);
        ras rasVar = new ras(this);
        rasVar.r();
        this.o = rasVar;
        com.google.android.gms.measurement.internal.h hVar = new com.google.android.gms.measurement.internal.h(this);
        hVar.r();
        this.p = hVar;
        wis wisVar = new wis(this);
        wisVar.r();
        this.k = wisVar;
        v9s v9sVar = new v9s(this);
        v9sVar.l();
        this.r = v9sVar;
        ntr ntrVar = new ntr(this);
        ntrVar.l();
        this.j = ntrVar;
        zzdl zzdlVar2 = k1sVar.g;
        if (zzdlVar2 != null && zzdlVar2.zzb != 0) {
            z = true;
        }
        boolean z2 = !z;
        if (context.getApplicationContext() instanceof Application) {
            C().N0(z2);
        } else {
            zzj().G().a("Application context is not an Application");
        }
        ntrVar.y(new vur(this, k1sVar));
    }

    public static bur a(Context context, zzdl zzdlVar, Long l) {
        Bundle bundle;
        if (zzdlVar != null && (zzdlVar.zze == null || zzdlVar.zzf == null)) {
            zzdlVar = new zzdl(zzdlVar.zza, zzdlVar.zzb, zzdlVar.zzc, zzdlVar.zzd, null, null, zzdlVar.zzg, null);
        }
        ise.l(context);
        ise.l(context.getApplicationContext());
        if (I == null) {
            synchronized (bur.class) {
                try {
                    if (I == null) {
                        I = new bur(new k1s(context, zzdlVar, l));
                    }
                } finally {
                }
            }
        } else if (zzdlVar != null && (bundle = zzdlVar.zzg) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            ise.l(I);
            I.h(zzdlVar.zzg.getBoolean("dataCollectionDefaultEnabled"));
        }
        ise.l(I);
        return I;
    }

    public static void c(nlr nlrVar) {
        if (nlrVar == null) {
            throw new IllegalStateException("Component not created");
        }
        if (nlrVar.u()) {
            return;
        }
        throw new IllegalStateException("Component not initialized: " + String.valueOf(nlrVar.getClass()));
    }

    public static /* synthetic */ void d(bur burVar, k1s k1sVar) {
        burVar.zzl().i();
        arq arqVar = new arq(burVar);
        arqVar.l();
        burVar.v = arqVar;
        com.google.android.gms.measurement.internal.c cVar = new com.google.android.gms.measurement.internal.c(burVar, k1sVar.f);
        cVar.r();
        burVar.w = cVar;
        wjr wjrVar = new wjr(burVar);
        wjrVar.r();
        burVar.t = wjrVar;
        xcs xcsVar = new xcs(burVar);
        xcsVar.r();
        burVar.u = xcsVar;
        burVar.l.m();
        burVar.h.m();
        burVar.w.s();
        burVar.zzj().E().b("App measurement initialized, version", 95001L);
        burVar.zzj().E().a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strA = cVar.A();
        if (TextUtils.isEmpty(burVar.b)) {
            if (burVar.G().z0(strA, burVar.g.M())) {
                burVar.zzj().E().a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                burVar.zzj().E().a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app " + strA);
            }
        }
        burVar.zzj().A().a("Debug-level message logging enabled");
        if (burVar.E != burVar.G.get()) {
            burVar.zzj().B().c("Not all components initialized", Integer.valueOf(burVar.E), Integer.valueOf(burVar.G.get()));
        }
        burVar.x = true;
    }

    public static void e(fzr fzrVar) {
        if (fzrVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static void f(tzr tzrVar) {
        if (tzrVar == null) {
            throw new IllegalStateException("Component not created");
        }
        if (tzrVar.n()) {
            return;
        }
        throw new IllegalStateException("Component not initialized: " + String.valueOf(tzrVar.getClass()));
    }

    public final ror A() {
        e(this.h);
        return this.h;
    }

    public final ntr B() {
        return this.j;
    }

    public final com.google.android.gms.measurement.internal.h C() {
        c(this.p);
        return this.p;
    }

    public final ras D() {
        c(this.o);
        return this.o;
    }

    public final xcs E() {
        c(this.u);
        return this.u;
    }

    public final wis F() {
        c(this.k);
        return this.k;
    }

    public final lns G() {
        e(this.l);
        return this.l;
    }

    public final String H() {
        return this.b;
    }

    public final String I() {
        return this.c;
    }

    public final String J() {
        return this.d;
    }

    public final String K() {
        return this.s;
    }

    public final void L() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    public final void M() {
        this.G.incrementAndGet();
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x01e7  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(zzdl zzdlVar) throws IllegalStateException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        zzin zzinVar;
        Boolean boolE;
        zzl().i();
        if (srs.a() && this.g.o(cuq.D0) && G().S0()) {
            lns lnsVarG = G();
            lnsVarG.i();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            ContextCompat.registerReceiver(lnsVarG.zza(), new com.google.android.gms.measurement.internal.zzo(lnsVarG.a), intentFilter, 2);
            lnsVarG.zzj().A().a("Registered app receiver");
        }
        zzin zzinVarH = A().H();
        int iB = zzinVarH.b();
        if (nls.a() && this.g.o(cuq.Y0)) {
            zziq zziqVarX = this.g.x("google_analytics_default_allow_ad_storage");
            zziq zziqVarX2 = this.g.x("google_analytics_default_allow_analytics_storage");
            zziq zziqVar = zziq.UNINITIALIZED;
            if (!(zziqVarX == zziqVar && zziqVarX2 == zziqVar) && A().t(-10)) {
                zzinVar = zzin.e(zziqVarX, zziqVarX2, -10);
            } else {
                if (!TextUtils.isEmpty(w().B()) && (iB == 0 || iB == 30 || iB == 10 || iB == 30 || iB == 30 || iB == 40)) {
                    C().M(new zzin(null, null, -10), this.H, false);
                } else if (TextUtils.isEmpty(w().B()) && zzdlVar != null && zzdlVar.zzg != null && A().t(30)) {
                    zzinVar = zzin.c(zzdlVar.zzg, 30);
                    if (!zzinVar.C()) {
                    }
                }
                zzinVar = null;
            }
        } else {
            Boolean boolZ = this.g.z("google_analytics_default_allow_ad_storage");
            Boolean boolZ2 = this.g.z("google_analytics_default_allow_analytics_storage");
            if (!(boolZ == null && boolZ2 == null) && A().t(-10)) {
                zzinVar = new zzin(boolZ, boolZ2, -10);
            } else {
                if (!TextUtils.isEmpty(w().B()) && (iB == 0 || iB == 30 || iB == 10 || iB == 30 || iB == 30 || iB == 40)) {
                    C().M(new zzin(null, null, -10), this.H, false);
                } else if (TextUtils.isEmpty(w().B()) && zzdlVar != null && zzdlVar.zzg != null && A().t(30)) {
                    zzinVar = zzin.c(zzdlVar.zzg, 30);
                    if (!zzinVar.C()) {
                    }
                }
                zzinVar = null;
            }
        }
        if (zzinVar != null) {
            C().M(zzinVar, this.H, this.g.o(cuq.b1));
            zzinVarH = zzinVar;
        }
        C().L(zzinVarH);
        int iA = A().G().a();
        if (nls.a() && this.g.o(cuq.Y0)) {
            zziq zziqVarX3 = this.g.x("google_analytics_default_allow_ad_user_data");
            if (zziqVarX3 != zziq.UNINITIALIZED && zzin.l(-10, iA)) {
                C().K(com.google.android.gms.measurement.internal.b.c(zziqVarX3, -10), this.g.o(cuq.b1));
            }
        } else {
            Boolean boolZ3 = this.g.z("google_analytics_default_allow_ad_user_data");
            if (boolZ3 != null && zzin.l(-10, iA)) {
                C().K(new com.google.android.gms.measurement.internal.b(boolZ3, -10), this.g.o(cuq.b1));
            } else if (TextUtils.isEmpty(w().B()) || !(iA == 0 || iA == 30)) {
                if (TextUtils.isEmpty(w().B()) && zzdlVar != null && zzdlVar.zzg != null && zzin.l(30, iA)) {
                    com.google.android.gms.measurement.internal.b bVarB = com.google.android.gms.measurement.internal.b.b(zzdlVar.zzg, 30);
                    if (bVarB.k()) {
                        C().K(bVarB, this.g.o(cuq.b1));
                    }
                }
                if (TextUtils.isEmpty(w().B()) && zzdlVar != null && zzdlVar.zzg != null && A().o.a() == null && (boolE = com.google.android.gms.measurement.internal.b.e(zzdlVar.zzg)) != null) {
                    C().f0(zzdlVar.zze, "allow_personalized_ads", boolE.toString(), false);
                }
            } else {
                C().K(new com.google.android.gms.measurement.internal.b(null, -10), this.g.o(cuq.b1));
            }
        }
        if (qss.a() && this.g.o(cuq.V0)) {
            Boolean boolZ4 = this.g.z("google_analytics_tcf_data_enabled");
            if (boolZ4 == null ? true : boolZ4.booleanValue()) {
                zzj().A().a("TCF client enabled.");
                C().B0();
                C().z0();
            }
        }
        if (A().g.a() == 0) {
            zzj().F().b("Persisting first open", Long.valueOf(this.H));
            A().g.b(this.H);
        }
        C().p.c();
        if (n()) {
            if (!TextUtils.isEmpty(w().B()) || !TextUtils.isEmpty(w().z())) {
                G();
                if (lns.h0(w().B(), A().N(), w().z(), A().M())) {
                    zzj().E().a("Rechecking which service to use due to a GMP App Id change");
                    A().O();
                    x().C();
                    this.u.U();
                    this.u.T();
                    A().g.b(this.H);
                    A().i.b(null);
                }
                A().D(w().B());
                A().A(w().z());
            }
            if (!A().H().m(zzin.zza.ANALYTICS_STORAGE)) {
                A().i.b(null);
            }
            C().S0(A().i.a());
            if (!G().T0() && !TextUtils.isEmpty(A().x.a())) {
                zzj().G().a("Remote config removed with active feature rollouts");
                A().x.b(null);
            }
            if (!TextUtils.isEmpty(w().B()) || !TextUtils.isEmpty(w().z())) {
                boolean zK = k();
                if (!A().y() && !this.g.P()) {
                    A().B(!zK);
                }
                if (zK) {
                    C().v0();
                }
                F().e.a();
                E().L(new AtomicReference<>());
                E().x(A().A.a());
            }
        } else if (k()) {
            if (!G().A0("android.permission.INTERNET")) {
                zzj().B().a("App is missing INTERNET permission");
            }
            if (!G().A0("android.permission.ACCESS_NETWORK_STATE")) {
                zzj().B().a("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!gwp.a(this.a).f() && !this.g.Q()) {
                if (!lns.Y(this.a)) {
                    zzj().B().a("AppMeasurementReceiver not registered/enabled");
                }
                if (!lns.Z(this.a, false)) {
                    zzj().B().a("AppMeasurementService not registered/enabled");
                }
            }
            zzj().B().a("Uploading is not possible. App measurement disabled");
        }
        if (srs.a() && this.g.o(cuq.D0) && G().S0()) {
            final com.google.android.gms.measurement.internal.h hVarC = C();
            Objects.requireNonNull(hVarC);
            new Thread(new Runnable() { // from class: com.oplus.aiunit.vision.our
                @Override // java.lang.Runnable
                public final void run() throws IllegalStateException {
                    hVarC.x0();
                }
            }).start();
        }
        A().q.a(true);
    }

    public final /* synthetic */ void g(String str, int i, Throwable th, byte[] bArr, Map map) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if ((i != 200 && i != 204 && i != 304) || th != null) {
            zzj().G().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i), th);
            return;
        }
        A().v.a(true);
        if (bArr == null || bArr.length == 0) {
            zzj().A().a("Deferred Deep Link response empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            String strOptString = jSONObject.optString("deeplink", "");
            if (TextUtils.isEmpty(strOptString)) {
                zzj().A().a("Deferred Deep Link is empty.");
                return;
            }
            String strOptString2 = jSONObject.optString("gclid", "");
            String strOptString3 = jSONObject.optString("gbraid", "");
            String strOptString4 = jSONObject.optString("gad_source", "");
            double dOptDouble = jSONObject.optDouble("timestamp", AudioStats.AUDIO_AMPLITUDE_NONE);
            Bundle bundle = new Bundle();
            if (pps.a() && this.g.o(cuq.P0)) {
                if (!G().H0(strOptString)) {
                    zzj().G().d("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                    return;
                }
                if (!TextUtils.isEmpty(strOptString3)) {
                    bundle.putString("gbraid", strOptString3);
                }
                if (!TextUtils.isEmpty(strOptString4)) {
                    bundle.putString("gad_source", strOptString4);
                }
                long jLongValue = Double.valueOf(dOptDouble).longValue();
                if (jLongValue > 0) {
                    bundle.putLong("click_timestamp", jLongValue);
                }
            } else if (!G().H0(strOptString)) {
                zzj().G().c("Deferred Deep Link validation failed. gclid, deep link", strOptString2, strOptString);
                return;
            }
            if (pps.a()) {
                this.g.o(cuq.P0);
            }
            bundle.putString("gclid", strOptString2);
            bundle.putString("_cis", "ddp");
            this.p.T0("auto", "_cmp", bundle);
            lns lnsVarG = G();
            if (TextUtils.isEmpty(strOptString) || !lnsVarG.d0(strOptString, dOptDouble)) {
                return;
            }
            lnsVarG.zza().sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
        } catch (JSONException e) {
            zzj().B().b("Failed to parse the Deferred Deep Link response. exception", e);
        }
    }

    @WorkerThread
    public final void h(boolean z) {
        this.A = Boolean.valueOf(z);
    }

    public final void i() {
        this.E++;
    }

    @WorkerThread
    public final boolean j() {
        return this.A != null && this.A.booleanValue();
    }

    @WorkerThread
    public final boolean k() {
        return s() == 0;
    }

    @WorkerThread
    public final boolean l() {
        zzl().i();
        return this.D;
    }

    public final boolean m() {
        return TextUtils.isEmpty(this.b);
    }

    @WorkerThread
    public final boolean n() {
        if (!this.x) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        zzl().i();
        Boolean bool = this.y;
        if (bool == null || this.z == 0 || (bool != null && !bool.booleanValue() && Math.abs(this.n.elapsedRealtime() - this.z) > 1000)) {
            this.z = this.n.elapsedRealtime();
            boolean z = true;
            Boolean boolValueOf = Boolean.valueOf(G().A0("android.permission.INTERNET") && G().A0("android.permission.ACCESS_NETWORK_STATE") && (gwp.a(this.a).f() || this.g.Q() || (lns.Y(this.a) && lns.Z(this.a, false))));
            this.y = boolValueOf;
            if (boolValueOf.booleanValue()) {
                if (!G().f0(w().B(), w().z()) && TextUtils.isEmpty(w().z())) {
                    z = false;
                }
                this.y = Boolean.valueOf(z);
            }
        }
        return this.y.booleanValue();
    }

    public final boolean o() {
        return this.e;
    }

    @WorkerThread
    public final boolean p() throws IllegalStateException {
        zzl().i();
        f(q());
        String strA = w().A();
        Pair<String, Boolean> pairP = A().p(strA);
        if (!this.g.N() || ((Boolean) pairP.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairP.first)) {
            zzj().A().a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return false;
        }
        if (!q().r()) {
            zzj().G().a("Network is not available for Deferred Deep Link request. Skipping");
            return false;
        }
        StringBuilder sb = new StringBuilder();
        xcs xcsVarE = E();
        xcsVarE.i();
        xcsVarE.q();
        if (!xcsVarE.e0() || xcsVarE.f().D0() >= 234200) {
            zzal zzalVarK0 = C().k0();
            Bundle bundle = zzalVarK0 != null ? zzalVarK0.zza : null;
            if (bundle == null) {
                int i = this.F;
                this.F = i + 1;
                boolean z = i < 10;
                zzj().A().b("Failed to retrieve DMA consent from the service, " + (z ? "Retrying." : "Skipping.") + " retryCount", Integer.valueOf(this.F));
                return z;
            }
            zzin zzinVarC = zzin.c(bundle, 100);
            sb.append("&gcs=");
            sb.append(zzinVarC.y());
            com.google.android.gms.measurement.internal.b bVarB = com.google.android.gms.measurement.internal.b.b(bundle, 100);
            sb.append("&dma=");
            sb.append(bVarB.h() == Boolean.FALSE ? 0 : 1);
            if (!TextUtils.isEmpty(bVarB.i())) {
                sb.append("&dma_cps=");
                sb.append(bVarB.i());
            }
            int i2 = com.google.android.gms.measurement.internal.b.e(bundle) == Boolean.TRUE ? 0 : 1;
            sb.append("&npa=");
            sb.append(i2);
            zzj().F().b("Consent query parameters to Bow", sb);
        }
        lns lnsVarG = G();
        w();
        URL urlF = lnsVarG.F(95001L, strA, (String) pairP.first, A().w.a() - 1, sb.toString());
        if (urlF != null) {
            v9s v9sVarQ = q();
            r9s r9sVar = new r9s() { // from class: com.oplus.aiunit.vision.kur
                @Override // com.oplus.aiunit.vision.r9s
                public final void a(String str, int i3, Throwable th, byte[] bArr, Map map) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                    this.a.g(str, i3, th, bArr, map);
                }
            };
            v9sVarQ.i();
            v9sVarQ.k();
            ise.l(urlF);
            ise.l(r9sVar);
            v9sVarQ.zzl().u(new eas(v9sVarQ, strA, urlF, null, null, r9sVar));
        }
        return false;
    }

    public final v9s q() {
        f(this.r);
        return this.r;
    }

    @WorkerThread
    public final void r(boolean z) {
        zzl().i();
        this.D = z;
    }

    @WorkerThread
    public final int s() {
        zzl().i();
        if (this.g.P()) {
            return 1;
        }
        Boolean bool = this.C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        if (!l()) {
            return 8;
        }
        Boolean boolK = A().K();
        if (boolK != null) {
            return boolK.booleanValue() ? 0 : 3;
        }
        Boolean boolZ = this.g.z("firebase_analytics_collection_enabled");
        if (boolZ != null) {
            return boolZ.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.B;
        return bool2 != null ? bool2.booleanValue() ? 0 : 5 : (this.A == null || this.A.booleanValue()) ? 0 : 7;
    }

    public final chq t() {
        chq chqVar = this.q;
        if (chqVar != null) {
            return chqVar;
        }
        throw new IllegalStateException("Component not created");
    }

    public final fkq u() {
        return this.g;
    }

    public final arq v() {
        f(this.v);
        return this.v;
    }

    public final com.google.android.gms.measurement.internal.c w() {
        c(this.w);
        return this.w;
    }

    public final wjr x() {
        c(this.t);
        return this.t;
    }

    public final hkr y() {
        return this.m;
    }

    public final nkr z() {
        nkr nkrVar = this.i;
        if (nkrVar == null || !nkrVar.n()) {
            return null;
        }
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.ozr
    public final Context zza() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.ozr
    public final y93 zzb() {
        return this.n;
    }

    @Override // com.oplus.aiunit.vision.ozr
    public final bkq zzd() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.ozr
    public final nkr zzj() {
        f(this.i);
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.ozr
    public final ntr zzl() {
        f(this.j);
        return this.j;
    }
}
