package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.measurement.internal.zzin;

/* loaded from: classes3.dex */
public final class ror extends tzr {
    public static final Pair<String, Long> B = new Pair<>("", 0L);
    public final cpr A;
    public SharedPreferences c;
    public Object d;
    public SharedPreferences e;
    public mpr f;
    public final xor g;
    public final xor h;
    public final vpr i;
    public String j;
    public boolean k;
    public long l;
    public final xor m;
    public final lor n;
    public final vpr o;
    public final cpr p;
    public final lor q;
    public final xor r;
    public final xor s;
    public boolean t;
    public lor u;
    public lor v;
    public xor w;
    public final vpr x;
    public final vpr y;
    public final xor z;

    public ror(bur burVar) {
        super(burVar);
        this.d = new Object();
        this.m = new xor(this, "session_timeout", 1800000L);
        this.n = new lor(this, "start_new_session", true);
        this.r = new xor(this, "last_pause_time", 0L);
        this.s = new xor(this, "session_id", 0L);
        this.o = new vpr(this, "non_personalized_ads", null);
        this.p = new cpr(this, "last_received_uri_timestamps_by_source", null);
        this.q = new lor(this, "allow_remote_dynamite", false);
        this.g = new xor(this, "first_open_time", 0L);
        this.h = new xor(this, "app_install_time", 0L);
        this.i = new vpr(this, "app_instance_id", null);
        this.u = new lor(this, "app_backgrounded", false);
        this.v = new lor(this, "deep_link_retrieval_complete", false);
        this.w = new xor(this, "deep_link_retrieval_attempts", 0L);
        this.x = new vpr(this, "firebase_feature_rollouts", null);
        this.y = new vpr(this, "deferred_attribution_cache", null);
        this.z = new xor(this, "deferred_attribution_cache_timestamp", 0L);
        this.A = new cpr(this, "default_event_parameters", null);
    }

    @WorkerThread
    public final void A(String str) {
        i();
        SharedPreferences.Editor editorEdit = E().edit();
        editorEdit.putString("admob_app_id", str);
        editorEdit.apply();
    }

    @WorkerThread
    public final void B(boolean z) {
        i();
        zzj().F().b("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = E().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    @WorkerThread
    public final SharedPreferences C() {
        i();
        k();
        if (this.e == null) {
            synchronized (this.d) {
                try {
                    if (this.e == null) {
                        String str = zza().getPackageName() + "_preferences";
                        zzj().F().b("Default prefs file", str);
                        this.e = zza().getSharedPreferences(str, 0);
                    }
                } finally {
                }
            }
        }
        return this.e;
    }

    @WorkerThread
    public final void D(String str) {
        i();
        SharedPreferences.Editor editorEdit = E().edit();
        editorEdit.putString("gmp_app_id", str);
        editorEdit.apply();
    }

    @WorkerThread
    public final SharedPreferences E() {
        i();
        k();
        ise.l(this.c);
        return this.c;
    }

    public final SparseArray<Long> F() {
        Bundle bundleA = this.p.a();
        if (bundleA == null) {
            return new SparseArray<>();
        }
        int[] intArray = bundleA.getIntArray("uriSources");
        long[] longArray = bundleA.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray<>();
        }
        if (intArray.length != longArray.length) {
            zzj().B().a("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray<>();
        }
        SparseArray<Long> sparseArray = new SparseArray<>();
        for (int i = 0; i < intArray.length; i++) {
            sparseArray.put(intArray[i], Long.valueOf(longArray[i]));
        }
        return sparseArray;
    }

    @WorkerThread
    public final com.google.android.gms.measurement.internal.b G() {
        i();
        return com.google.android.gms.measurement.internal.b.d(E().getString("dma_consent_settings", null));
    }

    @WorkerThread
    public final zzin H() {
        i();
        return zzin.f(E().getString("consent_settings", "G1"), E().getInt("consent_source", 100));
    }

    @WorkerThread
    public final Boolean I() {
        i();
        if (E().contains("use_service")) {
            return Boolean.valueOf(E().getBoolean("use_service", false));
        }
        return null;
    }

    @WorkerThread
    public final Boolean J() {
        i();
        if (E().contains("measurement_enabled_from_api")) {
            return Boolean.valueOf(E().getBoolean("measurement_enabled_from_api", true));
        }
        return null;
    }

    @WorkerThread
    public final Boolean K() {
        i();
        if (E().contains("measurement_enabled")) {
            return Boolean.valueOf(E().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    @WorkerThread
    public final String L() {
        i();
        String string = E().getString("previous_os_version", null);
        c().k();
        String str = Build.VERSION.RELEASE;
        if (!TextUtils.isEmpty(str) && !str.equals(string)) {
            SharedPreferences.Editor editorEdit = E().edit();
            editorEdit.putString("previous_os_version", str);
            editorEdit.apply();
        }
        return string;
    }

    @WorkerThread
    public final String M() {
        i();
        return E().getString("admob_app_id", null);
    }

    @WorkerThread
    public final String N() {
        i();
        return E().getString("gmp_app_id", null);
    }

    @WorkerThread
    public final void O() {
        i();
        Boolean boolK = K();
        SharedPreferences.Editor editorEdit = E().edit();
        editorEdit.clear();
        editorEdit.apply();
        if (boolK != null) {
            r(boolK);
        }
    }

    @Override // com.oplus.aiunit.vision.tzr
    @WorkerThread
    public final void j() {
        SharedPreferences sharedPreferences = zza().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.c = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("has_been_opened", false);
        this.t = z;
        if (!z) {
            SharedPreferences.Editor editorEdit = this.c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.f = new mpr(this, "health_monitor", Math.max(0L, cuq.d.a(null).longValue()));
    }

    @Override // com.oplus.aiunit.vision.tzr
    public final boolean o() {
        return true;
    }

    @WorkerThread
    public final Pair<String, Boolean> p(String str) {
        i();
        if (!H().m(zzin.zza.AD_STORAGE)) {
            return new Pair<>("", Boolean.FALSE);
        }
        long jElapsedRealtime = zzb().elapsedRealtime();
        if (this.j != null && jElapsedRealtime < this.l) {
            return new Pair<>(this.j, Boolean.valueOf(this.k));
        }
        this.l = jElapsedRealtime + b().v(str);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(zza());
            this.j = "";
            String id = advertisingIdInfo.getId();
            if (id != null) {
                this.j = id;
            }
            this.k = advertisingIdInfo.isLimitAdTrackingEnabled();
        } catch (Exception e) {
            zzj().A().b("Unable to get advertising id", e);
            this.j = "";
        }
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair<>(this.j, Boolean.valueOf(this.k));
    }

    public final void q(SparseArray<Long> sparseArray) {
        if (sparseArray == null) {
            this.p.b(null);
            return;
        }
        int[] iArr = new int[sparseArray.size()];
        long[] jArr = new long[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            iArr[i] = sparseArray.keyAt(i);
            jArr[i] = sparseArray.valueAt(i).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        this.p.b(bundle);
    }

    @WorkerThread
    public final void r(Boolean bool) {
        i();
        SharedPreferences.Editor editorEdit = E().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    @WorkerThread
    public final void s(boolean z) {
        i();
        SharedPreferences.Editor editorEdit = E().edit();
        editorEdit.putBoolean("use_service", z);
        editorEdit.apply();
    }

    @WorkerThread
    public final boolean t(int i) {
        return zzin.l(i, E().getInt("consent_source", 100));
    }

    public final boolean u(long j) {
        return j - this.m.a() > this.r.a();
    }

    @WorkerThread
    public final boolean v(com.google.android.gms.measurement.internal.b bVar) {
        i();
        if (!zzin.l(bVar.a(), G().a())) {
            return false;
        }
        SharedPreferences.Editor editorEdit = E().edit();
        editorEdit.putString("dma_consent_settings", bVar.j());
        editorEdit.apply();
        return true;
    }

    @WorkerThread
    public final boolean w(zzin zzinVar) {
        i();
        int iB = zzinVar.b();
        if (!t(iB)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = E().edit();
        editorEdit.putString("consent_settings", zzinVar.z());
        editorEdit.putInt("consent_source", iB);
        editorEdit.apply();
        return true;
    }

    @WorkerThread
    public final boolean x(com.google.android.gms.measurement.internal.m mVar) {
        i();
        String string = E().getString("stored_tcf_param", "");
        String strG = mVar.g();
        if (strG.equals(string)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = E().edit();
        editorEdit.putString("stored_tcf_param", strG);
        editorEdit.apply();
        return true;
    }

    @WorkerThread
    public final boolean y() {
        SharedPreferences sharedPreferences = this.c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }

    @WorkerThread
    public final void z(Boolean bool) {
        i();
        SharedPreferences.Editor editorEdit = E().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled_from_api");
        }
        editorEdit.apply();
    }
}
